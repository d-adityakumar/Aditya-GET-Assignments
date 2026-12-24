package service;

import model.Week;

public class WorkingDayCalculator {
    public int workingDays(Week week) {
        return Week.DAYS - week.holidays();
    }
}
