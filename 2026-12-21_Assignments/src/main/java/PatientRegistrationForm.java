import java.util.Scanner;

public class PatientRegistrationForm {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int patientCount = 1;

        while (true) {
            System.out.println("   PATIENT REGISTRATION (Patient #" + patientCount + ")");


            String name = "";
            int age = 0;
            String gender = "";
            String bloodGroup = "";
            String phone = "";
            String email = "";
            String address = "";

            while (true) {
                System.out.print("Enter Full Name: ");
                name = scanner.nextLine().trim();
                if (name.length() >= 2 && isValidName(name)) {
                    break;
                }
                System.out.println("Error: Name must be at least 2 letters and contain no numbers/symbols.");
            }

            while (true) {
                System.out.print("Enter Age: ");
                String ageInput = scanner.nextLine().trim();
                try {
                    age = Integer.parseInt(ageInput);
                    if (age > 0 && age <= 120) {
                        break;
                    } else {
                        System.out.println("Error: Age must be between 1 and 120.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number for age.");
                }
            }

            while (true) {
                System.out.print("Enter Gender (Male/Female/Other): ");
                gender = scanner.nextLine().trim();
                if (gender.equalsIgnoreCase("Male") ||
                        gender.equalsIgnoreCase("Female") ||
                        gender.equalsIgnoreCase("Other")) {
                    // Format casing (e.g., "male" -> "Male")
                    gender = gender.substring(0, 1).toUpperCase() + gender.substring(1).toLowerCase();
                    break;
                }
                System.out.println("Error: Please enter Male, Female, or Other.");
            }

            while (true) {
                System.out.print("Enter Blood Group (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
                bloodGroup = scanner.nextLine().trim().toUpperCase();
                if (isValidBloodGroup(bloodGroup)) {
                    break;
                }
                System.out.println("Error: Invalid blood group.");
            }

            // 5. Validate Phone Number (10 digits, starting with 6-9)
            while (true) {
                System.out.print("Enter 10-digit Mobile Number: ");
                phone = scanner.nextLine().trim();
                if (phone.length() == 10 && isAllDigits(phone) && phone.charAt(0) >= '6') {
                    break;
                }
                System.out.println("Error: Enter a valid 10-digit mobile number starting with 6, 7, 8, or 9.");
            }

            // Email (Optional)
            while (true) {
                System.out.print("Enter Email Address (or press Enter to skip): ");
                email = scanner.nextLine().trim();
                if (email.isEmpty()) {
                    email = "Not Provided";
                    break;
                }
                if (email.contains("@") && email.contains(".") && email.indexOf("@") < email.lastIndexOf(".")) {
                    break;
                }
                System.out.println("Error: Enter a valid email address (e.g., name@example.com).");
            }

            //Address
            while (true) {
                System.out.print("Enter Address: ");
                address = scanner.nextLine().trim();
                if (address.length() >= 5) {
                    break;
                }
                System.out.println("Error: Address must be at least 5 characters long.");
            }

            // Print Registered Patient Details Immediately
            System.out.println("\n..........................................................");
            System.out.println("   PATIENT #" + patientCount + " REGISTERED SUCCESSFULLY");
            System.out.println(".............................................................");
            System.out.println("Full Name   : " + name);
            System.out.println("Age         : " + age);
            System.out.println("Gender      : " + gender);
            System.out.println("Blood Group : " + bloodGroup);
            System.out.println("Mobile      : " + phone);
            System.out.println("Email       : " + email);
            System.out.println("Address     : " + address);
            System.out.println("------------------------------------------");

            // Ask to continue with the next patient
            System.out.print("\nDo you want to register another patient? (yes/no): ");
            String choice = scanner.nextLine().trim();
            if (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("y")) {
                System.out.println("Registration closed. Total patients registered: " + patientCount);
                break;
            }

            patientCount++;
        }

        scanner.close();
    }

    private static boolean isValidName(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }
        return true;
    }

    private static boolean isAllDigits(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isValidBloodGroup(String bg) {
        String[] validGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        for (String group : validGroups) {
            if (group.equals(bg)) {
                return true;
            }
        }
        return false;
    }
}
