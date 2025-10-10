package algeo;

public class Spl {

    public void gauss(Matrix m){
        int prosesRow = 0;
        int prosesCol  = 0;

        while (prosesRow < m.getRow() && prosesCol < m.getCol()){

            int idx = m.findNol(prosesRow, prosesCol);

            if (idx != -1){
                if (idx != prosesRow){
                    m.tukerBaris(prosesRow + 1, idx + 1);
                    System.out.println("*) Menempatkan angka bukan nol pertama di baris ke-" + (prosesRow + 1));
                    m.printMatrix();
                }

                double val = m.getELmt(prosesRow, prosesCol);
                if (val != 0.0) {
                    m.kaliBaris(prosesRow + 1, (1 / val));
                    System.out.println("*) Membuat angka bukan nol pertama menjadi 1 pada baris ke-" + (prosesRow + 1));
                    m.printMatrix();
                }

                for (int i = prosesRow + 1; i < m.getRow(); i++){
                    double temp = m.getELmt(i, prosesCol);
                    if (temp != 0) {
                        m.tambahBaris(i + 1, prosesRow + 1, -temp);
                        System.out.println("*) Membuat angka dibawah 1 menjadi 0 pada baris ke-" + (i + 1));
                        m.printMatrix();
                    }
                }
                prosesRow++;
                prosesCol++;
            } else{
                prosesCol++;
            }
        }
    }

    public void gaussJordan(Matrix m){
        System.out.println("1.) GAUSS TERLEBIH DAHULU");
        gauss(m);
        System.out.println("\n2.) GAUSS-JORDAN");
        for (int i = m.getRow() - 1; i >= 0; i--) {
            int prosesCol = -1;
            for (int j = 0; j < m.getCol() - 1; j++) {
                if (Math.abs(m.getELmt(i, j) - 1.0) < 1e-9) {
                    prosesCol = j;
                    break;
                }
            }
            if (prosesCol != -1) {
                for (int k = i - 1; k >= 0; k--) {
                    double factor = m.getELmt(k, prosesCol);
                    if (factor != 0.0) {
                        m.tambahBaris(k + 1, i + 1, -factor);
                        System.out.println("*) Membuat 0 di atas 1 pada baris ke-" + (k + 1) + ", kolom " + (prosesCol + 1));
                        m.printMatrix();
                    }
                }
            }
        }
    }

    public void kaidahCramer(Matrix m){
        Determinan det = new Determinan();
        Matrix a = m.copyMatrixbuatCramer();
        System.out.println("Matriks A:");
        a.printMatrix();
        double detA = det.determinanAja(a);
        if (detA != 0) {
            System.out.printf("\nDETERMINAN DARI MATRIKS A: %.3f\n\n", detA);
            for (int i = 0; i < m.getCol() - 1; i++) {
                System.out.println("Matriks A" + (i + 1) + ": ");
                Matrix temp = m.copyMatrixbuatCramer();
                for (int j = 0; j < m.getRow(); j++) {
                    temp.setElmt(j, i, m.getELmt(j, m.getCol() - 1));
                }
                temp.printMatrix();
                System.out.printf("x%d = det(A%d)/det(A) = %.3f / %.3f = %.3f\n\n",
                        i + 1, i + 1, det.determinanAja(temp), detA, (det.determinanAja(temp) / detA));
            }
        } else {
            System.out.println("Determinan A = 0, sehingga tidak dapat dicari menggunakan Kaidah Cramer.");
        }
    }

    public String kaidahCramerSilent(Matrix m) {
        Determinan det = new Determinan();
        Matrix a = m.copyMatrixbuatCramer();
        double detA = det.determinanAja(a);
        StringBuilder sb = new StringBuilder();

        if (detA != 0) {
            for (int i = 0; i < m.getCol() - 1; i++) {
                Matrix temp = m.copyMatrixbuatCramer();
                for (int j = 0; j < m.getRow(); j++) {
                    temp.setElmt(j, i, m.getELmt(j, m.getCol() - 1));
                }
                double result = det.determinanAja(temp) / detA;
                sb.append(String.format("x%d = %.3f\n", i + 1, result));
            }
        } else {
            sb.append("Determinan A = 0, solusi tidak dapat ditemukan dengan metode ini.");
        }
        return sb.toString().trim();
    }


    public void printSPL(Matrix m) {
        System.out.println(getSolutionAsString(m));
    }

    public String getSolutionAsString(Matrix m) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < m.getRow(); i++) {
            boolean isRowZero = true;
            for (int j = 0; j < m.getCol() - 1; j++) {
                if (Math.abs(m.getELmt(i, j)) > 1e-9) {
                    isRowZero = false;
                    break;
                }
            }
            if (isRowZero && Math.abs(m.getELmt(i, m.getCol() - 1)) > 1e-9) {
                return "SPL tidak memiliki solusi (inkonsisten).";
            }
        }

        boolean[] isPivotVar = new boolean[m.getCol() - 1];
        int pivotCount = 0;
        for(int i = 0; i < m.getRow(); i++) {
            for (int j = 0; j < m.getCol() - 1; j++) {
                if(Math.abs(m.getELmt(i,j)) > 1e-9) {
                    if(!isPivotVar[j]) {
                        isPivotVar[j] = true;
                        pivotCount++;
                    }
                    break;
                }
            }
        }

        if(pivotCount == m.getCol() - 1) {
            result.append("SPL punya solusi unik:\n");
            for (int i = 0; i < m.getCol() - 1; i++) {
                result.append(String.format("x%d = %.3f\n", i + 1, m.getELmt(i, m.getCol() - 1)));
            }
        } else {
            result.append("SPL memiliki banyak solusi (parametrik):\n");
            result.append("(Solusi dalam bentuk parametrik)");
        }
        return result.toString().trim();
    }

    public void invers(Matrix augmented){
        InversSolver solver = new InversSolver();
        solver.solveWithInverse(augmented);
    }

    public String inversSilent(Matrix augmented) {
        InversSolver solver = new InversSolver();
        return solver.solveWithInverseSilent(augmented);
    }
}