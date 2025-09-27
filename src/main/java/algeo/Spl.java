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
                m.kaliBaris(prosesRow + 1, (1 / val));
                System.out.println("*) Membuat angka bukan nol pertama menjadi 1 pada baris ke-" + (prosesRow + 1));
                m.printMatrix();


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
        int prosesRow = m.row - 1;

        while (prosesRow >= 0){
            int idx = m.findNolMundur(prosesRow);

            if (idx != -1){
                for (int i = prosesRow - 1; i >= 0; i--) { //fase mundur
                    double temp = m.getELmt(i, idx);
                    if (temp != 0){
                        m.tambahBaris(i + 1, prosesRow + 1, -temp);
                        System.out.println("*) Membuat angka diatas 1 menjadi 0 pada baris ke-" + (i + 1));
                        m.printMatrix();
                    }
                }
                prosesRow--;
            }
        }
    }


    public void kaidahCramer(Matrix m){
        Determinan det = new Determinan();
        Matrix a = new Matrix(m.row, m.col - 1);
        a = m.copyMatrixbuatCramer();
        System.out.println("Matriks A:");
        a.printMatrix();
        System.out.println("\nDETERMINAN DARI MATRIKS A:");
        double detA = det.determinanAja(a);
        System.out.println(detA);
        System.out.println();
        for (int i = 0; i < m.getCol()-1; i++) {
            System.out.println("A" + (i + 1) + ": ");
            Matrix temp = new Matrix(m.row,m.col-1);
            temp = m.copyMatrixbuatCramer();
            for (int j = 0; j < m.getRow(); j++) {
                temp.setElmt(j,i,m.getELmt(j,m.getCol()-1));
            }
            temp.printMatrix();
            System.out.print("\nx" + (i + 1) + " = det(A" + (i + 1) + ")/det(A) = " + det.determinanAja(temp) + "/" + detA + " = " + (det.determinanAja(temp) / detA + "\n"));
        }
    }

    public void printSPL(Matrix m){ // belom yang kalo dia solusi unik
        System.out.println("---- KESIMPULAN ----");
        for (int i = 0; i < m.getRow(); i++) {
            boolean baris0 = true;
            for (int j = 0; j < m.getCol()-1; j++) {
                if (m.getELmt(i,j) != 0){
                    baris0 = false;
                    break;
                }
            }
            if (baris0 && m.getELmt(i, m.getCol() - 1) == 0){
                System.out.println("SPL memiliki banyak solusi!");
                return;
            } else if (!baris0 && m.getELmt(i, m.getCol() - 1) != 0){
                System.out.println("SPL tidak memiliki solusi!");
                return;
            } else{
                System.out.println("SPL punya solusi unik: ");
                return;
            }
        }
    }

    public void invers(Matrix augmented){
        InversSolver solver = new InversSolver();
        solver.solveWithInverse(augmented);
    }
}