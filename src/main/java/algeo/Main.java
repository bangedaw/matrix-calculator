package algeo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // BUAT NGETES DOANG
//        System.out.print("Masukkan row: ");
//        int tempRow = scanner.nextInt();
//
//        System.out.print("Masukkan col: ");
//        int tempCol = scanner.nextInt();
//        Matrix m = new Matrix(tempRow, tempCol);
//        m.readMatrix();
//        m.printMatrix();
//        m.tukerBaris(1,2);
//        System.out.println();
//        m.printMatrix();
//        m.tambahBaris(1, 2, 4);
//        System.out.println();
//        m.printMatrix();
//        m.kaliBaris(1, 2);
//        System.out.println();
//        m.printMatrix();


        // belom kelar jujur
        System.out.println("----------MATRIX APP---------");
        System.out.println("Pilihan Menu:");
        System.out.println("0. Quit");
        System.out.println("1. Sistem Persamaan Linier");
        System.out.println("2. Determinan");
        System.out.println("3. Matriks Balikan");
        System.out.println("4. Interpolasi");
        System.out.println("5. Regresi Polinomial");

        System.out.print("Input pilihan anda (0-5): ");
        String optionInput = scanner.nextLine();
        while (!optionInput.equals("0") && !optionInput.equals("1") && !optionInput.equals("2") && !optionInput.equals("3") && !optionInput.equals("4") && !optionInput.equals("5")){
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (0-5): ");
            optionInput = scanner.nextLine();
        }
        boolean inputValid = true;
        while (inputValid){
            if (optionInput.equals("0")) break;
            else if (optionInput.equals("1")){
                //masuk ke spl
            }
        }

    }

}
