package algeo;
import java.util.Scanner;

public class Main {
    public static void mainMenu() {
        System.out.println("\n");
        System.out.print("██╗███╗   ██╗████████╗███████╗██████╗ ██╗   ██╗██████╗ ███████╗██╗    ██████╗ ██╗ █████╗ ███╗   ███╗███████╗████████╗███████╗██████╗ \n" +
                "██║████╗  ██║╚══██╔══╝██╔════╝██╔══██╗██║   ██║██╔══██╗██╔════╝██║    ██╔══██╗██║██╔══██╗████╗ ████║██╔════╝╚══██╔══╝██╔════╝██╔══██╗\n" +
                "██║██╔██╗ ██║   ██║   █████╗  ██████╔╝██║   ██║██████╔╝███████╗██║    ██║  ██║██║███████║██╔████╔██║█████╗     ██║   █████╗  ██████╔╝\n" +
                "██║██║╚██╗██║   ██║   ██╔══╝  ██╔══██╗██║   ██║██╔═══╝ ╚════██║██║    ██║  ██║██║██╔══██║██║╚██╔╝██║██╔══╝     ██║   ██╔══╝  ██╔══██╗\n" +
                "██║██║ ╚████║   ██║   ███████╗██║  ██║╚██████╔╝██║     ███████║██║    ██████╔╝██║██║  ██║██║ ╚═╝ ██║███████╗   ██║   ███████╗██║  ██║\n" +
                "╚═╝╚═╝  ╚═══╝   ╚═╝   ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝     ╚══════╝╚═╝    ╚═════╝ ╚═╝╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝   ╚═╝   ╚══════╝╚═╝  ╚═╝\n" +
                "                                                                                                                                     \n");
        System.out.println("---------- MATRIX APP ---------");
        System.out.println("Pilihan Menu:");
        System.out.println("0. Quit");
        System.out.println("1. Sistem Persamaan Linier");
        System.out.println("2. Determinan");
        System.out.println("3. Matriks Balikan");
        System.out.println("4. Interpolasi");
        System.out.println("5. Regresi Polinomial");

        System.out.print("Input pilihan anda (0-5): ");
    }

    public static Matrix getMatrixFromInput(Scanner scanner) {
        System.out.println("\n--- OPSI INPUT MATRIKS ---");
        System.out.println("1. Input Manual");
        System.out.println("2. Dari File (.txt)");
        System.out.print("Input pilihan anda (1-2): ");

        String option = scanner.nextLine();
        while (!option.equals("1") && !option.equals("2")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-2): ");
            option = scanner.nextLine();
        }

