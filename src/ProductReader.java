import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Product Data File");

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        Path filePath = chooser.getSelectedFile().toPath();

        System.out.printf("%-8s %-12s %-30s %-10s%n", "ID#", "Name", "Description", "Cost");
        System.out.println("==========================================================================");

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",\\s*");
                if (parts.length == 4) {
                    System.out.printf("%-8s %-12s %-30s $%-9.2f%n",
                            parts[0], parts[1], parts[2], Double.parseDouble(parts[3]));
                } else {
                    System.out.println("Invalid record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}