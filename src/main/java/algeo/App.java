package algeo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

public class App extends Application {

    private Stage primaryStage;
    private Scene mainMenuScene;

    // Metode "ajaib" untuk menangkap semua System.out.println
    private String captureOutput(Runnable task) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out; // Simpan output asli
        System.setOut(ps); // Alihkan output ke stream kita

        try {
            task.run(); // Jalankan tugas yang mencetak ke konsol
        } finally {
            System.out.flush();
            System.setOut(oldOut); // Kembalikan output ke konsol asli
        }
        return baos.toString();
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Kalkulator Matriks Algeo");

        // --- Layout Menu Utama ---
        VBox mainMenuLayout = new VBox(15);
        mainMenuLayout.setAlignment(Pos.CENTER);
        mainMenuLayout.setPadding(new Insets(25));

        Label titleLabel = new Label("Kalkulator Matriks Aljabar Linier");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button btnSpl = new Button("Sistem Persamaan Linier");
        Button btnDeterminan = new Button("Determinan");
        Button btnInvers = new Button("Matriks Balikan");
        Button btnInterpolasi = new Button("Interpolasi");
        Button btnRegresi = new Button("Regresi Polinomial");

        Button[] buttons = {btnSpl, btnDeterminan, btnInvers, btnInterpolasi, btnRegresi};
        for (Button btn : buttons) {
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setStyle("-fx-font-size: 14px;");
        }

        // Aksi Tombol
        btnSpl.setOnAction(e -> primaryStage.setScene(createSplScene()));
        btnDeterminan.setOnAction(e -> primaryStage.setScene(createDeterminanScene()));
        btnInvers.setOnAction(e -> primaryStage.setScene(createInversScene()));
        btnInterpolasi.setOnAction(e -> primaryStage.setScene(createInterpolasiScene()));
        btnRegresi.setOnAction(e -> primaryStage.setScene(createRegresiScene()));

        mainMenuLayout.getChildren().addAll(titleLabel, new Separator(), btnSpl, btnDeterminan, btnInvers, btnInterpolasi, btnRegresi);
        mainMenuScene = new Scene(mainMenuLayout, 400, 350);

