# Follow-Up Reminder Calculator

## Problem statement
Find the reminder time 5 minutes before an appointment.

## Problem understanding
Input is a date and time; output is that moment minus 5 minutes.

## Analysis
The result can fall on the previous day or year, which `LocalDateTime` handles.

## Designing the solution
`Appointment` (data), `ReminderCalculator` (logic).

**OOP principles:** The lead time is passed to the constructor, so it can change without editing the logic.

## Optimization techniques
O(1) time and space.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
FollowUpReminderCalculator.java
Tests.java
model/Appointment.java
service/ReminderCalculator.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java FollowUpReminderCalculator.java
```
JDK 17 to 21:
```bash
javac -d out FollowUpReminderCalculator.java Tests.java
java -cp out FollowUpReminderCalculator
```

## Testing
Manual check: enter `2026-12-26 10:30`. Expected: `Reminder at: 2026-12-26 10:25`.

Automated checks: add `--test` to the run command.

Covers: 5 minutes before, midnight and year boundary.
