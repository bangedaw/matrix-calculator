package algeo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RegressionSolver {

    private List<int[]> termCombinations; // Menyimpan kombinasi suku (misal: x1^2*x2)

    public void solve(Matrix data, int degree) {
        if (!data.isMatrixValid() || data.getRow() == 0) {
            System.out.println("Data input tidak valid untuk regresi.");
            return;
        }

        // 1. Pisahkan data X dan vektor y
        int n = data.getRow(); // Jumlah titik data
        int k = data.getCol() - 1; // Jumlah variabel independen (x)
        Matrix xData = new Matrix(n, k);
        Matrix yVector = new Matrix(n, 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k; j++) {
                xData.setElmt(i, j, data.getELmt(i, j));
            }
            yVector.setElmt(i, 0, data.getELmt(i, k));
        }

        // 2. Bangun matriks desain (X) berdasarkan data dan derajat
        System.out.println("\n1. Membangun matriks desain (X)...");
        Matrix designMatrix = buildDesignMatrix(xData, degree);
        // designMatrix.printMatrix(); // Uncomment untuk debug

        // 3. Hitung koefisien beta (β) menggunakan Normal Equation: β = (X^T * X)^-1 * X^T * y
        System.out.println("2. Menghitung koefisien β menggunakan Normal Equation...");
        Matrix Xt = designMatrix.transpose();
        Matrix XtX = Xt.multiply(designMatrix);
        Matrix XtY = Xt.multiply(yVector);

        // Cari invers dari (X^T * X)
        // Kita gunakan Invers.inverse() yang statis karena tidak perlu menampilkan langkahnya
        Matrix XtX_inv = Invers.inverse(XtX);

        if (XtX_inv == null) {
            System.out.println("\nError: Matriks (X^T * X) bersifat singular dan tidak memiliki balikan.");
            System.out.println("Regresi tidak dapat diselesaikan. Coba gunakan derajat yang lebih rendah atau periksa data Anda.");
            return;
        }

        Matrix beta = XtX_inv.multiply(XtY);

        System.out.println("   Vektor koefisien β berhasil dihitung.");

        // 4. Tampilkan persamaan regresi
        System.out.println("\n--- PERSAMAAN REGRESI ---");
        displayEquation(beta, k);

        // 5. Mulai sesi prediksi
        System.out.println("\n--- SESI PREDIKSI ---");
        predict(beta, k);
    }

    /**
     * Membangun matriks desain (X) yang berisi nilai dari setiap suku polinomial
     * untuk setiap titik data.
     */
    private Matrix buildDesignMatrix(Matrix xData, int degree) {
        int n = xData.getRow(); // jumlah data
        int k = xData.getCol(); // jumlah variabel x

        // Hasilkan semua kombinasi eksponen untuk suku-suku polinomial
        this.termCombinations = new ArrayList<>();
        generateTermCombinations(new int[k], 0, degree);

        int p = termCombinations.size(); // Jumlah total suku (termasuk konstanta)
        Matrix designMatrix = new Matrix(n, p);

        for (int i = 0; i < n; i++) { // Untuk setiap baris data
            for (int j = 0; j < p; j++) { // Untuk setiap suku
                int[] exponents = termCombinations.get(j);
                double termValue = 1.0;
                for (int var = 0; var < k; var++) {
                    termValue *= Math.pow(xData.getELmt(i, var), exponents[var]);
                }
                designMatrix.setElmt(i, j, termValue);
            }
        }
        return designMatrix;
    }

    /**
     * Fungsi rekursif untuk menghasilkan semua kombinasi eksponen e1, e2, ...
     * sedemikian sehingga e1 + e2 + ... <= degree.
     */
    private void generateTermCombinations(int[] currentExponents, int varIndex, int remainingDegree) {
        if (varIndex == currentExponents.length) {
            if (remainingDegree >= 0) {
                termCombinations.add(currentExponents.clone());
            }
            return;
        }

        for (int i = 0; i <= remainingDegree; i++) {
            currentExponents[varIndex] = i;
            generateTermCombinations(currentExponents, varIndex + 1, remainingDegree - i);
        }
    }

    /**
     * Menampilkan persamaan regresi dalam format yang mudah dibaca.
     */
    private void displayEquation(Matrix beta, int k) {
        StringBuilder sb = new StringBuilder("y = ");
        boolean firstTerm = true;

        for (int i = 0; i < beta.getRow(); i++) {
            double coeff = beta.getELmt(i, 0);
            if (Math.abs(coeff) < 1e-9) continue; // Abaikan suku dengan koefisien mendekati nol

            // Atur tanda '+' atau '-'
            if (!firstTerm) {
                if (coeff > 0) sb.append(" + ");
                else sb.append(" - ");
            } else {
                if (coeff < 0) sb.append("-");
            }

            sb.append(String.format("%.3f", Math.abs(coeff)));

            // Tambahkan variabel
            int[] exponents = termCombinations.get(i);
            for (int j = 0; j < k; j++) {
                if (exponents[j] > 0) {
                    sb.append(" * x").append(j + 1);
                    if (exponents[j] > 1) {
                        sb.append("^").append(exponents[j]);
                    }
                }
            }
            firstTerm = false;
        }
        System.out.println(sb.toString());
    }

    /**
     * Memulai loop interaktif untuk memungkinkan pengguna memprediksi nilai y
     * dari nilai x yang baru.
     */
    private void predict(Matrix beta, int k) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMasukkan nilai-nilai variabel untuk prediksi:");
            double[] xValues = new double[k];
            for (int i = 0; i < k; i++) {
                System.out.printf("  Masukkan nilai x%d: ", i + 1);
                xValues[i] = scanner.nextDouble();
            }

            double yPredicted = 0.0;
            for (int i = 0; i < termCombinations.size(); i++) {
                int[] exponents = termCombinations.get(i);
                double termValue = 1.0;
                for (int j = 0; j < k; j++) {
                    termValue *= Math.pow(xValues[j], exponents[j]);
                }
                yPredicted += beta.getELmt(i, 0) * termValue;
            }

            System.out.printf("--> Hasil prediksi y: %.3f\n", yPredicted);

            System.out.print("\nApakah Anda ingin melakukan prediksi lagi? (y/n): ");
            String choice = scanner.next();
            if (!choice.equalsIgnoreCase("y")) {
                break;
            }
        }
    }
}