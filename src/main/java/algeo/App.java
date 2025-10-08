//package algeo;
//
//import javafx.application.Application;
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.layout.*;
//import javafx.stage.Stage;
//
//import java.io.ByteArrayOutputStream;
//import java.io.PrintStream;
//import java.util.Scanner;
//
//public class App extends Application {
//
//    private Stage primaryStage;
//    private Scene mainMenuScene;
//
//    // Metode untuk menangkap output konsol
//    private String captureOutput(Runnable task) {
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        PrintStream ps = new PrintStream(baos);
//        PrintStream old = System.out;
//        System.setOut(ps);
//
//        task.run();
//
//        System.out.flush();
//        System.setOut(old);
//        return baos.toString();
//    }
//
//    @Override
//    public void start(Stage stage) {
//        primaryStage = stage;
//        primaryStage.setTitle("Kalkulator Matriks Algeo");
//
//        // --- Layout Menu Utama ---
//        VBox mainMenuLayout = new VBox(20);
//        mainMenuLayout.setAlignment(Pos.CENTER);
//        mainMenuLayout.setPadding(new Insets(25));
//
//        Label titleLabel = new Label("Kalkulator Matriks");
//        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
//
//        Button btnSpl = new Button("Sistem Persamaan Linier");
//        Button btnDeterminan = new Button("Determinan");
//        Button btnInvers = new Button("Matriks Balikan");
//        Button btnInterpolasi = new Button("Interpolasi");
//        Button btnRegresi = new Button("Regresi Polinomial");
//
//        // Atur ukuran tombol
//        btnSpl.setMaxWidth(Double.MAX_VALUE);
//        btnDeterminan.setMaxWidth(Double.MAX_VALUE);
//        btnInvers.setMaxWidth(Double.MAX_VALUE);
//        btnInterpolasi.setMaxWidth(Double.MAX_VALUE);
//        btnRegresi.setMaxWidth(Double.MAX_VALUE);
//
//        // Aksi Tombol
//        btnSpl.setOnAction(e -> primaryStage.setScene(createSplScene()));
//        btnDeterminan.setOnAction(e -> primaryStage.setScene(createDeterminanScene()));
//        btnInvers.setOnAction(e -> primaryStage.setScene(createInversScene()));
//        btnInterpolasi.setOnAction(e -> primaryStage.setScene(createInterpolasiScene()));
//        // btnRegresi.setOnAction(e -> primaryStage.setScene(createRegresiScene())); // Untuk nanti
//
//        mainMenuLayout.getChildren().addAll(titleLabel, btnSpl, btnDeterminan, btnInvers, btnInterpolasi, btnRegresi);
//        mainMenuScene = new Scene(mainMenuLayout, 400, 400);
//
//        primaryStage.setScene(mainMenuScene);
//        primaryStage.show();
//    }
//
//    // --- Scene untuk SPL ---
//    private Scene createSplScene() {
//        GridPane grid = createInputGridLayout("Sistem Persamaan Linier");
//
//        ComboBox<String> methodComboBox = new ComboBox<>();
//        methodComboBox.getItems().addAll(
//                "1. Metode Eliminasi Gauss",
//                "2. Metode Eliminasi Gauss-Jordan",
//                "3. Metode Kaidah Cramer",
//                "4. Metode Matriks Balikan"
//        );
//        methodComboBox.setValue("1. Metode Eliminasi Gauss");
//
//        grid.add(new Label("Metode:"), 0, 0);
//        grid.add(methodComboBox, 1, 0);
//
//        TextArea resultArea = new TextArea();
//        resultArea.setEditable(false);
//
//        Button calculateButton = new Button("Hitung");
//        calculateButton.setOnAction(e -> {
//            TextArea matrixInput = (TextArea) grid.lookup("#matrixInput");
//            String inputText = matrixInput.getText();
//            Scanner textScanner = new Scanner(inputText);
//
//            String selectedMethod = methodComboBox.getValue();
//
//            String output = captureOutput(() -> {
//                try {
//                    String[] lines = inputText.split("\n");
//                    int rows = lines.length;
//                    int cols = lines[0].trim().split("\\s+").length;
//
//                    Matrix matrix = new Matrix(rows, cols);
//                    matrix.readMatrix(new Scanner(inputText)); // Gunakan scanner baru dari teks
//
//                    Spl splSolver = new Spl();
//
//                    System.out.println("Matriks Input:");
//                    matrix.printMatrix();
//                    System.out.println("\n--- PROSES ---");
//
//                    if (selectedMethod.startsWith("1")) {
//                        splSolver.gauss(matrix);
//                        splSolver.printSPL(matrix);
//                    } else if (selectedMethod.startsWith("2")) {
//                        splSolver.gaussJordan(matrix);
//                        splSolver.printSPL(matrix);
//                    } else if (selectedMethod.startsWith("3")) {
//                        splSolver.kaidahCramer(matrix);
//                    } else if (selectedMethod.startsWith("4")) {
//                        splSolver.invers(matrix);
//                    }
//                } catch (Exception ex) {
//                    System.out.println("Error pada input atau perhitungan: " + ex.getMessage());
//                }
//            });
//            resultArea.setText(output);
//        });
//
//        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
//        layout.setPadding(new Insets(10));
//        VBox.setVgrow(resultArea, Priority.ALWAYS);
//
//        return new Scene(layout, 600, 500);
//    }
//
//    // --- Scene untuk Determinan ---
//    private Scene createDeterminanScene() {
//        GridPane grid = createInputGridLayout("Determinan Matriks");
//
//        ComboBox<String> methodComboBox = new ComboBox<>();
//        methodComboBox.getItems().addAll(
//                "1. Metode Ekspansi Kofaktor",
//                "2. Metode Reduksi Baris (OBE)"
//        );
//        methodComboBox.setValue("1. Metode Ekspansi Kofaktor");
//
//        grid.add(new Label("Metode:"), 0, 0);
//        grid.add(methodComboBox, 1, 0);
//
//        TextArea resultArea = new TextArea();
//        resultArea.setEditable(false);
//
//        Button calculateButton = new Button("Hitung");
//        calculateButton.setOnAction(e -> {
//            TextArea matrixInput = (TextArea) grid.lookup("#matrixInput");
//            String inputText = matrixInput.getText();
//
//            String selectedMethod = methodComboBox.getValue();
//
//            String output = captureOutput(() -> {
//                try {
//                    String[] lines = inputText.split("\n");
//                    int rows = lines.length;
//                    int cols = lines[0].trim().split("\\s+").length;
//
//                    if(rows != cols){
//                        System.out.println("Error: Matriks harus persegi!");
//                        return;
//                    }
//
//                    Matrix matrix = new Matrix(rows, cols);
//                    matrix.readMatrix(new Scanner(inputText));
//
//                    Determinan detSolver = new Determinan();
//                    double result;
//
//                    if (selectedMethod.startsWith("1")) {
//                        result = detSolver.ekspansiKofaktor(matrix);
//                    } else {
//                        result = detSolver.reduksiBaris(matrix);
//                    }
//                    System.out.println("\n--- HASIL AKHIR ---");
//                    System.out.printf("Determinan = %.3f\n", result);
//
//                } catch (Exception ex) {
//                    System.out.println("Error pada input atau perhitungan: " + ex.getMessage());
//                }
//            });
//            resultArea.setText(output);
//        });
//
//        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
//        layout.setPadding(new Insets(10));
//        VBox.setVgrow(resultArea, Priority.ALWAYS);
//
//        return new Scene(layout, 600, 500);
//    }
//
//    // --- Scene untuk Invers ---
//    private Scene createInversScene() {
//        // Implementasi serupa dengan Determinan
//        GridPane grid = createInputGridLayout("Matriks Balikan");
//
//        ComboBox<String> methodComboBox = new ComboBox<>();
//        methodComboBox.getItems().addAll(
//                "1. Metode Augmentasi (Gauss-Jordan)",
//                "2. Metode Adjoin"
//        );
//        methodComboBox.setValue("1. Metode Augmentasi (Gauss-Jordan)");
//
//        grid.add(new Label("Metode:"), 0, 0);
//        grid.add(methodComboBox, 1, 0);
//
//        TextArea resultArea = new TextArea();
//        resultArea.setEditable(false);
//
//        Button calculateButton = new Button("Hitung");
//        calculateButton.setOnAction(e -> {
//            TextArea matrixInput = (TextArea) grid.lookup("#matrixInput");
//            String inputText = matrixInput.getText();
//
//            String selectedMethod = methodComboBox.getValue();
//
//            String output = captureOutput(() -> {
//                try {
//                    String[] lines = inputText.split("\n");
//                    int rows = lines.length;
//                    int cols = lines[0].trim().split("\\s+").length;
//
//                    if(rows != cols){
//                        System.out.println("Error: Matriks harus persegi!");
//                        return;
//                    }
//
//                    Matrix matrix = new Matrix(rows, cols);
//                    matrix.readMatrix(new Scanner(inputText));
//
//                    InversSolver invSolver = new InversSolver();
//                    Matrix result;
//
//                    if (selectedMethod.startsWith("1")) {
//                        result = invSolver.findInverseByAugment(matrix);
//                    } else {
//                        result = invSolver.findInverseByAdjoin(matrix);
//                    }
//
//                    System.out.println("\n--- HASIL AKHIR MATRIKS BALIKAN ---");
//                    if (result != null) {
//                        result.printMatrix();
//                    } else {
//                        System.out.println("Matriks tidak memiliki balikan (singular).");
//                    }
//
//                } catch (Exception ex) {
//                    System.out.println("Error pada input atau perhitungan: " + ex.getMessage());
//                }
//            });
//            resultArea.setText(output);
//        });
//
//        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
//        layout.setPadding(new Insets(10));
//        VBox.setVgrow(resultArea, Priority.ALWAYS);
//
//        return new Scene(layout, 600, 500);
//    }
//
//    // --- Scene untuk Interpolasi ---
//    private Scene createInterpolasiScene() {
//        // Implementasi serupa
//        GridPane grid = createInputGridLayout("Interpolasi");
//
//        ComboBox<String> methodComboBox = new ComboBox<>();
//        methodComboBox.getItems().addAll(
//                "1. Interpolasi Polinomial",
//                "2. Interpolasi Spline Bezier Kubik"
//        );
//        methodComboBox.setValue("1. Interpolasi Polinomial");
//
//        grid.add(new Label("Metode:"), 0, 0);
//        grid.add(methodComboBox, 1, 0);
//
//        TextArea resultArea = new TextArea();
//        resultArea.setEditable(false);
//
//        Button calculateButton = new Button("Hitung");
//        calculateButton.setOnAction(e -> {
//            TextArea matrixInput = (TextArea) grid.lookup("#matrixInput");
//            String inputText = matrixInput.getText();
//
//            String selectedMethod = methodComboBox.getValue();
//
//            String output = captureOutput(() -> {
//                try {
//                    Interpolasi interpolator = new Interpolasi();
//                    // Simulasi baca input manual
//                    interpolator.bacaInputManual(new Scanner(inputText));
//
//                    if (selectedMethod.startsWith("1")) {
//                        // Tidak perlu scanner lagi karena kita tidak minta input estimasi di GUI ini
//                        interpolator.hitungPolinomial(new Scanner("q"));
//                    } else {
//                        interpolator.hitungSplineBezier();
//                    }
//                } catch (Exception ex) {
//                    System.out.println("Error pada input atau perhitungan: " + ex.getMessage());
//                }
//            });
//            resultArea.setText(output);
//        });
//
//        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
//        layout.setPadding(new Insets(10));
//        VBox.setVgrow(resultArea, Priority.ALWAYS);
//
//        return new Scene(layout, 600, 500);
//    }
//
//
//    // --- Helper untuk membuat layout input ---
//    private GridPane createInputGridLayout(String title) {
//        GridPane grid = new GridPane();
//        grid.setPadding(new Insets(10));
//        grid.setVgap(8);
//        grid.setHgap(10);
//
//        Label titleLabel = new Label(title);
//        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
//
//        TextArea matrixInput = new TextArea();
//        matrixInput.setId("matrixInput");
//        matrixInput.setPromptText("Masukkan matriks atau data di sini...\nSetiap elemen dipisah spasi, setiap baris dipisah Enter.\nContoh:\n1 2 3\n4 5 6");
//        matrixInput.setPrefRowCount(8);
//
//        Button backButton = new Button("Kembali ke Menu Utama");
//        backButton.setOnAction(e -> primaryStage.setScene(mainMenuScene));
//
//        GridPane titleBar = new GridPane();
//        titleBar.add(titleLabel, 0, 0);
//        titleBar.add(backButton, 1, 0);
//        ColumnConstraints col1 = new ColumnConstraints();
//        col1.setHgrow(Priority.ALWAYS);
//        titleBar.getColumnConstraints().addAll(col1, new ColumnConstraints());
//
//        grid.add(titleBar, 0, 1, 2, 1);
//        grid.add(new Label("Input Data:"), 0, 2);
//        grid.add(matrixInput, 0, 3, 2, 1);
//
//        return grid;
//    }
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//}