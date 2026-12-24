# Appointment Eligibility Checker

## Problem statement
A patient is eligible if registered and the time slot is available.

## Problem understanding
Both conditions must hold, and the reason is shown when one fails. Sample data: patients P001 and P002, slots 10:00 and 10:30.

## Analysis
Check registration first, then the slot. This version only checks; it does not book.

## Designing the solution
`PatientRegistry`, `SlotSchedule`, `EligibilityService`, `Eligibility` (result).

**OOP principles:** Each data owner hides its set; the service receives both through its constructor.

## Optimization techniques
Hash sets give O(1) average lookups.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
AppointmentEligibilityChecker.java
Tests.java
model/Eligibility.java
service/EligibilityService.java
service/PatientRegistry.java
service/SlotSchedule.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java AppointmentEligibilityChecker.java
```
JDK 17 to 21:
```bash
javac -d out AppointmentEligibilityChecker.java Tests.java
java -cp out AppointmentEligibilityChecker
```

## Testing
Manual check: enter `P001`, `10:00`. Expected: `Eligible`.

Automated checks: add `--test` to the run command.

Covers: Eligible, not registered, slot unavailable.
