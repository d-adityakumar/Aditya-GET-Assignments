# Healthcare Utility Methods

## Problem statement
Reusable helpers for patient registration: BMI and mobile masking.

## Problem understanding
Show BMI with its adult category, and hide all but the last 4 digits of a mobile number.

## Analysis
The helpers are independent and stateless. Height must be in metres.

## Designing the solution
`BmiUtils`, `PrivacyUtils`, and the entry class for input and output.

**OOP principles:** Utility classes are `final` with private constructors and grouped by responsibility.

## Optimization techniques
O(1) for fixed-length input.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
HealthcareUtilityDemo.java
Tests.java
util/BmiUtils.java
util/PrivacyUtils.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java HealthcareUtilityDemo.java
```
JDK 17 to 21:
```bash
javac -d out HealthcareUtilityDemo.java Tests.java
java -cp out HealthcareUtilityDemo
```

## Testing
Manual check: enter `70`, `1.75`, `9876543210`. Expected: `BMI: 22.9 (Normal)` and `******3210`.

Automated checks: add `--test` to the run command.

Covers: BMI value, category boundaries, masking, short number rejected.
