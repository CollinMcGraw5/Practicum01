import java.util.Scanner;

public class SafeInput {
    private static final Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String input;
        do {
            System.out.print(prompt + " ");
            input = in.nextLine().trim();
        } while (input.isEmpty());
        return input;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int value;
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (in.hasNextInt()) {
                value = in.nextInt();
                in.nextLine(); // clear buffer
                if (value >= low && value <= high) {
                    return value;
                }
            } else {
                in.nextLine(); // clear invalid input
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    public static boolean getYNConfirm(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            input = in.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }

    public static double getRangedDouble(String prompt, double low, double high) {
        double value;
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (in.hasNextDouble()) {
                value = in.nextDouble();
                in.nextLine(); // clear buffer
                if (value >= low && value <= high) {
                    return value;
                }
            } else {
                in.nextLine(); // clear invalid input
            }
            System.out.println("Invalid input. Try again.");
        }
    }
}