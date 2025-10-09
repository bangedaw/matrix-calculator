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


                double val = m.getELmt(prosesRow, prosesCol); //bikin jd 1
                if (val != 0.0) {
                    m.kaliBaris(prosesRow + 1, (1 / val));
                    System.out.println("*) Membuat angka bukan nol pertama menjadi 1 pada baris ke-" + (prosesRow + 1));
                    m.printMatrix();
                }


                for (int i = prosesRow + 1; i < m.getRow(); i++){ //bikin dibawah 1 jd 0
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
        Matrix a = new Matrix(m.row, m.col - 1);
        a = m.copyMatrixbuatCramer();
        System.out.println("Matriks A:");
        a.printMatrix();
        double detA = det.determinanAja(a);
        if (detA != 0) {
            System.out.println("\nDETERMINAN DARI MATRIKS A:");
            System.out.printf("%.3f\n", detA);
            System.out.println();
            for (int i = 0; i < m.getCol() - 1; i++) {
                System.out.println("A" + (i + 1) + ": ");
                Matrix temp = new Matrix(m.row, m.col - 1);
                temp = m.copyMatrixbuatCramer();
                for (int j = 0; j < m.getRow(); j++) {
                    temp.setElmt(j, i, m.getELmt(j, m.getCol() - 1));
                }
                temp.printMatrix();
                System.out.printf("\nx" + (i + 1) + " = det(A" + (i + 1) + ")/det(A) = %.3f", det.determinanAja(temp) + "/%.3f", detA + " = %.3f", ((det.determinanAja(temp) / detA) + "\n"));
            }
        } else {
            System.out.println("Determinan A = " + detA + " sehingga tidak dapat dicari menggunakan Kaidah Cramer. Silakan menggunakan metode lainnya");
        }
    }

    public void printSPL(Matrix m) {
        System.out.println("---- KESIMPULAN ----");

        for (int i = 0; i < m.getRow(); i++) {
            boolean isRowZero = true;
            for (int j = 0; j < m.getCol() - 1; j++) {
                if (m.getELmt(i, j) != 0.0) {
                    isRowZero = false;
                    break;
                }
            }
            if (isRowZero && m.getELmt(i, m.getCol() - 1) != 0.0) {
                System.out.println("SPL tidak memiliki solusi (inkonsisten).");
                return;
            }
        }

        boolean[] isPivotVar = new boolean[m.getCol() - 1];
        int[] pivotCols = new int[m.getRow()];
        int pivotCount = 0;

        for (int i = 0; i < m.getRow(); i++) {
            pivotCols[i] = -1;
            for (int j = 0; j < m.getCol() - 1; j++) {
                if (m.getELmt(i, j) != 0.0) {
                    if (!isPivotVar[j]) {
                        isPivotVar[j] = true;
                        pivotCols[i] = j;
                        pivotCount++;
                    }
                    break;
                }
            }
        }

        int numVars = m.getCol() - 1;
        if (pivotCount == numVars) {
            System.out.println("SPL punya solusi unik:");
            double[] solutions = new double[numVars];
            for(int i = m.getRow() - 1; i >= 0; i--) {
                if (pivotCols[i] != -1) {
                    double sum = 0.0;
                    for(int j = pivotCols[i] + 1; j < numVars; j++) {
                        sum += m.getELmt(i, j) * solutions[j];
                    }
                    solutions[pivotCols[i]] = (m.getELmt(i, numVars) - sum) / m.getELmt(i, pivotCols[i]);
                }
            }
            for (int i = 0; i < solutions.length; i++){
                System.out.printf("x%d = %.3f\n", i + 1, solutions[i]);
            }

        } else {
            System.out.println("SPL memiliki banyak solusi:");
            String[] solutions = new String[numVars];

            int freeVarCount = numVars - pivotCount;
            int[] freeVarIndices = new int[freeVarCount];
            String[] freeVarParams = new String[freeVarCount];

            int freeVarCounter = 0;
            for(int i=0; i < numVars; i++){
                if(!isPivotVar[i]){
                    String paramName = "s" + (freeVarCounter + 1);
                    solutions[i] = paramName;
                    freeVarIndices[freeVarCounter] = i;
                    freeVarParams[freeVarCounter] = paramName;
                    freeVarCounter++;
                }
            }

            // Matriks untuk menyimpan ekspresi solusi: [varIdx][0=konstanta, 1=koef_s, 2=koef_t, ...]
            double[][] solutionExpressions = new double[numVars][freeVarCount + 1];

            // Inisialisasi ekspresi untuk variabel bebas
            for(int i=0; i < freeVarCount; i++){
                int varIdx = freeVarIndices[i];
                solutionExpressions[varIdx][i+1] = 1.0; // x3 = s -> [0, 1, 0...], x4 = t -> [0, 0, 1, 0...]
            }

            // Substitusi Mundur
            for(int i = m.getRow() - 1; i >= 0; i--) {
                if(pivotCols[i] != -1) {
                    int pivotVar = pivotCols[i];
                    double pivotCoeff = m.getELmt(i, pivotVar);

                    // Ambil konstanta dari ruas kanan
                    solutionExpressions[pivotVar][0] = m.getELmt(i, numVars) / pivotCoeff;

                    // Kurangi dengan suku lain (pindah ruas)
                    for(int j = pivotVar + 1; j < numVars; j++){
                        double coeffInEq = m.getELmt(i, j) / pivotCoeff;

                        // Kurangi dengan konstanta dari variabel lain
                        solutionExpressions[pivotVar][0] -= coeffInEq * solutionExpressions[j][0];
                        // Kurangi dengan parameter dari variabel lain
                        for(int k=0; k < freeVarCount; k++){
                            solutionExpressions[pivotVar][k+1] -= coeffInEq * solutionExpressions[j][k+1];
                        }
                    }
                }
            }

            // Bangun string dari hasil ekspresi
            for(int i=0; i<numVars; i++){
                if(isPivotVar[i]){
                    StringBuilder sb = new StringBuilder();
                    double constant = solutionExpressions[i][0];
                    if(constant != 0.0 || (freeVarCount == 0 && constant == 0.0)){
                        sb.append(String.format("%.3f", constant));
                    }

                    for(int k=0; k < freeVarCount; k++){
                        double coeff = solutionExpressions[i][k+1];
                        if(coeff != 0.0){
                            if(sb.length() > 0 && coeff > 0) sb.append(" + ");
                            else if(coeff < 0) sb.append(" - ");

                            if (Math.abs(coeff) != 1.0) sb.append(String.format("%.3f", Math.abs(coeff)));
                            sb.append(freeVarParams[k]);
                        }
                    }
                    if(sb.length() == 0) sb.append("0");
                    solutions[i] = sb.toString();
                }
            }

            for(int i=0; i<numVars; i++){
                System.out.printf("x%d = %s\n", i+1, solutions[i]);
            }
        }
    }

    public void invers(Matrix augmented){
        InversSolver solver = new InversSolver();
        solver.solveWithInverse(augmented);
    }
}