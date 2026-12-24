import java.util.Scanner;
import model.Week;
import service.WorkingDayCalculator;

/** Entry point: working days = days in a week - number of holidays. */
public class HospitalWorkingDayCalculator {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        System.out.print("Number of holidays this week (0-7): ");
        try {
            Week week = new Week(Integer.parseInt(new Scanner(System.in).nextLine().trim()));
            System.out.println("Working days: " + new WorkingDayCalculator().workingDays(week));
        } catch (IllegalArgumentException e) {
            System.out.println("Enter a whole number from 0 to 7");
        }
    }
}
