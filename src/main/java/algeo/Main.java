package algeo;
import java.util.Scanner;

public class Main {
    public static void mainMenu() {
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

    public static void splMenu(Scanner scanner) {
        System.out.println("\n----- SPL -----");
        System.out.println("Pilihan Menu:");
        System.out.println("1. Metode Eliminasi Gauss");
        System.out.println("2. Metode Eliminasi Gauss-Jordan");
        System.out.println("3. Metode Kaidah Cramer");
        System.out.println("4. Metode Matriks Balikan");
        System.out.println("0. Main Menu");

        System.out.print("Input pilihan anda (1-4): ");
        String option1 = scanner.nextLine();
        while (!option1.equals("0") && !option1.equals("1") && !option1.equals("2") && !option1.equals("3") && !option1.equals("4")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-4): ");
            option1 = scanner.nextLine();
        }
        System.out.println("\n--- OPSI MATRIKS ---");
        System.out.println("1. Input Manual");
        System.out.println("2. File");

        System.out.print("Input pilihan anda (1-2): ");
        String option1_1 = scanner.nextLine();
        while (!option1_1.equals("1") && !option1_1.equals("2")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-2): ");
            option1_1 = scanner.nextLine();
        }
        if (option1_1.equals(("1"))) {
            System.out.print("Masukkan row: ");
            int tempRow = scanner.nextInt();

            System.out.print("Masukkan col: ");
            int tempCol = scanner.nextInt();

            // GAUSS
            switch (option1) {
                case "0" -> {
                    return;
                }
                case "1" -> {
                    System.out.println("\n---- SPL: GAUSS ----\n");
                    Matrix matriksSPL = new Matrix(tempRow, tempCol);
                    System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                    matriksSPL.readMatrix();

<<<<<<< Updated upstream
                // GAUSS
                if (option1.equals("1")){
                    System.out.println("\n--- OPSI MATRIKS ---");
                    System.out.println("1. Input Manual");
                    System.out.println("2. File");

                    System.out.print("Input pilihan anda (1-2): ");
                    String option1_1 = scanner.nextLine();
                    while (!option1_1.equals("1") && !option1_1.equals("2")){
                        System.out.println("ULANG! Input belum sesuai!");
                        System.out.print("Input pilihan anda (1-2): ");
                        option1_1 = scanner.nextLine();
                    }

                    if (option1_1.equals(("1"))){
                        System.out.println("\n---- SPL: GAUSS ----\n");
                        System.out.print("Masukkan row: ");
                        int tempRow = scanner.nextInt();

                        System.out.print("Masukkan col: ");
                        int tempCol = scanner.nextInt();
                        System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan kolom dibatasi enter: ");
                        Matrix matriksSPL = new Matrix(tempRow, tempCol);
                        matriksSPL.readMatrix();

                        Spl opsiSpl = new Spl();
                        opsiSpl.gauss(matriksSPL);
                        System.out.println("\nBentuk Matriks Final: ");
                        matriksSPL.printMatrix();
                        opsiSpl.printSPL(matriksSPL);
                    }
                } else if (option1.equals("2")){
                    System.out.println("\n--- OPSI MATRIKS ---");
                    System.out.println("1. Input Manual");
                    System.out.println("2. File");

                    System.out.print("Input pilihan anda (1-2): ");
                    String option1_2 = scanner.nextLine();
                    while (!option1_2.equals("1") && !option1_2.equals("2")){
                        System.out.println("ULANG! Input belum sesuai!");
                        System.out.print("Input pilihan anda (1-2): ");
                        option1_2 = scanner.nextLine();
                    }

                    if (option1_2.equals(("1"))){
                        System.out.println("---- SPL: GAUSS-JORDAN ----\n");
                        System.out.print("Masukkan row: ");
                        int tempRow = scanner.nextInt();

                        System.out.print("Masukkan col: ");
                        int tempCol = scanner.nextInt();
                        System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan kolom dibatasi enter: ");
                        Matrix matriksSPL = new Matrix(tempRow, tempCol);
                        matriksSPL.readMatrix();

                        Spl opsiSpl = new Spl();
                        opsiSpl.gaussJordan(matriksSPL);
                        System.out.println("\nBentuk Matriks Final: ");
                        matriksSPL.printMatrix();
                        opsiSpl.printSPL(matriksSPL);
                    }
                } else if (option1.equals("3")){
                    System.out.println("\n--- OPSI MATRIKS ---");
                    System.out.println("1. Input Manual");
                    System.out.println("2. File");

                    System.out.print("Input pilihan anda (1-2): ");
                    String option1_2 = scanner.nextLine();
                    while (!option1_2.equals("1") && !option1_2.equals("2")){
                        System.out.println("ULANG! Input belum sesuai!");
                        System.out.print("Input pilihan anda (1-2): ");
                        option1_2 = scanner.nextLine();
                    }

                    if (option1_2.equals(("1"))){
                        System.out.println("---- SPL: KAIDAH CRAMER ----\n");
                        System.out.print("Masukkan row: ");
                        int tempRow = scanner.nextInt();

                        System.out.print("Masukkan col: ");
                        int tempCol = scanner.nextInt();
                        System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                        Matrix matriksSPL = new Matrix(tempRow, tempCol);
                        matriksSPL.readMatrix();

                        Spl opsiSpl = new Spl();
                        opsiSpl.kaidahCramer(matriksSPL);
                    }
=======
                    Spl opsiSpl = new Spl();
                    opsiSpl.gauss(matriksSPL);
                    System.out.println("\nBentuk Matriks Final: ");
                    matriksSPL.printMatrix();
                    opsiSpl.printSPL(matriksSPL);
>>>>>>> Stashed changes
                }
                case "2" -> {
                    System.out.println("---- SPL: GAUSS-JORDAN ----\n");
                    Matrix matriksSPL = new Matrix(tempRow, tempCol);
                    System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                    matriksSPL.readMatrix();

                    Spl opsiSpl = new Spl();
                    opsiSpl.gaussJordan(matriksSPL);
                    System.out.println("\nBentuk Matriks Final: ");
                    matriksSPL.printMatrix();
                    opsiSpl.printSPL(matriksSPL);
                }
                case "3" -> {
                    System.out.println("---- SPL: KAIDAH CRAMER ----\n");
                    while (tempRow != tempCol) {
                        System.out.println("INPUT SALAH! Cramer harus memiliki Row dan Col yang sama!");
                        System.out.print("Masukkan row: ");
                        tempRow = scanner.nextInt();

                        System.out.print("Masukkan col: ");
<<<<<<< Updated upstream
                        int tempCol = scanner.nextInt();
                        System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan kolom dibatasi enter: ");
                        Matrix matriksDet = new Matrix(tempRow, tempCol);
                        matriksDet.readMatrix();

                        System.out.println("Ekspansi Kofaktor secara baris ke-1");

                        Determinan det = new Determinan();
                        System.out.println("\nHasil dari determinan: " + det.ekspansiKofaktor(matriksDet));
=======
                        tempCol = scanner.nextInt();
>>>>>>> Stashed changes
                    }
                    System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                    Matrix matriksSPL = new Matrix(tempRow, tempCol);
                    matriksSPL.readMatrix();

                    Spl opsiSpl = new Spl();
                    opsiSpl.kaidahCramer(matriksSPL);
                }
                default -> {
                    System.out.println("---- SPL: MATRIX BALIKAN ----\n");
                    while (tempRow != tempCol) {
                        System.out.println("INPUT SALAH! Cramer harus memiliki Row dan Col yang sama!");
                        System.out.print("Masukkan row: ");
                        tempRow = scanner.nextInt();

                        System.out.print("Masukkan col: ");
<<<<<<< Updated upstream
                        int tempCol = scanner.nextInt();
                        System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan kolom dibatasi enter: ");
                        Matrix matriksDet = new Matrix(tempRow, tempCol);
                        matriksDet.readMatrix();

                        Determinan det = new Determinan();
                        System.out.println("\nHasil dari determinan: " + det.reduksiBaris(matriksDet));
=======
                        tempCol = scanner.nextInt();
>>>>>>> Stashed changes
                    }
                    System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                    Matrix matriksSPL = new Matrix(tempRow, tempCol);
                    matriksSPL.readMatrix();

                    Spl spl = new Spl();
                    spl.invers(matriksSPL);

                }
            }
        }
    }

