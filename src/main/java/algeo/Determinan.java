// PASTE DAN GANTI SELURUH ISI FILE INI
// File: algeo1-interupsi-diameter/src/main/java/algeo/Determinan.java

package algeo;
import java.lang.Math;

public class Determinan {

    public double ekspansiKofaktor(Matrix m) {
        // Metode ini sengaja dibiarkan karena merupakan salah satu fitur
        // tapi tidak akan digunakan untuk kalkulasi internal yang krusial
        if (m.getRow() != m.getCol()) {
            return Double.NaN;
        } else {
            if (m.getCol() == 1) {
                return m.getELmt(0, 0);
            } else if (m.getCol() == 2) {
                return ((m.getELmt(0, 0) * m.getELmt(1, 1)) - (m.getELmt(0, 1) * m.getELmt(1, 0)));
            }
            double det = 0;
            for (int i = 0; i < m.getCol(); i++) {
                Matrix temp = m.submatrix(0, i);
                double subDet = ekspansiKofaktor(temp);
                if (Math.pow(-1, i) > 0) {
                    System.out.printf("(%.3f * %.3f)", m.getELmt(0, i), subDet);
                } else {
                    System.out.printf("(-(%.3f) * %.3f)", m.getELmt(0, i), subDet);
                }
                det += Math.pow(-1, i) * m.getELmt(0, i) * subDet;
                if (i != (m.getCol() - 1)) {
                    System.out.print(" + ");
                }
            }
            return det;
        }
    }

    public double determinanAja(Matrix m) {
        if (m.getCol() != m.getRow()) {
            return Double.NaN;
        }

        Matrix temp = new Matrix(m.getRow(), m.getCol());
        for (int i = 0; i < m.getRow(); i++) {
            for (int j = 0; j < m.getCol(); j++) {
                temp.setElmt(i, j, m.getELmt(i, j));
            }
        }

        double detMultiplier = 1.0;
        int n = temp.getRow();

        for (int i = 0; i < n; i++) {
            int pivot = i;
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(temp.getELmt(j, i)) > Math.abs(temp.getELmt(pivot, i))) {
                    pivot = j;
                }
            }

            if (pivot != i) {
                temp.tukerBaris(i + 1, pivot + 1);
                detMultiplier *= -1;
            }

            double pivotValue = temp.getELmt(i, i);
            if (Math.abs(pivotValue) < 1e-12) {
                return 0.0;
            }

            for (int j = i + 1; j < n; j++) {
                double factor = temp.getELmt(j, i) / pivotValue;
                for (int k = i; k < n; k++) {
                    temp.setElmt(j, k, temp.getELmt(j, k) - factor * temp.getELmt(i, k));
                }
            }
        }

        double determinan = 1.0;
        for (int i = 0; i < n; i++) {
            determinan *= temp.getELmt(i, i);
        }

        return determinan * detMultiplier;
    }

    public double reduksiBaris(Matrix m) {
        if (m.getCol() != m.getRow()) {
            return Double.NaN;
        }

        Matrix temp = new Matrix(m.getRow(), m.getCol());
        for (int i = 0; i < m.getRow(); i++) {
            for (int j = 0; j < m.getCol(); j++) {
                temp.setElmt(i, j, m.getELmt(i, j));
            }
        }

        double detMultiplier = 1.0;
        int n = temp.getRow();

        for (int i = 0; i < n; i++) {
            int pivot = i;
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(temp.getELmt(j, i)) > Math.abs(temp.getELmt(pivot, i))) {
                    pivot = j;
                }
            }

            if (pivot != i) {
                temp.tukerBaris(i + 1, pivot + 1);
                detMultiplier *= -1;
                System.out.println("*) Menukar baris ke-" + (i + 1) + " dengan baris ke-" + (pivot + 1));
                temp.printMatrix();
            }

            double pivotValue = temp.getELmt(i, i);
            if (Math.abs(pivotValue) < 1e-12) {
                return 0.0;
            }

            for (int j = i + 1; j < n; j++) {
                double factor = temp.getELmt(j, i) / pivotValue;
                if (Math.abs(factor) > 1e-12) {
                    System.out.println("*) Baris " + (j + 1) + " - (" + String.format("%.3f", factor) + " * Baris " + (i+1) + ")");
                    for (int k = i; k < n; k++) {
                        temp.setElmt(j, k, temp.getELmt(j, k) - factor * temp.getELmt(i, k));
                    }
                    temp.printMatrix();
                }
            }
        }

        double determinan = 1.0;
        System.out.print("Determinan = " + String.format("%.3g", detMultiplier) + " (dari tukar baris) * ");

        for (int i = 0; i < n; i++) {
            determinan *= temp.getELmt(i, i);
            System.out.printf("%.3f", temp.getELmt(i, i));
            if (i != n - 1) {
                System.out.print(" * ");
            } else {
                System.out.println("\n");
            }
        }

        return determinan;
    }
}