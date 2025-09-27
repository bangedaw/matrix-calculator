package algeo;
import java.util.Scanner;

public class Matrix {
    double[][] matriks;
    int row;
    int col;

    Scanner scanner = new Scanner(System.in);

    public Matrix(int rows, int cols) {
        this.matriks = new double[rows][cols];
        this.row = rows;
        this.col = cols;
    }

    public Matrix(Scanner Scanner) { //belom bikin yang baca dari file
        System.out.print("row 1-11: ");
        this.row = Scanner.nextInt();

        System.out.print("col 1-11: ");
        this.col = Scanner.nextInt();
        while (this.row > 11 || this.row <= 0 || this.col > 11 || this.col <= 0) {
            System.out.print("Ulang! row 1-11: ");
            this.row = Scanner.nextInt();

            System.out.print("col 1-11: ");
            this.col = Scanner.nextInt();

            if (this.row <= 11 && this.row > 0 && this.col <= 11 && this.col > 0) {
                break;
            }
        }
        this.matriks = new double[this.row][this.col];
        for (int i = 0; i < this.row; i++) {
            for (int j = 0; j < this.col; j++) {
                System.out.print("M[" + (i + 1) + "][" + (j + 1) + "]: ");
                this.matriks[i][j] = Scanner.nextDouble();
            }
        }
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    public double getELmt(int i, int j) {
        return this.matriks[i][j];
    }

    public void setElmt(int i, int j, double element) {
        this.matriks[i][j] = element;
    }

    public boolean isMatrixValid() {
        return (this.matriks != null);
    }

    public boolean kembar(Matrix m) {
        if (m == null) return false;
        if (getRow() == m.getRow() && getCol() == m.getCol()) {
            for (int i = 0; i < getRow(); i++) {
                for (int j = 0; j < getCol(); j++) {
                    if (getELmt(i, j) != m.getELmt(i, j)) return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    public Matrix transpose() {
        Matrix hasil = new Matrix(this.col, this.row);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                hasil.setElmt(j, i, getELmt(i, j));
            }
        }
        return hasil;
    }

    public void printMatrix() {
        for (int i = 0; i < getRow(); i++) {
            for (int j = 0; j < getCol(); j++) {
                double temp = getELmt(i,j);
                if (temp == -0.0){
                    temp = 0.0;
                }
                System.out.print(temp + " ");
            }
            System.out.println();
        }
    }

    public void readMatrix() {
        for (int i = 0; i < getRow(); i++) {
            for (int j = 0; j < getCol(); j++) {
                setElmt(i, j, scanner.nextDouble());
            }

        }
    }

    public void tukerBaris(int i, int j) {
        i--;
        j--;
        int n = 0;
        double temp;
        while (n < getCol()){
            temp = getELmt(i, n);
            setElmt(i, n, getELmt(j, n));
            setElmt(j, n, temp);
            n++;
        }
    }


    public void tambahBaris(int baris1, int baris2, double k) {
        baris1--;
        baris2--;
        int n = 0;
        double temp;
        while (n < getCol()){
            temp = getELmt(baris1, n);
            temp = temp + (k * getELmt(baris2, n));
            setElmt(baris1, n, temp);
            n++;
        }
    }

    public void kaliBaris(int baris, double k){
        baris--;
        int n = 0;
        double temp;
        while (n < getCol()){
            temp = getELmt(baris, n);
            temp *= k;
            setElmt(baris, n, temp);
            n++;
        }
    }

    public int findNol(int baris, int kolom) { //baris pertama yang elemennya ga nol di sebuah kolom
        for (int i = baris; i < getRow(); i++) {
            if (getELmt(i, kolom) != 0) {
                return i;
            }
        }
        return -1;
    }

    public int findNolMundur(int baris) {
        for (int i = 0; i < getCol(); i++) {
            if (getELmt(baris, i) == 1.0){
                return i;
            }
        }
        return -1;
    }

    public Matrix submatrix(int xRow, int xCol){
        Matrix temp = new Matrix(this.row - 1, this.col - 1);
        int tempRow = 0;
        for (int i = 0; i < this.getRow(); i++) {
            if (i == xRow){
                continue;
            }
            int tempCol = 0;
            for (int j = 0; j < this.getCol(); j++) {
                if (j == xCol){
                    continue;
                }
                temp.setElmt(tempRow, tempCol, getELmt(i,j));
                tempCol++;
            }
            tempRow++;
        }
        return temp;
    }

    public Matrix copyMatrixbuatCramer(){
        Matrix copyan = new Matrix(this.row, this.col-1);
        for (int i = 0; i < this.getRow(); i++) {
            for (int j = 0; j < this.getCol()-1; j++) {
                copyan.setElmt(i,j,this.getELmt(i,j));
            }
        }
        return copyan;
    }

    public Matrix multiply(Matrix other) {
        if (this.col != other.row) {
            System.out.println("Error: Dimensi matriks tidak valid untuk perkalian.");
            return null;
        }

        Matrix result = new Matrix(this.row, other.col);
        for (int i = 0; i < this.row; i++) {
            for (int j = 0; j < other.col; j++) {
                double sum = 0;
                for (int k = 0; k < this.col; k++) {
                    sum += this.getELmt(i, k) * other.getELmt(k, j);
                }
                result.setElmt(i, j, sum);
            }
        }
        return result;
    }

}