    public static void determinanMenu(Scanner scanner) {
        System.out.println("----- Determinan -----");
        System.out.println("Pilihan Menu:");
        System.out.println("1. Metode Ekspansi Kofaktor");
        System.out.println("2. Metode Reduksi Baris (OBE)");

        System.out.print("Input pilihan anda (1-2): ");
        String option1 = scanner.nextLine();
        while (!option1.equals("1") && !option1.equals("2")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-2): ");
            option1 = scanner.nextLine();
        }
        System.out.println("--- OPSI MATRIKS ---");
        System.out.println("1. Input Manual");
        System.out.println("2. File");

        System.out.print("Input pilihan anda (1-2): ");
        String option2_1 = scanner.nextLine();
        while (!option2_1.equals("1") && !option2_1.equals("2")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-2): ");
            option2_1 = scanner.nextLine();
        }
        if (option2_1.equals("1")) {
            System.out.print("Masukkan row: ");
            int tempRow = scanner.nextInt();

            System.out.print("Masukkan col: ");
            int tempCol = scanner.nextInt();
            if (option1.equals("1")) {
                System.out.println("\n---- DETERMINAN: EKSPANSI KOFAKTOR ----\n");
                System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                Matrix matriksDet = new Matrix(tempRow, tempCol);
                matriksDet.readMatrix();

                System.out.println("Ekspansi Kofaktor secara baris ke-1");

                Determinan det = new Determinan();
                System.out.println("\nHasil dari determinan: " + det.ekspansiKofaktor(matriksDet));
            } else {
                System.out.println("\n---- DETERMINAN: REDUKSI BARIS OBE ----\n");
                System.out.println("Masukkan matrix dengan tiap kolom dibatasi spasi dan baris dibatasi enter: ");
                Matrix matriksDet = new Matrix(tempRow, tempCol);
                matriksDet.readMatrix();

                Determinan det = new Determinan();
                System.out.println("\nHasil dari determinan: " + det.reduksiBaris(matriksDet));
            }
        }
    }

    //BIKIN INVERS MENU BENTAR

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            mainMenu();
            String optionInput = scanner.nextLine();
            while (!optionInput.equals("0") && !optionInput.equals("1") && !optionInput.equals("2") && !optionInput.equals("3") && !optionInput.equals("4") && !optionInput.equals("5")) {
                System.out.println("\nULANG! Input belum sesuai!");
                System.out.print("Input pilihan anda (0-5): ");
                optionInput = scanner.nextLine();
            }
            if (optionInput.equals("0")){
                System.out.println("Makasih yak! Assalamualaikum");
                break;
            }
                switch (optionInput) {

                    // SPL
                    case "1":
                        splMenu(scanner);
                        break;
                    case "2":
                        determinanMenu(scanner);
                        break;
                    case "3":
                        System.out.println("--- OPSI MATRIKS ---");
                        System.out.println("1. Input Manual");
                        System.out.println("2. File");

                        System.out.print("Input pilihan anda (1-2): ");
                        String option2_2 = scanner.nextLine();
                        while (!option2_2.equals("1") && !option2_2.equals("2")) {
                            System.out.println("ULANG! Input belum sesuai!");
                            System.out.print("Input pilihan anda (1-2): ");
                            option2_2 = scanner.nextLine();
                        }
                        if (option2_2.equals("1")) {
                            InversSolver solver = new InversSolver();

                            solver.findInverseMenu();
                        }
                        break;
                }
//                inputValid = false;
            }
//        1 3 −2 0 2 0 0
//        0 0 1 2 0 3 1
//        0 0 0 0 0 1 1/3
//        0 0 0 0 0 0 0
        }

    }
