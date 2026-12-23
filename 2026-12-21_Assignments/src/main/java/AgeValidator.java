
import java.util.Scanner;

public class AgeValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter your age (or press Enter to exit): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            try {
                int age = Integer.parseInt(input);

                if (age < 0 || age > 120) {
                    System.out.println("Invalid Age. Enter an age between 0 and 120.");
                } else {
                    System.out.println("Valid Age");
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        scanner.close();
    }
}
