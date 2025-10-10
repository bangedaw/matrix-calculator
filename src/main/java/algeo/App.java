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

    // (Method captureOutput dan copyMatrix tetap sama)
    private String captureOutput(Runnable task) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out;
        System.setOut(ps);

        try {
            task.run();
        } finally {
            System.out.flush();
            System.setOut(oldOut);
        }
        return baos.toString();
    }

    private Matrix copyMatrix(Matrix original) {
        if (original == null) return null;
        Matrix copy = new Matrix(original.getRow(), original.getCol());
        for (int i = 0; i < original.getRow(); i++) {
            for (int j = 0; j < original.getCol(); j++) {
                copy.setElmt(i, j, original.getELmt(i, j));
            }
        }
        return copy;
    }

    @Override
    public void start(Stage stage) {
        // (Isi method start tetap sama)
        primaryStage = stage;
        primaryStage.setTitle("Kalkulator Matriks Algeo");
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

    private Scene createSplScene() {
        GridPane grid = createInputGridLayout("Sistem Persamaan Linier");
        InputController inputController = (InputController) grid.getUserData();
        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Metode Eliminasi Gauss", "Metode Eliminasi Gauss-Jordan", "Metode Kaidah Cramer", "Metode Matriks Balikan");
        methodComboBox.setValue("Metode Eliminasi Gauss");
        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        Button calculateButton = new Button("Hitung SPL");
        AtomicReference<String> contentToSave = new AtomicReference<>("");
        Button saveButton = createSaveButton(contentToSave);

        calculateButton.setOnAction(e -> {
            Matrix originalMatrix = inputController.getMatrix();
            if (originalMatrix == null || !originalMatrix.isMatrixValid()) {
                resultArea.setText("Error: Input matriks tidak valid.");
                return;
            }

            Matrix matrixForProcess = copyMatrix(originalMatrix);
            String selectedMethod = methodComboBox.getValue();
            Spl splSolver = new Spl();

            // 1. Tampilkan proses lengkap di GUI
            String fullOutput = captureOutput(() -> {
                if (selectedMethod.contains("Gauss-Jordan")) splSolver.gaussJordan(matrixForProcess);
                else if (selectedMethod.contains("Cramer")) splSolver.kaidahCramer(matrixForProcess);
                else if (selectedMethod.contains("Balikan")) splSolver.invers(matrixForProcess);
                else splSolver.gauss(matrixForProcess);
            });
            resultArea.setText(fullOutput);

            // 2. Dapatkan hasil akhir yang BERSIH menggunakan method "silent"
            String finalResultString;
            if (selectedMethod.contains("Cramer")) {
                finalResultString = splSolver.kaidahCramerSilent(originalMatrix);
            } else if (selectedMethod.contains("Balikan")) {
                finalResultString = splSolver.inversSilent(originalMatrix);
            } else { // Gauss dan Gauss-Jordan
                // Kita perlu jalankan prosesnya lagi secara silent untuk mendapat matriks akhir
                Matrix matrixForSilentProcess = copyMatrix(originalMatrix);
                if (selectedMethod.contains("Gauss-Jordan")) {
                    splSolver.gaussJordan(matrixForSilentProcess); // Bisa dibuat versi silent jika mau
                } else {
                    splSolver.gauss(matrixForSilentProcess);
                }
                finalResultString = splSolver.getSolutionAsString(matrixForSilentProcess);
            }

            String cleanContent = "Metode: " + selectedMethod + "\n\n" +
                    "Input:\n" + originalMatrix.toString() + "\n\n" +
                    "Hasil Akhir:\n" + finalResultString;
            contentToSave.set(cleanContent);
        });

        HBox actionBox = new HBox(10, calculateButton, saveButton);
        VBox layout = new VBox(10, grid, actionBox, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        return new Scene(layout, 650, 600);
    }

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
        AtomicReference<String> contentToSave = new AtomicReference<>("");
        Button saveButton = createSaveButton(contentToSave);

        calculateButton.setOnAction(e -> {
            Matrix originalMatrix = inputController.getMatrix();
            if (originalMatrix == null || !originalMatrix.isMatrixValid() || originalMatrix.getRow() != originalMatrix.getCol()) {
                resultArea.setText("Error: Input matriks tidak valid atau harus persegi.");
                return;
            }

            Matrix matrixForProcess = copyMatrix(originalMatrix);
            String selectedMethod = methodComboBox.getValue();
            Determinan detSolver = new Determinan();
            final AtomicReference<Double> finalResult = new AtomicReference<>();

            String fullOutput = captureOutput(() -> {
                double det = selectedMethod.contains("Ekspansi") ?
                        detSolver.ekspansiKofaktor(matrixForProcess) :
                        detSolver.reduksiBaris(matrixForProcess);
                finalResult.set(det);
            });
            resultArea.setText(fullOutput + String.format("\nDeterminan Akhir = %.3f", finalResult.get()));

            String cleanContent = "Metode: " + selectedMethod + "\n\n" +
                    "Input:\n" + originalMatrix.toString() + "\n\n" +
                    "Hasil Akhir:\n" + String.format("Determinan = %.3f", finalResult.get());
            contentToSave.set(cleanContent);
        });

        HBox actionBox = new HBox(10, calculateButton, saveButton);
        VBox layout = new VBox(10, grid, actionBox, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        return new Scene(layout, 650, 600);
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
        AtomicReference<String> contentToSave = new AtomicReference<>("");
        Button saveButton = createSaveButton(contentToSave);

        calculateButton.setOnAction(e -> {
            Matrix originalMatrix = inputController.getMatrix();
            if (originalMatrix == null || !originalMatrix.isMatrixValid() || originalMatrix.getRow() != originalMatrix.getCol()) {
                resultArea.setText("Error: Input matriks tidak valid atau harus persegi.");
                return;
            }

            Matrix matrixForProcess = copyMatrix(originalMatrix);
            String selectedMethod = methodComboBox.getValue();
            InversSolver invSolver = new InversSolver();
            final AtomicReference<Matrix> finalResult = new AtomicReference<>();

            String fullOutput = captureOutput(() -> {
                Matrix inv = selectedMethod.contains("Augmentasi") ?
                        invSolver.findInverseByAugment(matrixForProcess) :
                        invSolver.findInverseByAdjoin(matrixForProcess);
                finalResult.set(inv);
            });
            resultArea.setText(fullOutput + "\n--- HASIL AKHIR MATRIKS BALIKAN ---\n" +
                    (finalResult.get() != null ? finalResult.get().toString() : "Matriks singular (tidak punya balikan)."));

            String finalResultString = (finalResult.get() != null) ?
                    finalResult.get().toString() :
                    "Matriks singular (tidak punya balikan).";
            String cleanContent = "Metode: " + selectedMethod + "\n\n" +
                    "Input:\n" + originalMatrix.toString() + "\n\n" +
                    "Hasil Akhir:\n" + finalResultString;
            contentToSave.set(cleanContent);
        });

        HBox actionBox = new HBox(10, calculateButton, saveButton);
        VBox layout = new VBox(10, grid, actionBox, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        return new Scene(layout, 650, 600);
    }

    private Scene createInterpolasiScene() {
        GridPane grid = createInputGridLayout("Interpolasi");
        InputController inputController = (InputController) grid.getUserData();
        ComboBox<String> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll("Interpolasi Polinomial", "Interpolasi Spline Bezier Kubik");
        methodComboBox.setValue("Interpolasi Polinomial");
        grid.add(new Label("Metode:"), 0, 0);
        grid.add(methodComboBox, 1, 0);

        TextArea resultArea = createResultArea();
        AtomicReference<String> contentToSave = new AtomicReference<>("");
        Button calculateButton = new Button("Hitung");
        Button saveButton = createSaveButton(contentToSave);

        calculateButton.setOnAction(e -> {
            Matrix pointsMatrix = inputController.getMatrix();
            if (pointsMatrix == null || !pointsMatrix.isMatrixValid()) {
                resultArea.setText("Error: Input data titik tidak valid.");
                return;
            }

            String selectedMethod = methodComboBox.getValue();
            Interpolasi interpolator = new Interpolasi();

            String fullOutput = captureOutput(() -> {
                if (interpolator.setDataFromMatrix(pointsMatrix)) {
                    if (selectedMethod.contains("Polinomial")) {
                        interpolator.hitungPolinomial(new Scanner("q"));
                    } else {
                        interpolator.hitungSplineBezier();
                    }
                }
            });
            resultArea.setText(fullOutput);

            String finalResultString = captureOutput(() -> {
                if (interpolator.setDataFromMatrix(pointsMatrix)) {
                    if (selectedMethod.contains("Polinomial")) {
                        // Jalankan ulang hanya untuk mendapat hasil akhir
                        interpolator.hitungPolinomial(new Scanner("q"));
                    } else {
                        interpolator.hitungSplineBezier();
                    }
                }
            });
            // Ekstrak hanya hasil dari output yang ditangkap
            int lastIndex = finalResultString.lastIndexOf("--- HASIL");
            if (lastIndex != -1) finalResultString = finalResultString.substring(lastIndex);

            String cleanContent = "Metode: " + selectedMethod + "\n\n" +
                    "Input Titik:\n" + pointsMatrix.toString() + "\n\n" + finalResultString;
            contentToSave.set(cleanContent);
        });

        HBox actionBox = new HBox(10, calculateButton, saveButton);
        VBox layout = new VBox(10, grid, actionBox, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        return new Scene(layout, 650, 600);
    }

    private Scene createRegresiScene() {
        GridPane grid = createInputGridLayout("Regresi Polinomial Berganda");
        InputController inputController = (InputController) grid.getUserData();
        TextField dField = new TextField("1");
        grid.add(new Label("Derajat Polinomial (d):"), 0, 0);
        grid.add(dField, 1, 0);

        TextArea resultArea = createResultArea();
        AtomicReference<String> contentToSave = new AtomicReference<>("");
        Button calculateButton = new Button("Hitung");
        Button saveButton = createSaveButton(contentToSave);

        calculateButton.setOnAction(e -> {
            Matrix dataMatrix = inputController.getMatrix();
            if (dataMatrix == null || !dataMatrix.isMatrixValid()) {
                resultArea.setText("Error: Input data tidak valid.");
                return;
            }
            try {
                int d = Integer.parseInt(dField.getText());
                Regresi regressor = new Regresi();

                String fullOutput = captureOutput(() -> {
                    System.out.println("CATATAN: Sesi prediksi interaktif akan berjalan di terminal/konsol.");
                    regressor.solve(dataMatrix, d);
                });
                resultArea.setText(fullOutput);

                // Ekstrak hanya persamaan dari output
                int startIndex = fullOutput.indexOf("--- PERSAMAAN REGRESI ---");
                int endIndex = fullOutput.indexOf("--- SESI PREDIKSI ---");
                String finalResultString = (startIndex != -1 && endIndex != -1) ?
                        fullOutput.substring(startIndex, endIndex).trim() :
                        "Gagal mengekstrak persamaan.";

                String cleanContent = "Metode: Regresi Polinomial Berganda\n" +
                        "Derajat: " + d + "\n\n" +
                        "Input Data:\n" + dataMatrix.toString() + "\n\n" + finalResultString;
                contentToSave.set(cleanContent);
            } catch (NumberFormatException nfe) {
                resultArea.setText("Error: Derajat (d) harus berupa angka integer.");
            }
        });

        HBox actionBox = new HBox(10, calculateButton, saveButton);
        VBox layout = new VBox(10, grid, actionBox, new Separator(), new Label("Hasil:"), resultArea);
        layout.setPadding(new Insets(10));
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        return new Scene(layout, 650, 600);
    }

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

        public void setSelectedFile(File file) { this.selectedFile = file; }

        public Matrix getMatrix() {
            if (inputMethodGroup.getSelectedToggle() == manualRadio) {
                return readMatrixFromTextArea(matrixInput);
            } else if (inputMethodGroup.getSelectedToggle() == fileRadio) {
                return (selectedFile != null) ? new Matrix(selectedFile.getAbsolutePath()) : null;
            }
            return null;
        }

        private Matrix readMatrixFromTextArea(TextArea textArea) {
            String text = textArea.getText().trim();
            if (text.isEmpty()) return null;
            try {
                return new Matrix(new Scanner(text));
            } catch (Exception e) {
                return null;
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
        ToggleGroup inputMethodGroup = new ToggleGroup();
        RadioButton manualRadio = new RadioButton("Input Manual");
        manualRadio.setToggleGroup(inputMethodGroup);
        manualRadio.setSelected(true);
        RadioButton fileRadio = new RadioButton("Input dari File");
        fileRadio.setToggleGroup(inputMethodGroup);
        HBox radioBox = new HBox(15, manualRadio, fileRadio);
        TextArea matrixInput = new TextArea();
        matrixInput.setPromptText("Masukkan matriks atau data di sini...\nSetiap elemen dipisah spasi, setiap baris dipisah Enter.");
        matrixInput.setPrefRowCount(8);
        Button fileButton = new Button("Pilih File...");
        Label selectedFileLabel = new Label("Belum ada file dipilih.");
        HBox fileInputBox = new HBox(10, fileButton, selectedFileLabel);
        fileInputBox.setAlignment(Pos.CENTER_LEFT);
        matrixInput.visibleProperty().bind(manualRadio.selectedProperty());
        fileInputBox.visibleProperty().bind(fileRadio.selectedProperty());
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        InputController controller = new InputController(inputMethodGroup, manualRadio, fileRadio, matrixInput);
        grid.setUserData(controller);
        fileButton.setOnAction(e -> {
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile != null) {
                selectedFileLabel.setText(selectedFile.getName());
                controller.setSelectedFile(selectedFile);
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

    private Button createSaveButton(AtomicReference<String> contentToSaveRef) {
        Button saveButton = new Button("Simpan Hasil (.txt)");
        saveButton.setOnAction(e -> {
            String currentContent = contentToSaveRef.get();
            if (currentContent == null || currentContent.trim().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Tidak ada hasil untuk disimpan. Silakan hitung terlebih dahulu.", ButtonType.OK);
                alert.showAndWait();
                return;
            }
            FileSaver.saveTextToFile(primaryStage, currentContent, "Hasil_Perhitungan.txt");
        });
        return saveButton;
    }
}