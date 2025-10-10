package algeo;

import java.util.Scanner;

public class Interpolasi {
    int n;
    double[] xData;
    double[] yData;


    public boolean setDataFromMatrix(Matrix pointsMatrix) {
        if (!pointsMatrix.isMatrixValid() || pointsMatrix.getCol() != 2) {
            System.out.println("Interpolasi harus berupa N baris dan 2 kolom (x y).");
            return false;
        }
        this.n = pointsMatrix.getRow();
        if (this.n < 2) {
            System.out.println("Interpolasi butuh minimal 2 titik!");
            return false;
        }

        this.xData = new double[n];
        this.yData = new double[n];
        for (int i = 0; i < n; i++) {
            this.xData[i] = pointsMatrix.getELmt(i, 0);
            this.yData[i] = pointsMatrix.getELmt(i, 1);
        }
        return true;
    }


    // GANTI method hitungPolinomial yang sudah diubah sebelumnya dengan ini:
    public double[] hitungPolinomial() {
        Matrix matrixPolinom = buatMatrixPolinom();
        System.out.println("\nMatriks SPL yang terbentuk:");
        matrixPolinom.printMatrix();

        Spl splSolver = new Spl();
        System.out.println("\n---- PROSES ELIMINASI PAKE GAUSS-JORDAN ----");
        splSolver.gaussJordan(matrixPolinom);

        System.out.println("\nMatriks Eselon Baris Tereduksi (Solusi Koefisien):");
        matrixPolinom.printMatrix();

        double[] koefisien = new double[n];
        for (int i = 0; i < n; i++) {
            koefisien[i] = matrixPolinom.getELmt(i, n);
        }

        System.out.println("\n--- HASIL INTERPOLASI POLINOMIAL ---");
        System.out.println("Persamaan Polinomial: " + bangunPersamaanString(koefisien));

        // Kembalikan array koefisien agar bisa dipakai di tempat lain
        return koefisien;
    }

