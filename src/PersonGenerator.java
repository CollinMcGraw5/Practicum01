//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public
class PersonGenerator {
    public static void main(String[] args) {
        ArrayList<String> personRecords = new ArrayList<>();
        boolean more = true;

        while (more) {
            String id = SafeInput.getNonZeroLenString("Enter ID:");
            String firstName = SafeInput.getNonZeroLenString("Enter First Name:");
            String lastName = SafeInput.getNonZeroLenString("Enter Last Name:");
            String title = SafeInput.getNonZeroLenString("Enter Title (Mr., Ms., Dr., etc.):");
            int yearOfBirth = SafeInput.getRangedInt("Enter Year of Birth:", 1000, 3000);

            String record = String.format("%s, %s, %s, %s, %d", id, firstName, lastName, title, yearOfBirth);
            personRecords.add(record);

            more = SafeInput.getYNConfirm("Do you want to enter another record?");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter filename to save (e.g., PersonTestData.txt):");
        Path filePath = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (String record : personRecords) {
                writer.write(record);
                writer.newLine();
            }
            System.out.println("Data saved successfully to " + filePath.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}