import java.util.Scanner;

public class TemperatureClassification {

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static String classifyTemperature(double tempCelsius) {
        if (tempCelsius < 20.0 || tempCelsius > 45.0) {
            return "Invalid reading (value out of realistic human physiological range)";
        } else if (tempCelsius < 35.0) {
            return "Hypothermia (Seek immediate medical attention)";
        } else if (tempCelsius < 36.1) {
            return "Low / Subnormal Temperature";
        } else if (tempCelsius <= 37.2) {
            return "Normal";
        } else if (tempCelsius < 38.0) {
            return "Low-Grade Fever";
        } else if (tempCelsius < 40.0) {
            return "Fever (Pyrexia)";
        } else if (tempCelsius <= 41.0) {
            return "High Fever";
        } else {
            return "Hyperpyrexia (Medical emergency)";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter body temperature (e.g., 37.0 C or 98.6 F) or press Enter to exit: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            try {
                double tempCelsius;

                // Supports inputs like "98.6 F", "98.6F", "37.0 C", or just "37.0"
                if (input.endsWith("F")) {
                    double fahrenheit = Double.parseDouble(input.substring(0, input.length() - 1).trim());
                    tempCelsius = fahrenheitToCelsius(fahrenheit);
                } else if (input.endsWith("C")) {
                    tempCelsius = Double.parseDouble(input.substring(0, input.length() - 1).trim());
                } else {
                    tempCelsius = Double.parseDouble(input);
                }

                String category = classifyTemperature(tempCelsius);
                System.out.printf("Normalized Temp : %.2f °C (%.2f °F)%n", tempCelsius, (tempCelsius * 9.0 / 5.0) + 32.0);
                System.out.println("Classification  : " + category);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number followed by C or F (e.g., 98.6 F).");
            }
        }

        scanner.close();
    }
}
