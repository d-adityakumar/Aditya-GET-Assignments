# Hospital Working Day Calculator

## Problem statement
Working days = days in a week - number of holidays.

## Problem understanding
Holidays are given as a count from 0 to 7.

## Analysis
Each holiday is assumed to be a different day. The weekly off, if any, is included in the count.

## Designing the solution
`Week` (validated data), `WorkingDayCalculator` (formula).

**OOP principles:** Validation lives inside `Week`, so an invalid week cannot exist.

## Optimization techniques
O(1) time and space.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
HospitalWorkingDayCalculator.java
Tests.java
model/Week.java
service/WorkingDayCalculator.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java HospitalWorkingDayCalculator.java
```
JDK 17 to 21:
```bash
javac -d out HospitalWorkingDayCalculator.java Tests.java
java -cp out HospitalWorkingDayCalculator
```

## Testing
Manual check: enter `2`. Expected: `Working days: 5`.

Automated checks: add `--test` to the run command.

Covers: 0, 2 and 7 holidays; 8 rejected.
