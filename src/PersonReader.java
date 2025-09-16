import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Person Data File");

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        Path filePath = chooser.getSelectedFile().toPath();

        System.out.printf("%-8s %-12s %-12s %-8s %-6s%n", "ID#", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("==============================================================");

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",\\s*");
                if (parts.length == 5) {
                    System.out.printf("%-8s %-12s %-12s %-8s %-6s%n",
                            parts[0], parts[1], parts[2], parts[3], parts[4]);
                } else {
                    System.out.println("Invalid record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}