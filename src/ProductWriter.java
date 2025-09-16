import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductWriter {
    public static void main(String[] args) {
        ArrayList<String> productRecords = new ArrayList<>();
        boolean more = true;

        while (more) {
            String id = SafeInput.getNonZeroLenString("Enter Product ID:");
            String name = SafeInput.getNonZeroLenString("Enter Product Name:");
            String description = SafeInput.getNonZeroLenString("Enter Description:");
            double cost = SafeInput.getRangedDouble("Enter Cost:", 0.01, 10000.0);

            String record = String.format("%s, %s, %s, %.2f", id, name, description, cost);
            productRecords.add(record);

            more = SafeInput.getYNConfirm("Do you want to enter another product?");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter filename to save (e.g., ProductTestData.txt):");
        Path filePath = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (String record : productRecords) {
                writer.write(record);
                writer.newLine();
            }
            System.out.println("Product data saved to " + filePath.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}