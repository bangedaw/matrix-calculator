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
                    if (Math.pow(-1,i) > 0){
                        System.out.print("(" + m.getELmt(0,i) + "*" + ekspansiKofaktor(temp) + ")");
                    } else{
                        System.out.print("(-(" + m.getELmt(0,i) + ")*" + ekspansiKofaktor(temp) + ")");
                    }
                    det += Math.pow(-1,i) * m.getELmt(0,i) * ekspansiKofaktor(temp);
                    if (i != (m.getCol() - 1)){
                        System.out.print(" + ");
                    }
                }
                return det;
        }
    }
}