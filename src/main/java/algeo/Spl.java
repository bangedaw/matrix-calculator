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
                if (Math.abs(val) > 1e-9) {
                    m.kaliBaris(prosesRow + 1, (1 / val));
                    System.out.println("*) Membuat angka bukan nol pertama menjadi 1 pada baris ke-" + (prosesRow + 1));
                    m.printMatrix();
                }

                for (int i = prosesRow + 1; i < m.getRow(); i++){
                    double temp = m.getELmt(i, prosesCol);
                    if (Math.abs(temp) > 1e-9) {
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
                    if (Math.abs(factor) > 1e-9) {
                        m.tambahBaris(k + 1, i + 1, -factor);
                        System.out.println("*) Membuat 0 di atas 1 pada baris ke-" + (k + 1) + ", kolom " + (prosesCol + 1));
                        m.printMatrix();
                    }
                }
            }
        }
    }

    // GANTI method kaidahCramer YANG LAMA dengan ini
    public void kaidahCramer(Matrix m){
        Determinan det = new Determinan();
        Matrix a = m.copyMatrixbuatCramer();
        System.out.println("Matriks A:");
        a.printMatrix();

        double detA = det.determinanAja(a);

        // [FIX] Gunakan toleransi yang sama kecilnya dengan di InversSolver
        if (Math.abs(detA) > 1e-20) {
            System.out.printf("\nDETERMINAN DARI MATRIKS A: %.12g\n\n", detA);
            double[] solutions = new double[m.getCol() - 1];

            for (int i = 0; i < m.getCol() - 1; i++) {
                System.out.println("Matriks A" + (i + 1) + ": ");
                Matrix temp = m.copyMatrixbuatCramer();
                for (int j = 0; j < m.getRow(); j++) {
                    temp.setElmt(j, i, m.getELmt(j, m.getCol() - 1));
                }
                temp.printMatrix();
                double detAi = det.determinanAja(temp);
                solutions[i] = detAi / detA;
                System.out.printf("x%d = det(A%d)/det(A) = %.3f / %.12g = %.3f\n\n",
                        i + 1, i + 1, detAi, detA, solutions[i]);
            }

            System.out.println("---- KESIMPULAN ----");
            System.out.println("SPL punya solusi unik:");
            for (int i = 0; i < solutions.length; i++) {
                System.out.printf("x%d = %.3f\n", i + 1, solutions[i]);
            }

        } else {
            System.out.println("Determinan A = 0 (atau mendekati nol), sehingga tidak dapat dicari menggunakan Kaidah Cramer.");
            System.out.println("\n---- KESIMPULAN ----");
            System.out.println("SPL tidak memiliki solusi unik (bisa banyak solusi atau tidak ada solusi).");
        }
    }

    public String kaidahCramerSilent(Matrix m) {
        Determinan det = new Determinan();
        Matrix a = m.copyMatrixbuatCramer();
        double detA = det.determinanAja(a);
        StringBuilder sb = new StringBuilder();

        if (Math.abs(detA) > 1e-20) {
            sb.append("SPL punya solusi unik:\n");
            for (int i = 0; i < m.getCol() - 1; i++) {
                Matrix temp = m.copyMatrixbuatCramer();
                for (int j = 0; j < m.getRow(); j++) {
                    temp.setElmt(j, i, m.getELmt(j, m.getCol() - 1));
                }
                double result = det.determinanAja(temp) / detA;
                sb.append(String.format("x%d = %.3f\n", i + 1, result));
            }
        } else {
            sb.append("SPL tidak memiliki solusi unik (bisa banyak solusi atau tidak ada solusi).");
        }
        return sb.toString().trim();
    }


    public void printSPL(Matrix m) {
        System.out.println(solusiSPL(m));
    }


    public String solusiSPL(Matrix m) {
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
                result.append("SPL tidak memiliki solusi (inkonsisten).");
                return result.toString().trim();
            }
        }

        int numVars = m.getCol() - 1;
        boolean[] isPivotVar = new boolean[numVars];
        int pivotCount = 0;
        int[] pivotColInRow = new int[m.getRow()];

        for (int i = 0; i < m.getRow(); i++) {
            pivotColInRow[i] = -1;
            for (int j = 0; j < numVars; j++) {
                if (Math.abs(m.getELmt(i, j)) > 1e-9) {
                    if (!isPivotVar[j]) {
                        isPivotVar[j] = true;
                        pivotCount++;
                        pivotColInRow[i] = j;
                    }
                    break;
                }
            }
        }

        if (pivotCount == numVars) {

            result.append("SPL punya solusi unik:\n");
            double[] solutions = new double[numVars];
            for (int i = m.getRow() - 1; i >= 0; i--) {
                if (pivotColInRow[i] != -1) {
                    int pivotVarIndex = pivotColInRow[i];
                    double sumOfOthers = 0.0;
                    for (int j = pivotVarIndex + 1; j < numVars; j++) {
                        sumOfOthers += m.getELmt(i, j) * solutions[j];
                    }
                    solutions[pivotVarIndex] = (m.getELmt(i, numVars) - sumOfOthers) / m.getELmt(i, pivotVarIndex);
                }
            }
            for (int i = 0; i < solutions.length; i++) {
                result.append(String.format("x%d = %.3f\n", i + 1, solutions[i]));
            }

        } else {
            result.append("SPL memiliki banyak solusi:\n");

            int freeVarCount = numVars - pivotCount;
            String[] paramNames = new String[freeVarCount];
            int[] freeVarIndices = new int[freeVarCount];
            int paramIdx = 0;
            for (int i = 0; i < numVars; i++) {
                if (!isPivotVar[i]) {
                    freeVarIndices[paramIdx] = i;
                    paramNames[paramIdx] = "s" + (paramIdx + 1);
                    paramIdx++;
                }
            }

            double[][] solutionExpressions = new double[numVars][freeVarCount + 1];
            for (int i = 0; i < freeVarCount; i++) {
                solutionExpressions[freeVarIndices[i]][i + 1] = 1.0;
            }


            for (int i = m.getRow() - 1; i >= 0; i--) {
                if (pivotColInRow[i] != -1) {
                    int pivotVar = pivotColInRow[i];
                    double pivotCoeff = m.getELmt(i, pivotVar);


                    solutionExpressions[pivotVar][0] = m.getELmt(i, numVars) / pivotCoeff;


                    for (int j = pivotVar + 1; j < numVars; j++) {
                        double coeffInEq = m.getELmt(i, j) / pivotCoeff;
                        solutionExpressions[pivotVar][0] -= coeffInEq * solutionExpressions[j][0];

                        for (int k = 0; k < freeVarCount; k++) {
                            solutionExpressions[pivotVar][k + 1] -= coeffInEq * solutionExpressions[j][k + 1];
                        }
                    }
                }
            }

            for (int i = 0; i < numVars; i++) {
                result.append(String.format("x%d = ", i + 1));
                StringBuilder sb = new StringBuilder();
                boolean firstTerm = true;

                double constant = solutionExpressions[i][0];
                if (Math.abs(constant) > 1e-9) {
                    sb.append(String.format("%.3f", constant));
                    firstTerm = false;
                }

                for (int k = 0; k < freeVarCount; k++) {
                    double coeff = solutionExpressions[i][k + 1];
                    if (Math.abs(coeff) > 1e-9) {
                        if (!firstTerm && coeff > 0) sb.append(" + ");
                        else if (coeff < 0) sb.append(firstTerm ? "-" : " - ");

                        if (Math.abs(Math.abs(coeff) - 1.0) > 1e-9) {
                            sb.append(String.format("%.3f", Math.abs(coeff)));
                        }
                        sb.append(paramNames[k]);
                        firstTerm = false;
                    }
                }
                if (sb.length() == 0) sb.append("0,000");
                result.append(sb.toString()).append("\n");
            }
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