        primaryStage.setScene(mainMenuScene);
        primaryStage.show();
    }

    // --- Scene untuk SPL ---
    private Scene createSplScene() {
        GridPane grid = createInputGridLayout("Sistem Persamaan Linier");
        InputController inputController = (InputController) grid.getUserData();


        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Metode Eliminasi Gauss", "Metode Eliminasi Gauss-Jordan", "Metode Kaidah Cramer", "Metode Matriks Balikan");
        methodComboBox.setValue("Metode Eliminasi Gauss");

        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung");
        calculateButton.setOnAction(e -> {
            Matrix matrix = inputController.getMatrix();
            if (matrix == null || !matrix.isMatrixValid()) {
                resultArea.setText("Error: Input matriks tidak valid atau kosong.");
                return;
            }

            String selectedMethod = methodComboBox.getValue();
            String output = captureOutput(() -> {
                Spl splSolver = new Spl();
                System.out.println("Matriks Input:");
                matrix.printMatrix();
                System.out.println("\n--- PROSES ---");

                if (selectedMethod.startsWith("Metode Eliminasi Gauss-Jordan")) {
                    splSolver.gaussJordan(matrix);
                    splSolver.printSPL(matrix);
                } else if (selectedMethod.startsWith("Metode Kaidah Cramer")) {
                    splSolver.kaidahCramer(matrix);
                } else if (selectedMethod.startsWith("Metode Matriks Balikan")) {
                    splSolver.invers(matrix);
                } else { // Default ke Gauss
                    splSolver.gauss(matrix);
                    splSolver.printSPL(matrix);
                }
            });
            resultArea.setText(output);
        });

        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        return new Scene(layout, 600, 500);
    }

    // --- Scene untuk Determinan & Invers (logika serupa) ---
    private Scene createDeterminanScene() {
        GridPane grid = createInputGridLayout("Determinan Matriks");
        InputController inputController = (InputController) grid.getUserData();

        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Metode Ekspansi Kofaktor", "Metode Reduksi Baris (OBE)");
        methodComboBox.setValue("Metode Ekspansi Kofaktor");

        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung");
        calculateButton.setOnAction(e -> {
            Matrix matrix = inputController.getMatrix();
            if (matrix == null || !matrix.isMatrixValid()) {
                resultArea.setText("Error: Input matriks tidak valid atau kosong.");
                return;
            }

            String selectedMethod = methodComboBox.getValue();
            String output = captureOutput(() -> {
                if(matrix.getRow() != matrix.getCol()){
                    System.out.println("Error: Matriks harus persegi!");
                    return;
                }

                Determinan detSolver = new Determinan();
                double result;

                if (selectedMethod.startsWith("Metode Ekspansi")) {
                    result = detSolver.ekspansiKofaktor(matrix);
                } else {
                    result = detSolver.reduksiBaris(matrix);
                }
                System.out.println("\n--- HASIL AKHIR ---");
                System.out.printf("Determinan = %.3f\n", result);
            });
            resultArea.setText(output);
        });

        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        return new Scene(layout, 600, 500);
    }

    private Scene createInversScene() {
        GridPane grid = createInputGridLayout("Matriks Balikan");
        InputController inputController = (InputController) grid.getUserData();

        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Metode Augmentasi (Gauss-Jordan)", "Metode Adjoin");
        methodComboBox.setValue("Metode Augmentasi (Gauss-Jordan)");

        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung");
        calculateButton.setOnAction(e -> {
            Matrix matrix = inputController.getMatrix();
            if (matrix == null || !matrix.isMatrixValid()) {
                resultArea.setText("Error: Input matriks tidak valid atau kosong.");
                return;
            }

            String selectedMethod = methodComboBox.getValue();
            String output = captureOutput(() -> {
                if(matrix.getRow() != matrix.getCol()){
                    System.out.println("Error: Matriks harus persegi!");
                    return;
                }

                InversSolver invSolver = new InversSolver();
                Matrix result;

                if (selectedMethod.startsWith("Metode Augmentasi")) {
                    result = invSolver.findInverseByAugment(matrix);
                } else {
                    result = invSolver.findInverseByAdjoin(matrix);
                }

                System.out.println("\n--- HASIL AKHIR MATRIKS BALIKAN ---");
                if (result != null) {
                    result.printMatrix();
                } else {
                    System.out.println("Matriks tidak memiliki balikan (singular).");
                }
            });
            resultArea.setText(output);
        });

        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        return new Scene(layout, 600, 500);
    }

    // --- Scene untuk Interpolasi ---
    private Scene createInterpolasiScene() {
        GridPane grid = createInputGridLayout("Interpolasi");
        InputController inputController = (InputController) grid.getUserData();

        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Interpolasi Polinomial", "Interpolasi Spline Bezier Kubik");
        methodComboBox.setValue("Interpolasi Polinomial");

        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung");
        calculateButton.setOnAction(e -> {
            Matrix pointsMatrix = inputController.getMatrix();
            if (pointsMatrix == null || !pointsMatrix.isMatrixValid()) {
                resultArea.setText("Error: Input data titik tidak valid atau kosong.");
                return;
            }

            String selectedMethod = methodComboBox.getValue();
            String output = captureOutput(() -> {
                Interpolasi interpolator = new Interpolasi();
                boolean dataValid = interpolator.setDataFromMatrix(pointsMatrix);

                if(dataValid) {
                    if (selectedMethod.startsWith("Interpolasi Polinomial")) {
                        // Di GUI, kita tidak menjalankan loop estimasi interaktif
                        // Jadi kita berikan scanner palsu yang langsung berhenti
                        interpolator.hitungPolinomial(new Scanner("q"));
                    } else {
                        interpolator.hitungSplineBezier();
                    }
                }
            });
            resultArea.setText(output);
        });

        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        return new Scene(layout, 600, 500);
    }

    // --- Scene untuk Regresi ---
    private Scene createRegresiScene() {
        GridPane grid = createInputGridLayout("Regresi Polinomial Berganda");
        InputController inputController = (InputController) grid.getUserData();


        TextField dField = new TextField();
        dField.setPromptText("Derajat polinomial (misal: 2)");

        // Hapus input untuk 'k' karena bisa dideteksi otomatis dari data
        grid.add(new Label("Derajat Polinomial (d):"), 0, 0);
        grid.add(dField, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung");
        calculateButton.setOnAction(e -> {
            Matrix dataMatrix = inputController.getMatrix();
            if (dataMatrix == null || !dataMatrix.isMatrixValid()) {
                resultArea.setText("Error: Input data tidak valid atau kosong.");
                return;
            }

            try {
                int d = Integer.parseInt(dField.getText());

                String output = captureOutput(() -> {
                    System.out.println("Memulai perhitungan regresi...");
                    System.out.println("CATATAN: Sesi prediksi interaktif akan berjalan di terminal/konsol, bukan di jendela ini.");

                    Regresi regressor = new Regresi();
                    // Panggil metode 'solve' yang ada di file Regresi.java Anda
                    regressor.solve(dataMatrix, d);
                });
                resultArea.setText(output);
            } catch (NumberFormatException nfe) {
                resultArea.setText("Error: Derajat (d) harus berupa angka integer.");
            }
        });

        VBox layout = new VBox(10, grid, calculateButton, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);

        return new Scene(layout, 600, 500);
    }


    // --- Helper Methods ---

    // Kelas internal untuk mengelola state input
    private static class InputController {
        private final ToggleGroup inputMethodGroup;
        private final RadioButton manualRadio;
        private final RadioButton fileRadio;
        private final TextArea matrixInput;
        private File selectedFile;

        InputController(ToggleGroup group, RadioButton manual, RadioButton file, TextArea input) {
            this.inputMethodGroup = group;
            this.manualRadio = manual;
            this.fileRadio = file;
            this.matrixInput = input;
        }

        public void setSelectedFile(File file) {
            this.selectedFile = file;
        }

        public Matrix getMatrix() {
            if (inputMethodGroup.getSelectedToggle() == manualRadio) {
                return readMatrixFromTextArea(matrixInput);
            } else if (inputMethodGroup.getSelectedToggle() == fileRadio) {
                if (selectedFile != null) {
                    return new Matrix(selectedFile.getAbsolutePath());
                } else {
                    return null; // Tidak ada file yang dipilih
                }
            }
            return null; // Seharusnya tidak terjadi
        }

        private Matrix readMatrixFromTextArea(TextArea textArea) {
            String text = textArea.getText().trim();
            if (text.isEmpty()) {
                return new Matrix(0, 0); // Matriks tidak valid
            }
            try {
                String[] lines = text.split("\n");
                int rows = lines.length;
                // Handle potential empty lines at the end
                if (lines[rows - 1].trim().isEmpty()) {
                    rows--;
                }
                if (rows == 0) return new Matrix(0, 0);

                int cols = lines[0].trim().split("\\s+").length;
                Matrix matrix = new Matrix(rows, cols);
                matrix.readMatrix(new Scanner(text));
                return matrix;
            } catch (Exception e) {
                return new Matrix(0, 0); // Matriks tidak valid
            }
        }
    }

    private GridPane createInputGridLayout(String title) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(8);
        grid.setHgap(10);

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button backButton = new Button("Kembali ke Menu Utama");
        backButton.setOnAction(e -> primaryStage.setScene(mainMenuScene));

        HBox titleBar = new HBox(10, titleLabel, new Region(), backButton);
        HBox.setHgrow(titleBar.getChildren().get(1), Priority.ALWAYS);
        titleBar.setAlignment(Pos.CENTER_LEFT);

        // --- Pilihan Metode Input ---
        ToggleGroup inputMethodGroup = new ToggleGroup();
        RadioButton manualRadio = new RadioButton("Input Manual");
        manualRadio.setToggleGroup(inputMethodGroup);
        manualRadio.setSelected(true);

        RadioButton fileRadio = new RadioButton("Input dari File");
        fileRadio.setToggleGroup(inputMethodGroup);

        HBox radioBox = new HBox(15, manualRadio, fileRadio);

        // --- Area Input ---
        TextArea matrixInput = new TextArea();
        matrixInput.setPromptText("Masukkan matriks atau data di sini...\nSetiap elemen dipisah spasi, setiap baris dipisah Enter.\nContoh:\n1 2 3\n4 5 6");
        matrixInput.setPrefRowCount(8);

        Button fileButton = new Button("Pilih File...");
        Label selectedFileLabel = new Label("Belum ada file dipilih.");
        HBox fileInputBox = new HBox(10, fileButton, selectedFileLabel);
        fileInputBox.setAlignment(Pos.CENTER_LEFT);

        // Simpan referensi file
        final AtomicReference<File> fileReference = new AtomicReference<>();

        // Kontrol visibilitas berdasarkan pilihan radio button
        matrixInput.visibleProperty().bind(manualRadio.selectedProperty());
        fileInputBox.visibleProperty().bind(fileRadio.selectedProperty());

        // Setup FileChooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        // Buat instance InputController dan simpan di grid
        InputController controller = new InputController(inputMethodGroup, manualRadio, fileRadio, matrixInput);
        grid.setUserData(controller);

        fileButton.setOnAction(e -> {
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile != null) {
                selectedFileLabel.setText(selectedFile.getName());
                controller.setSelectedFile(selectedFile); // Set file di controller
            }
        });

        grid.add(titleBar, 0, 2, 2, 1);
        grid.add(new Label("Sumber Input:"), 0, 3);
        grid.add(radioBox, 1, 3);
        grid.add(matrixInput, 0, 4, 2, 1);
        grid.add(fileInputBox, 0, 4, 2, 1);


        return grid;
    }

    private TextArea createResultArea() {
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setStyle("-fx-font-family: 'monospaced';");
        return resultArea;
    }

    public static void main(String[] args) {
        launch(args);
    }
}