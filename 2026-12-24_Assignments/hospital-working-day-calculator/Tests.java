import model.Week;
import service.WorkingDayCalculator;

class Tests {
    static void run() {
        WorkingDayCalculator c = new WorkingDayCalculator();
        check("no holidays", c.workingDays(new Week(0)) == 7);
        check("two holidays", c.workingDays(new Week(2)) == 5);
        check("all holidays", c.workingDays(new Week(7)) == 0);
        boolean rejected = false;
        try { new Week(8); } catch (IllegalArgumentException e) { rejected = true; }
        check("8 holidays rejected", rejected);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
