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
            int tempRow = Integer.parseInt(scanner.nextLine());
            System.out.print("Masukkan jumlah kolom: ");
            int tempCol = Integer.parseInt(scanner.nextLine());

            while (tempRow <= 0 || tempRow > 11 || tempCol <= 0 || tempCol > 11){
                System.out.println("Error! Min 1 dan Max 11 untuk baris dan kolom!");
                System.out.print("Masukkan jumlah baris: ");
                tempRow = Integer.parseInt(scanner.nextLine());
                System.out.print("Masukkan jumlah kolom: ");
                tempCol = Integer.parseInt(scanner.nextLine());
            }

            matriksHasil = new Matrix(tempRow, tempCol);
            System.out.println("Masukkan elemen matriks (dipisah spasi per elemen, enter per baris): ");
            matriksHasil.readMatrix(scanner);
            scanner.nextLine();
        } else {
            // Logika Input dari File
            System.out.println("Masukkan path file (contoh: test/spl1.txt): ");
            String filePath = scanner.nextLine();
            matriksHasil = new Matrix(filePath);
            while (matriksHasil.getCol() <= 0 || matriksHasil.getCol() > 1001 || matriksHasil.getRow() <= 0 || matriksHasil.getRow() > 1001){
                System.out.println("Error! Min 1 dan Max 1001 untuk baris dan kolom!");
                System.out.println("Masukkan path file (contoh: test/spl1.txt): ");
                filePath = scanner.nextLine();
                matriksHasil = new Matrix(filePath);
            }
        }
        return matriksHasil;
    }

    public static Matrix getPointFromInput(Scanner scanner) {
        System.out.println("\n--- OPSI INPUT Point ---");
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
            System.out.print("Masukkan jumlah baris atau banyaknya titik: ");
            int tempRow = scanner.nextInt();
            scanner.nextLine();

            while (tempRow <= 0 || tempRow > 11){
                System.out.println("Error! Min 1 dan Max 11 untuk banyaknya titik");
                System.out.print("Masukkan jumlah baris atau banyaknya titik: ");
                tempRow = scanner.nextInt();
                scanner.nextLine();
            }

            matriksHasil = new Matrix(tempRow, 2);
            System.out.println("Masukkan titik (x y, enter per baris): ");
            matriksHasil.readMatrix(scanner);
        } else {
            // Logika Input dari File
            System.out.println("Masukkan path file (contoh: test/spl1.txt): ");
            String filePath = scanner.nextLine();
            matriksHasil = new Matrix(filePath);
            while (matriksHasil.getCol() != 2 || matriksHasil.getRow() <= 1 || matriksHasil.getRow() > 1001){
                System.out.println("Error! Min 2 (Polinomial) atau 3 (Spline Bezier) dan Max 1001 untuk banyaknya titik dan formatnya harus x y yang dipisah spasi!");
                System.out.println("Masukkan path file (contoh: test/spl1.txt): ");
                filePath = scanner.nextLine();
                matriksHasil = new Matrix(filePath);
            }
        }
        return matriksHasil;
    }

    private static void askToSaveFile(Scanner scanner, String contentToSave) {
        System.out.print("\nApakah Anda ingin menyimpan hasil ke dalam file? (y/n): ");
        String choice = scanner.nextLine();
        while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
            System.out.print("Input tidak valid. Masukkan y atau n: ");
            choice = scanner.nextLine();
        }

        if (choice.equalsIgnoreCase("y")) {
            System.out.println("Masukkan path dan nama file (contoh: hasil/output.txt atau C:\\Users\\...\\output.txt): ");
            String filename = scanner.nextLine();

            FileSaver.saveTextToFileCLI(filename, contentToSave);
        }
    }

    public static void splMenu(Scanner scanner) {
        System.out.println("\n----- SPL -----");
        System.out.println("Pilihan Menu:");
        System.out.println("1. Metode Eliminasi Gauss");
        System.out.println("2. Metode Eliminasi Gauss-Jordan");
        System.out.println("3. Metode Kaidah Cramer");
        System.out.println("4. Metode Matriks Balikan");
        System.out.println("0. Main Menu");

        System.out.print("Input pilihan anda (0-4): ");
        String option1 = scanner.nextLine();
        while (!option1.equals("0") && !option1.equals("1") && !option1.equals("2") && !option1.equals("3") && !option1.equals("4")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (1-4): ");
            option1 = scanner.nextLine();
        }
        if (option1.equals("0")) return;

        Matrix matriksSPL = getMatrixFromInput(scanner);
        if (!matriksSPL.isMatrixValid()) {
            System.out.println("Input matriks gagal, kembali ke menu utama.");
            return;
        }
        Spl opsiSpl = new Spl();
        String nama = "";
        String hasil = "";
        Matrix originalMatriks = new Matrix(matriksSPL.getRow(), matriksSPL.getCol());
        for(int i=0; i<matriksSPL.getRow(); i++) {
            for(int j=0; j<matriksSPL.getCol(); j++) {
                originalMatriks.setElmt(i,j, matriksSPL.getELmt(i, j));
            }
        }

        // GAUSS
        switch (option1) {
            case "1" -> {
                System.out.println("\n---- SPL: GAUSS ----\n");
                opsiSpl.gauss(matriksSPL);
                System.out.println("\nBentuk Matriks Final: ");
                matriksSPL.printMatrix();
                nama = "GAUSS";
                System.out.println("---- KESIMPULAN ----");
                opsiSpl.printSPL(matriksSPL);
                hasil = opsiSpl.solusiSPL(matriksSPL);
            }
            case "2" -> {
                System.out.println("---- SPL: GAUSS-JORDAN ----\n");
                opsiSpl.gaussJordan(matriksSPL);
                System.out.println("\nBentuk Matriks Final: ");
                matriksSPL.printMatrix();
                nama = "GAUSS-JORDAN";
                System.out.println("---- KESIMPULAN ----");
                opsiSpl.printSPL(matriksSPL);
                hasil = opsiSpl.solusiSPL(matriksSPL);
            }
            case "3" -> {
                System.out.println("---- SPL: KAIDAH CRAMER ----\n");
                if(matriksSPL.getRow() != matriksSPL.getCol() - 1) {
                    System.out.println("SALAH! Metode Kaidah Cramer harus memiliki Row dan Col yang sama!");
                    System.out.println("Untuk input manual, min 1 dan max 11x11. Untuk input file, min 1 dan max 1001");
                    return;
                }
                nama = "KAIDAH CRAMER";
                opsiSpl.kaidahCramer(matriksSPL);
                hasil = opsiSpl.kaidahCramerSilent(matriksSPL);
            }
            case "4" -> {
                System.out.println("---- SPL: MATRIKS BALIKAN ----\n");
                if (matriksSPL.getRow() != matriksSPL.getCol() - 1) {
                    System.out.println("SALAH! Metode Matriks Balikan harus memiliki Row dan Col yang sama!");
                    System.out.println("Untuk input manual, min 1 dan max 11x11. Untuk input file, min 1 dan max 1001");
                    return;
                }
                nama = "MATRIKS BALIKAN";
                opsiSpl.invers(matriksSPL);
                hasil = opsiSpl.inversSilent(matriksSPL);

            }
        }
        String contentToSave = "Metode Penyelesaian: " + nama + "\n\n" +
                "Input Matriks:\n" + originalMatriks.toString() + "\n\n" +
                "Hasil SPL:\n" + hasil;
        askToSaveFile(scanner, contentToSave);
    }


    public static void determinanMenu(Scanner scanner) {
        System.out.println("----- DETERMINAN -----");
        System.out.println("Pilihan Menu:");
        System.out.println("1. Metode Ekspansi Kofaktor");
        System.out.println("2. Metode Reduksi Baris (OBE)");
        System.out.println("0. Main Menu");

        System.out.print("Input pilihan anda (0-2): ");
        String option1 = scanner.nextLine();
        while (!option1.equals("0") && !option1.equals("1") && !option1.equals("2")) {
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (0-2): ");
            option1 = scanner.nextLine();
        }
        if (option1.equals("0")) return;
        Matrix matriksDet = getMatrixFromInput(scanner);
        if (!matriksDet.isMatrixValid()) {
            System.out.println("Input matriks gagal, kembali ke menu utama.");
            return;
        }
        if (matriksDet.getRow() != matriksDet.getCol()){
            System.out.println("Matriks harus persegi!");
            return;
        }

        Determinan det = new Determinan();
        String nama = "";
        double hasil = 0;

        if (option1.equals("1")) {
            System.out.println("\n---- DETERMINAN: EKSPANSI KOFAKTOR ----\n");
            System.out.println("Ekspansi Kofaktor secara baris ke-1");
            hasil = det.ekspansiKofaktor(matriksDet);
            System.out.printf("\n\nHasil dari determinan: %.3f\n", det.ekspansiKofaktor(matriksDet));
        } else if (option1.equals("2")){
            System.out.println("\n---- DETERMINAN: REDUKSI BARIS OBE ----\n");
            hasil = det.reduksiBaris(matriksDet);
            System.out.printf("\n\nHasil dari determinan: %.3f\n", det.reduksiBaris(matriksDet));
        }
        String contentToSave = "Metode: " + nama + "\n\n" +
                "Input Matriks:\n" + matriksDet.toString() + "\n\n" +
                "Hasil Determinan: " + String.format("%.3f", hasil);
        askToSaveFile(scanner, contentToSave);

    }

    public static void inversMenu(Scanner scanner){
        System.out.println("----- MATRIKS BALIKAN -----");

        System.out.println("\nPilihan Menu:");
        System.out.println("1. Metode Augmentasi (Reduksi Baris)");
        System.out.println("2. Metode Adjoin");
        System.out.println("0. Main Menu");
        System.out.print("Input pilihan Anda (0-2): ");
        String choice = scanner.next();
        InversSolver opsiInvers = new InversSolver();

        String nama = "";
        while (!choice.equals("0") && !choice.equals("1") && !choice.equals("2")){
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (0-2): ");
            choice = scanner.next();
        }
        if (choice.equals("0")) return;
        Matrix inverseMatrix = null;
        scanner.nextLine();
        Matrix matriksInvers = getMatrixFromInput(scanner);

        Matrix originalMatriks = new Matrix(matriksInvers.getRow(),  matriksInvers.getCol());
        for(int i=0; i<matriksInvers.getRow(); i++) {
            for(int j=0; j<matriksInvers.getCol(); j++) {
                originalMatriks.setElmt(i,j, matriksInvers.getELmt(i, j));
            }
        }

        if (!matriksInvers.isMatrixValid()){
            System.out.println("\nMatriks tidak valid!");
            return;
        }
        if (matriksInvers.getRow() != matriksInvers.getCol()) {
            System.out.println("\nError: Matriks harus persegi untuk memiliki balikan.");
            return;
        }

        if (choice.equals("1")) {
            nama = "Augmentasi (Reduksi Baris)";
            inverseMatrix = opsiInvers.findInverseByAugment(matriksInvers);
        } else {
            inverseMatrix = opsiInvers.findInverseByAdjoin(matriksInvers);
        }

        // Tampilkan hasil akhir
        if (inverseMatrix == null) {
            System.out.println("\nMatriks input adalah matriks singular (determinan = 0), sehingga tidak memiliki balikan.");
        } else {
            System.out.println("\n---- HASIL AKHIR MATRIKS BALIKAN ----");
            inverseMatrix.printMatrix();
        }

        String contentToSave = "Metode: " + nama + "\n\n" +
                "Input Matriks:\n" + originalMatriks.toString() + "\n\n" +
                "Hasil Balikan:\n" + matriksInvers.toString() + "\n\n";
        askToSaveFile(scanner, contentToSave);

    }

    public static void runInterpolasiMenu(Scanner scanner) {
        System.out.println("\n----- INTERPOLASI -----");
        System.out.println("Pastikan data anda hanya memiliki 2 kolom (x dan y).");
        System.out.println("\nPilihan Menu:");
        System.out.println("1. Interpolasi Polinomial");
        System.out.println("2. Interpolasi Spline Bezier Kubik");
        System.out.println("0. Main Menu");
        System.out.print("Pilih metode (0-2): ");
        String option = scanner.nextLine();
        while (!option.equals("0") && !option.equals("1") && !option.equals("2")){
            System.out.println("ULANG! Input belum sesuai!");
            System.out.print("Input pilihan anda (0-2): ");
            option = scanner.nextLine();
        }
        if (option.equals("0")) return;

        Matrix pointsMatrix = getPointFromInput(scanner);
        if (!pointsMatrix.isMatrixValid()) {
            System.out.println("Input titik gagal, kembali ke menu utama.");
            return;
        }

        Interpolasi opsiInterpolasi = new Interpolasi();
        boolean valid = opsiInterpolasi.setDataFromMatrix(pointsMatrix);
        String nama = "";
        String hasil = "";

        if (valid) {
            if (option.equals("1")) {
                nama = "Interpolasi Polinomial";
                double[] koefisien = opsiInterpolasi.hitungPolinomial();
                hasil = opsiInterpolasi.getPolinomialAsString(koefisien);

                System.out.print("\nMasukkan nilai x untuk diestimasi (ketik huruf untuk keluar): ");
                while (true) {
                    String nextInput = scanner.nextLine();
                    if (nextInput.isEmpty()) continue;
                    try {
                        double x_est = Double.parseDouble(nextInput);
                        double y_est = opsiInterpolasi.hitungNilaiY(koefisien, x_est);
                        System.out.printf("-> Nilai P(%.3f) adalah = %.3f\n", x_est, y_est);
                        System.out.print("\nMasukkan nilai x lain untuk diestimasi (ketik huruf untuk keluar): ");
                    } catch (NumberFormatException e) {
                        break;
                    }
                }

            } else { // Opsi 2: Spline Bezier
                if (pointsMatrix.getRow() < 3) return;
                nama = "Interpolasi Spline Bezier";
                opsiInterpolasi.hitungSplineBezier();
                // Untuk Spline Bezier, kita bisa buat string hasil manual jika perlu disimpan
                hasil = opsiInterpolasi.getSplineBezierAsString();
            }

            String contentToSave = "Metode Interpolasi: " + nama + "\n\n" +
                    "Input Titik:\n" + pointsMatrix.toString() + "\n\n" +
                    hasil;
            askToSaveFile(scanner, contentToSave);
        }
    }

    public static void regresiMenu(Scanner scanner) {
        System.out.println("\n----- REGRESI POLINOMIAL BERGANDA -----");
        System.out.println("Yakin ingin menlanjutkan Regresi Polinomial Berganda? (y/n)");
        String choice = scanner.next();

        while (!choice.equals("y") && !choice.equals("n")){
            System.out.println("Input salah! Harus y/n!");
            System.out.println("Yakin ingin menlanjutkan Regresi Polinomial Berganda? (y/n)");
            choice = scanner.next();
        }
        if (choice.equals("y")) return;
        
        Matrix dataMatrix = getMatrixFromInput(scanner);
        if (!dataMatrix.isMatrixValid() || dataMatrix.getRow() == 0) {
            System.out.println("Input data gagal, kembali ke menu utama.");
            return;
        }

        System.out.print("Masukkan derajat polinomial yang diinginkan: ");
        int degree = scanner.nextInt();
        scanner.nextLine();

        Regresi regSolver = new Regresi();
        regSolver.solve(dataMatrix, degree);
    }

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
                System.out.println("\nMakasih yak! Assalamualaikum\n");
                System.out.println(" ██████╗██╗   ██╗██╗  ██╗██╗   ██╗██████╗      █████╗ ██████╗ ███████╗███████╗\n" +
                        "██╔════╝██║   ██║██║ ██╔╝██║   ██║██╔══██╗    ██╔══██╗██╔══██╗██╔════╝██╔════╝\n" +
                        "██║     ██║   ██║█████╔╝ ██║   ██║██████╔╝    ███████║██████╔╝█████╗  ███████╗\n" +
                        "██║     ██║   ██║██╔═██╗ ██║   ██║██╔═══╝     ██╔══██║██╔══██╗██╔══╝  ╚════██║\n" +
                        "╚██████╗╚██████╔╝██║  ██╗╚██████╔╝██║         ██║  ██║██║  ██║███████╗███████║\n" +
                        " ╚═════╝ ╚═════╝ ╚═╝  ╚═╝ ╚═════╝ ╚═╝         ╚═╝  ╚═╝╚═╝  ╚═╝╚══════╝╚══════╝\n" +
                        "                                                                              ");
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
                    inversMenu(scanner);
                    break;
                case "4":
                    runInterpolasiMenu(scanner);
                    break;
                case "5":
                    regresiMenu(scanner);
                    break;
            }
        }
//        1 3 −2 0 2 0 0
//        0 0 1 2 0 3 1
//        0 0 0 0 0 1 1/3
//        0 0 0 0 0 0 0
    }

}