        Matrix matriksHasil;
        if (option.equals("1")) {
            // Logika Input Manual
            System.out.print("Masukkan jumlah baris: ");
            int tempRow = scanner.nextInt();
            System.out.print("Masukkan jumlah kolom: ");
            int tempCol = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            matriksHasil = new Matrix(tempRow, tempCol);
            System.out.println("Masukkan elemen matriks (dipisah spasi per elemen, enter per baris): ");
            matriksHasil.readMatrix();
        } else {
            // Logika Input dari File
            System.out.print("Masukkan path file (contoh: test/spl1.txt): ");
            String filePath = scanner.nextLine();
            matriksHasil = new Matrix(filePath);
        }
        return matriksHasil;
    }

    public static void splMenu(Scanner scanner) {
        System.out.println("\n----- SISTEM PERSAMAAN LINIER -----");
        System.out.println("Pilihan Metode:");
        System.out.println("1. Metode Eliminasi Gauss");
        System.out.println("2. Metode Eliminasi Gauss-Jordan");
        System.out.println("3. Metode Kaidah Cramer");
        System.out.println("4. Metode Matriks Balikan");
        System.out.print("Input pilihan anda (1-4): ");

        String option1 = scanner.nextLine();

        Matrix matriksSPL = getMatrixFromInput(scanner);
        if (!matriksSPL.isMatrixValid()) {
            System.out.println("Input matriks gagal, kembali ke menu utama.");
            return;
        }

        Spl opsiSpl = new Spl();
        switch (option1) {
            case "1" -> {
                System.out.println("\n---- HASIL SPL: GAUSS ----\n");
                opsiSpl.gauss(matriksSPL);
                System.out.println("\nBentuk Matriks Final: ");
                matriksSPL.printMatrix();
                opsiSpl.printSPL(matriksSPL);
            }
            case "2" -> {
                System.out.println("\n---- HASIL SPL: GAUSS-JORDAN ----\n");
                opsiSpl.gaussJordan(matriksSPL);
                System.out.println("\nBentuk Matriks Final: ");
                matriksSPL.printMatrix();
                opsiSpl.printSPL(matriksSPL);
            }
            case "3" -> {
                System.out.println("\n---- HASIL SPL: KAIDAH CRAMER ----\n");
                if (matriksSPL.getRow() != matriksSPL.getCol() - 1) {
                    System.out.println("Error: Matriks koefisien harus persegi untuk Kaidah Cramer.");
                    return;
                }
                opsiSpl.kaidahCramer(matriksSPL);
            }
            case "4" -> {
                System.out.println("\n---- HASIL SPL: METODE MATRIKS BALIKAN ----\n");
                if (matriksSPL.getRow() != matriksSPL.getCol() - 1) {
                    System.out.println("Error: Matriks koefisien harus persegi untuk metode balikan.");
                    return;
                }
                opsiSpl.invers(matriksSPL);
            }
            default -> System.out.println("Pilihan tidak valid.");
        }
    }

    public static void determinanMenu(Scanner scanner) {
        System.out.println("\n----- DETERMINAN -----");
        System.out.println("Pilihan Metode:");
        System.out.println("1. Metode Ekspansi Kofaktor");
        System.out.println("2. Metode Reduksi Baris (OBE)");
        System.out.print("Input pilihan anda (1-2): ");
        String option1 = scanner.nextLine();

        Matrix matriksDet = getMatrixFromInput(scanner);
        if (!matriksDet.isMatrixValid()) {
            System.out.println("Input matriks gagal, kembali ke menu utama.");
            return;
        }

        if (matriksDet.getRow() != matriksDet.getCol()){
            System.out.println("Error: Matriks harus persegi untuk dihitung determinannya.");
            return;
        }

        Determinan det = new Determinan();
        double hasilDet;
        if (option1.equals("1")) {
            System.out.println("\n---- HASIL DETERMINAN: EKSPANSI KOFAKTOR ----\n");
            System.out.println("Langkah-langkah Ekspansi Kofaktor (baris ke-1):");
            hasilDet = det.ekspansiKofaktor(matriksDet);
            System.out.printf("\nHasil akhir determinan: %.3f\n", hasilDet);
        } else if (option1.equals("2")){
            System.out.println("\n---- HASIL DETERMINAN: REDUKSI BARIS ----\n");
            hasilDet = det.reduksiBaris(matriksDet);
            System.out.printf("\nHasil akhir determinan: %.3f\n", hasilDet);
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void inversMenu(Scanner scanner){
        System.out.println("\n----- MATRIKS BALIKAN -----");
        Matrix matriksInvers = getMatrixFromInput(scanner);

        // Objek InversSolver akan menangani validasi selanjutnya
        InversSolver solver = new InversSolver();
        solver.findInverseMenu(matriksInvers);
    }

    public static void regresiMenu(Scanner scanner) {
        System.out.println("\n----- REGRESI POLINOMIAL BERGANDA -----");

        Matrix dataMatrix = getMatrixFromInput(scanner);
        if (!dataMatrix.isMatrixValid() || dataMatrix.getRow() == 0) {
            System.out.println("Input data gagal, kembali ke menu utama.");
            return;
        }

        System.out.print("Masukkan derajat polinomial yang diinginkan: ");
        int degree = scanner.nextInt();
        scanner.nextLine(); // Membersihkan buffer

        RegressionSolver regSolver = new RegressionSolver();
        regSolver.solve(dataMatrix, degree);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            mainMenu();
            String optionInput = scanner.nextLine();

            if (optionInput.equals("0")){
                System.out.println("\nTerima kasih telah menggunakan program ini! Sampai jumpa!");
                break;
            }

            switch (optionInput) {
                case "1" -> splMenu(scanner);
                case "2" -> determinanMenu(scanner);
                case "3" -> inversMenu(scanner);
//                 case "4" -> interpolasiMenu(scanner);
                 case "5" -> regresiMenu(scanner);
                default -> System.out.println("\nULANG! Input belum sesuai!");
            }
        }
    }
}