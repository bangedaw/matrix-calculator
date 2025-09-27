package algeo;

public class Invers {

    private static final double EPS = 1e-10;

    public static Matrix inverse(Matrix A) {
        if (A.getRow() != A.getCol()) return null;
        int n = A.getRow();

        // Bangun [A | I]
        Matrix aug = new Matrix(n, 2*n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) aug.setElmt(i, j, A.getELmt(i, j));
            for (int j = 0; j < n; j++) aug.setElmt(i, n + j, (i == j) ? 1.0 : 0.0);
        }

        // Gauss-Jordan
        for (int col = 0; col < n; col++) {
            int pivot = col;
            double maxAbs = Math.abs(aug.getELmt(pivot, col));
            for (int r = col + 1; r < n; r++) {
                double val = Math.abs(aug.getELmt(r, col));
                if (val > maxAbs) { maxAbs = val; pivot = r; }
            }
            if (maxAbs < EPS) return null;

            if (pivot != col) swapRows(aug, pivot, col);

            double pv = aug.getELmt(col, col);
            for (int c = 0; c < 2*n; c++) aug.setElmt(col, c, aug.getELmt(col, c) / pv);

            for (int r = 0; r < n; r++) {
                if (r == col) continue;
                double f = aug.getELmt(r, col);
                if (Math.abs(f) < EPS) continue;
                for (int c = 0; c < 2*n; c++) {
                    aug.setElmt(r, c, aug.getELmt(r, c) - f * aug.getELmt(col, c));
                }
            }
        }

        Matrix inv = new Matrix(n, n);
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                inv.setElmt(i, j, aug.getELmt(i, n + j));
        return inv;
    }

    public static Matrix solveSPLByInverse(Matrix augmented) {
        int m = augmented.getRow();
        int n = augmented.getCol() - 1;      // kolom terakhir = b
        if (m != n) return null;             // harus persegi

        Matrix A = new Matrix(n, n);
        Matrix b = new Matrix(n, 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) A.setElmt(i, j, augmented.getELmt(i, j));
            b.setElmt(i, 0, augmented.getELmt(i, n));
        }

        Matrix inv = inverse(A);
        if (inv == null) return null;

        Matrix x = new Matrix(n, 1);
        for (int i = 0; i < n; i++) {
            double sum = 0.0;
            for (int j = 0; j < n; j++) sum += inv.getELmt(i, j) * b.getELmt(j, 0);
            x.setElmt(i, 0, sum);
        }
        return x;
    }

    private static void swapRows(Matrix M, int r1, int r2) {
        int cols = M.getCol();
        for (int c = 0; c < cols; c++) {
            double tmp = M.getELmt(r1, c);
            M.setElmt(r1, c, M.getELmt(r2, c));
            M.setElmt(r2, c, tmp);
        }
    }

    public static void printVector(Matrix v) {
        if (v == null) {
            System.out.println("Tidak ada solusi (matriks singular / tidak persegi).");
            return;
        }
        if (v.getCol() != 1) {
            System.out.println("Bukan vektor kolom.");
            return;
        }
        for (int i = 0; i < v.getRow(); i++) {
            System.out.printf("x_%d = %.3f%n", i+1, v.getELmt(i, 0));
        }
    }
}
