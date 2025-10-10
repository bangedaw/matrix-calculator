package algeo;
import java.lang.Math;

public class Determinan {
    public double ekspansiKofaktor(Matrix m) {
        if (m.getRow() != m.getCol()) {
            return Double.NaN;
        }
        else {
            if (m.getCol() == 1) {
                return m.getELmt(0, 0);
            } else if (m.getCol() == 2) {
                return ((m.getELmt(0, 0) * m.getELmt(1, 1)) - (m.getELmt(0, 1) * m.getELmt(1, 0)));
            }
                double det = 0;
                for (int i = 0; i < m.getCol(); i++) {
                    Matrix temp = m.submatrix(0,i);
                    double subDet = ekspansiKofaktor(temp);
                    if (Math.pow(-1,i) > 0){
                        System.out.printf("(%.3f * %.3f)", m.getELmt(0, i), subDet);
                    } else{
                        System.out.printf("(-(%.3f) * %.3f)", m.getELmt(0, i), subDet);
                    }
                    det += Math.pow(-1,i) * m.getELmt(0,i) * ekspansiKofaktor(temp);
                    if (i != (m.getCol() - 1)){
                        System.out.print(" + ");
                    }
                }
                return det;
        }
    }

    public double determinanAja(Matrix m) {
        if (m.getRow() != m.getCol()) {
            return Double.NaN;
        }
        else {
            if (m.getCol() == 1) {
                return m.getELmt(0, 0);
            } else if (m.getCol() == 2) {
                return ((m.getELmt(0, 0) * m.getELmt(1, 1)) - (m.getELmt(0, 1) * m.getELmt(1, 0)));
            }
            double det = 0;
            for (int i = 0; i < m.getCol(); i++) {
                Matrix temp = m.submatrix(0,i);
                det += Math.pow(-1,i) * m.getELmt(0,i) * ekspansiKofaktor(temp);
            }
            return det;
        }
    }

    public double reduksiBaris(Matrix m){ //basically pake gauss cuma bedanya dia ngetrack jg kayak kalo dituker tuh brp kali karena ya aturannya gt dah
        if (m.getCol() != m.getRow()){
            return Double.NaN;
        } else{
            double nTuker = 1.0;

            int prosesRow = 0;
            int prosesCol = 0;

            while (prosesRow < m.getRow() && prosesCol < m.getCol()) {
                int idx = m.findNol(prosesRow, prosesCol);
                if (idx != -1) {

                    if (idx != prosesRow) {
                        m.tukerBaris(prosesRow + 1, idx + 1); //tuker sama yang ga 0 ke baris lain
                        nTuker *= -1;
                        System.out.println("*) Menempatkan angka bukan nol pertama di baris ke-" + (prosesRow + 1));
                        m.printMatrix();
                    }

                    double val = m.getELmt(prosesRow, prosesCol);
                    nTuker *= val;
                    m.kaliBaris(prosesRow + 1, (1.0 / val)); //bikin jadi 1
                    System.out.println("*) Membuat angka bukan nol pertama menjadi 1 pada baris ke-" + (prosesRow + 1));
                    m.printMatrix();
                    for (int i = prosesRow + 1; i < m.getRow(); i++) {
                        double x = m.getELmt(i, prosesCol);
                        if (x != 0) {
                            m.tambahBaris(i + 1, prosesRow + 1, -x);
                            System.out.println("*) Membuat angka dibawah 1 menjadi 0 pada baris ke-" + (i + 1));
                            m.printMatrix();
                        }
                    }
                    prosesRow++;
                    prosesCol++;
                } else{
                    return 0;
                }
            }
            double hasil = 1.0;
            System.out.print(nTuker + " * ");
            for (int i = 0; i < m.getCol(); i++) {
                hasil *= m.getELmt(i,i);
                System.out.printf("%.3f", m.getELmt(i,i));
                if (i != m.getCol() - 1){
                    System.out.print(" * ");
                } else{
                    System.out.println("\n");
                }
            }
            return hasil * nTuker;
        }
    }
}