    public void hitungSplineBezier() {
        if (n <= 2) {
            System.out.println("Interpolasi Spline Bezier membutuhkan minimal 3 titik.");
            return;
        }

        int size = n - 2;
        Matrix A = new Matrix(size, size);
        Matrix bx = new Matrix(size, 1);
        Matrix by = new Matrix(size, 1);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == j) A.setElmt(i, j, 4.0);
                else if (Math.abs(i - j) == 1) A.setElmt(i, j, 1.0);
                else A.setElmt(i, j, 0.0);
            }
        }

        for (int i = 0; i < size; i++) {
            bx.setElmt(i, 0, 6 * xData[i+1]);
            by.setElmt(i, 0, 6 * yData[i+1]);
        }
        bx.setElmt(0, 0, bx.getELmt(0, 0) - xData[0]);
        by.setElmt(0, 0, by.getELmt(0, 0) - yData[0]);
        bx.setElmt(size - 1, 0, bx.getELmt(size - 1, 0) - xData[n-1]);
        by.setElmt(size - 1, 0, by.getELmt(size - 1, 0) - yData[n-1]);

        Spl splSolver = new Spl();
        Matrix solX = solveCubicSplineSPL(splSolver, A, bx);
        Matrix solY = solveCubicSplineSPL(splSolver, A, by);

        System.out.println("\n--- HASIL INTERPOLASI SPLINE BEZIER KUBIK ---");
        System.out.println("Titik-titik kontrol (B) yang ditemukan:");
        System.out.printf("B_0 = (%.3f, %.3f)\n", xData[0], yData[0]);
        for (int i = 0; i < size; i++) {
            System.out.printf("B_%d = (%.3f, %.3f)\n", i + 1, solX.getELmt(i,0), solY.getELmt(i,0));
        }
        System.out.printf("B_%d = (%.3f, %.3f)\n", n - 1, xData[n-1], yData[n-1]);
    }


    public Matrix buatMatrixPolinom() {
        Matrix matriks = new Matrix(n, n + 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriks.setElmt(i, j, Math.pow(xData[i], j));
            }
            matriks.setElmt(i, n, yData[i]);
        }
        return matriks;
    }

    private String bangunPersamaanString(double[] koefisien) {
        StringBuilder sb = new StringBuilder("P(x) = ");
        boolean firstTerm = true;
        for (int i = 0; i < koefisien.length; i++) {
            double c = koefisien[i];
            if (Math.abs(c) < 1e-9) continue;

            if (!firstTerm) {
                if (c > 0) sb.append(" + ");
                else sb.append(" - ");
            } else if (c < 0) {
                sb.append("-");
            }

            double absC = Math.abs(c);
            if (Math.abs(absC - 1.0) > 1e-9 || i == 0) {
                sb.append(String.format("%.3f", absC));
            }

            if (i == 1) sb.append("x");
            else if (i > 1) sb.append("x^").append(i);

            firstTerm = false;
        }
        if (firstTerm) return "P(x) = 0.000";
        return sb.toString();
    }

    private Matrix solveCubicSplineSPL(Spl solver, Matrix A, Matrix b) {
        Matrix augmented = new Matrix(A.getRow(), A.getCol() + 1);
        for(int i = 0; i < A.getRow(); i++){
            for(int j = 0; j < A.getCol(); j++){
                augmented.setElmt(i, j, A.getELmt(i, j));
            }
            augmented.setElmt(i, A.getCol(), b.getELmt(i, 0));
        }

        solver.gaussJordan(augmented);

        Matrix solution = new Matrix(b.getRow(), 1);
        for (int i = 0; i < b.getRow(); i++) {
            solution.setElmt(i, 0, augmented.getELmt(i, b.getRow()));
        }
        return solution;
    }

    public String getPolinomialAsString(double[] koefisien) {
        StringBuilder result = new StringBuilder();
        double minX = xData[0], maxX = xData[0];
        for (double x : xData) {
            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
        }

        result.append("Domain Interpolasi: ").append(String.format("[%.3f, %.3f]\n", minX, maxX));
        result.append("Persamaan Hasil: ").append(bangunPersamaanString(koefisien));

        return result.toString();
    }

    public double hitungNilaiY(double[] koefisien, double x_est) {
        double y_est = 0;
        for (int i = 0; i < n; i++) {
            y_est += koefisien[i] * Math.pow(x_est, i);
        }
        return y_est;
    }

    public String getSplineBezierAsString() {
        if (n <= 2) {
            return "Interpolasi Spline Bezier membutuhkan minimal 3 titik.";
        }

        int size = n - 2;
        Matrix A = new Matrix(size, size);
        Matrix bx = new Matrix(size, 1);
        Matrix by = new Matrix(size, 1);

        // Membangun matriks A, bx, dan by (logika ini sama seperti di hitungSplineBezier)
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == j) A.setElmt(i, j, 4.0);
                else if (Math.abs(i - j) == 1) A.setElmt(i, j, 1.0);
                else A.setElmt(i, j, 0.0);
            }
        }
        for (int i = 0; i < size; i++) {
            bx.setElmt(i, 0, 6 * xData[i+1]);
            by.setElmt(i, 0, 6 * yData[i+1]);
        }
        bx.setElmt(0, 0, bx.getELmt(0, 0) - xData[0]);
        by.setElmt(0, 0, by.getELmt(0, 0) - yData[0]);
        bx.setElmt(size - 1, 0, bx.getELmt(size - 1, 0) - xData[n-1]);
        by.setElmt(size - 1, 0, by.getELmt(size - 1, 0) - yData[n-1]);

        // Menyelesaikan SPL secara "diam" menggunakan metode invers statis
        Matrix A_inv = Invers.inverse(A);
        if (A_inv == null) {
            return "Gagal menghitung: matriks bersifat singular.";
        }
        Matrix solX = A_inv.multiply(bx);
        Matrix solY = A_inv.multiply(by);

        // Membangun string hasil
        StringBuilder sb = new StringBuilder();
        sb.append("--- HASIL INTERPOLASI SPLINE BEZIER KUBIK ---\n");
        sb.append("Titik-titik kontrol (B) yang ditemukan:\n");
        sb.append(String.format("B_0 = (%.3f, %.3f)\n", xData[0], yData[0]));
        for (int i = 0; i < size; i++) {
            sb.append(String.format("B_%d = (%.3f, %.3f)\n", i + 1, solX.getELmt(i,0), solY.getELmt(i,0)));
        }
        sb.append(String.format("B_%d = (%.3f, %.3f)\n", n - 1, xData[n-1], yData[n-1]));

        return sb.toString();
    }
}

