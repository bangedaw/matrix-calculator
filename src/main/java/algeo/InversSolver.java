// PASTE DAN GANTI SELURUH ISI FILE INI
// File: algeo1-interupsi-diameter/src/main/java/algeo/InversSolver.java

package algeo;

import java.util.Scanner;

public class InversSolver {

    public void solveWithInverse(Matrix augmentedMatrix) {
        int n = augmentedMatrix.getRow();
        if (n != augmentedMatrix.getCol() - 1) {
            System.out.println("Error: Matriks koefisien A harus persegi.");
            return;
        }

        Matrix A = new Matrix(n, n);
        Matrix b = new Matrix(n, 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A.setElmt(i, j, augmentedMatrix.getELmt(i, j));
            }
            b.setElmt(i, 0, augmentedMatrix.getELmt(i, n));
        }

        System.out.println("\nMatriks Koefisien A:");
        A.printMatrix();
        System.out.println("\nVektor Konstanta b:");
        b.printMatrix();

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nPilih metode untuk mencari matriks balikan (A⁻¹):");
        System.out.println("1. Metode Augmentasi (Reduksi Baris)");
        System.out.println("2. Metode Adjoin");
        System.out.print("Pilihan Anda (1-2): ");
        int choice = scanner.nextInt();

        Matrix inverseA = null;
        if (choice == 1) {
            inverseA = findInverseByAugment(A);
        } else if (choice == 2) {
            inverseA = findInverseByAdjoin(A);
        } else {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        if (inverseA == null) {
            System.out.println("\nMatriks A adalah matriks singular (determinan = 0), sehingga tidak memiliki balikan.");
            System.out.println("SPL tidak dapat diselesaikan dengan metode ini.");
            System.out.println("\n---- KESIMPULAN ----");
            System.out.println("SPL tidak memiliki solusi unik (bisa banyak solusi atau tidak ada solusi).");
            return;
        }

        System.out.println("\nLangkah Terakhir: Menghitung solusi x = A⁻¹ * b");
        Matrix x = inverseA.multiply(b);
        System.out.println("Hasil perkalian A⁻¹ * b:");
        x.printMatrix();

        System.out.println("\n---- KESIMPULAN ----");
        System.out.println("SPL punya solusi unik:");
        for (int i = 0; i < x.getRow(); i++) {
            System.out.printf("x%d = %.3f\n", (i + 1), x.getELmt(i, 0));
        }
    }

    public void findInverseMenu(Matrix matriksInput) {
        if (!matriksInput.isMatrixValid()){
            return;
        }

        if (matriksInput.getRow() != matriksInput.getCol()) {
            System.out.println("\nError: Matriks harus persegi untuk memiliki balikan.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nPilih metode untuk mencari matriks balikan:");
        System.out.println("1. Metode Augmentasi (Reduksi Baris)");
        System.out.println("2. Metode Adjoin");
        System.out.print("Pilihan Anda (1-2): ");
        String choice = scanner.next();

        Matrix inverseMatrix = null;
        while (!choice.equals("1") && !choice.equals("2")){
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-2): ");
            choice = scanner.next();
        }
        if (choice.equals("1")) {
            inverseMatrix = findInverseByAugment(matriksInput);
        } else {
            inverseMatrix = findInverseByAdjoin(matriksInput);
        }

        if (inverseMatrix == null) {
            System.out.println("\nMatriks input adalah matriks singular (determinan = 0), sehingga tidak memiliki balikan.");
        } else {
            System.out.println("\n--- HASIL AKHIR MATRIKS BALIKAN ---");
            inverseMatrix.printMatrix();
        }
    }


    public Matrix findInverseByAugment(Matrix A) {
        System.out.println("\n--- INVERS : METODE AUGMENTASI (Reduksi Baris) ---");
        int n = A.getRow();
        Matrix aug = new Matrix(n, 2 * n);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                aug.setElmt(i, j, A.getELmt(i, j));
            }
            aug.setElmt(i, i + n, 1);
        }

        System.out.println("1. Bentuk matriks augmented [A|I]:");
        aug.printMatrix();

        System.out.println("\n2. Eliminasi Gauss-Jordan untuk mengubah [A|I] menjadi [I|A⁻¹]:");
        Spl splProcessor = new Spl();
        splProcessor.gaussJordan(aug);

        for (int i = 0; i < n; i++) {
            if (Math.abs(aug.getELmt(i, i) - 1.0) > 1e-9) {
                boolean isRowAlmostZero = true;
                for(int j = 0; j < n; j++){
                    if(Math.abs(aug.getELmt(i,j)) > 1e-9){
                        isRowAlmostZero = false;
                        break;
                    }
                }
                if(isRowAlmostZero) return null;
            }
        }

        Matrix inverse = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse.setElmt(i, j, aug.getELmt(i, j + n));
            }
        }
        return inverse;
    }

    public Matrix findInverseByAdjoin(Matrix A) {
        System.out.println("\n--- INVERS : METODE ADJOIN ---");
        int n = A.getRow();
        Determinan detUtil = new Determinan();

        System.out.println("1. Menghitung determinan matriks A (menggunakan metode numerik stabil)...");
        double det = detUtil.determinanAja(A);
        System.out.printf("\nDeterminan(A) = %.12g\n", det);

        // [FIX] Toleransi diperkecil agar tidak menganggap determinan kecil sebagai nol
        if (Math.abs(det) < 1e-20) {
            return null;
        }

        System.out.println("\n2. Membentuk Matriks Kofaktor C");
        Matrix cofactorMatrix = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Matrix sub = A.submatrix(i, j);
                double cofactor = Math.pow(-1, i + j) * detUtil.determinanAja(sub);
                cofactorMatrix.setElmt(i, j, cofactor);
            }
        }
        cofactorMatrix.printMatrix();

        System.out.println("\n3. Transpose Matriks Kofaktor untuk mendapatkan Matriks Adjoin adj(A)");
        Matrix adjoinMatrix = cofactorMatrix.transpose();
        adjoinMatrix.printMatrix();

        System.out.println("\n4. Menghitung matriks balikan dengan rumus: A⁻¹ = (1/det(A)) * adj(A)");
        Matrix inverse = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse.setElmt(i, j, adjoinMatrix.getELmt(i, j) / det);
            }
        }
        return inverse;
    }

    public String solveWithInverseSilent(Matrix augmentedMatrix) {
        int n = augmentedMatrix.getRow();
        if (n != augmentedMatrix.getCol() - 1) {
            return "Error: Matriks koefisien A harus persegi.";
        }

        Matrix A = new Matrix(n, n);
        Matrix b = new Matrix(n, 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A.setElmt(i, j, augmentedMatrix.getELmt(i, j));
            }
            b.setElmt(i, 0, augmentedMatrix.getELmt(i, n));
        }

        Matrix inverseA = Invers.inverse(A);
        StringBuilder sb = new StringBuilder();

        if (inverseA == null) {
            sb.append("SPL tidak memiliki solusi unik (bisa banyak solusi atau tidak ada solusi).");
        } else {
            Matrix x = inverseA.multiply(b);
            sb.append("SPL punya solusi unik:\n");
            for (int i = 0; i < x.getRow(); i++) {
                sb.append(String.format("x%d = %.3f\n", (i + 1), x.getELmt(i, 0)));
            }
        }
        return sb.toString().trim();
    }
}