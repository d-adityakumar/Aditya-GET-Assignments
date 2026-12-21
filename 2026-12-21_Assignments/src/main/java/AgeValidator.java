import java.util.Scanner;

public class AgeValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter your age (or press Enter to exit): ");
            String input = scanner.nextLine().trim();

            // Exit the loop if the user presses Enter with no input
            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            try {
                int age = Integer.parseInt(input);

                if (age < 0 || age > 120) {
                    System.out.println("Invalid age. Please enter a realistic age (0–120).");
                } else if (age < 18) {
                    System.out.println("Access denied. You must be at least 18 years old.");
                } else {
                    System.out.println("Valid Age");
                    break; // Exit the loop once a valid age is entered
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        scanner.close();
    }
}
