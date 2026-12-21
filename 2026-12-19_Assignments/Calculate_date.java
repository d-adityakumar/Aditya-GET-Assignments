import java.util.Scanner;

public class Calculate_date {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Number of days from today : ");
        int daysToAdd = scanner.nextInt();
        int year = 2026;
        int month = 12;
        int day = 19;

        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        day += daysToAdd;
        while (true) {
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            daysInMonth[2] = isLeap ? 29 : 28;
            if (day <= daysInMonth[month]) {
                break;
            }
            day -= daysInMonth[month];
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("Future Date: %04d-%02d-%02d%n", year, month, day);
    }
}
