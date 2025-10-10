package algeo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FileSaver {

    public static void saveTextToFileGUI(Stage stage, String content, String defaultFileName) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Simpan Hasil Perhitungan");
        fileChooser.setInitialFileName(defaultFileName);
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt")
        );

        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try (FileWriter fileWriter = new FileWriter(file)) {
                fileWriter.write(content);
                System.out.println("\nHasil telah disimpan ke file:\n" + file.getAbsolutePath());
            } catch (IOException ex) {
                System.out.println("\nGagal menyimpan file: " + ex.getMessage());
            }
        } else {
            System.out.println("\n--- SIMPAN DIBATALKAN ---");
        }
    }

    public static void saveTextToFileCLI(String filename, String content) {
        if (filename == null || filename.trim().isEmpty()) {
            System.out.println("\nERROR: Nama file tidak boleh kosong.");
            return;
        }

        try (FileWriter fileWriter = new FileWriter(filename)) {
            fileWriter.write(content);
            File file = new File(filename);
            System.out.println("\nBERHASIL: Hasil telah disimpan ke file:\n" + file.getAbsolutePath());
        } catch (IOException ex) {
            System.out.println("\nERROR: Gagal menyimpan file: " + ex.getMessage());
        }
    }
}