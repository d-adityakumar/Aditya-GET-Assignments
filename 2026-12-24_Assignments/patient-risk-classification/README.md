# Patient Risk Classification

## Problem statement
Take age, gender and diagnosis code; output a risk level.

## Problem understanding
Output is LOW, MEDIUM or HIGH. The codes and thresholds are assumptions for practice, **not clinical guidance**.

## Analysis
Base risk by code: I21 HIGH; I10, E11, J45 MEDIUM; J00 LOW. Raise one level if age is 60 or more. Raise one level for a cardiac code (starts with I) when a male is 45 or more, or female/other is 55 or more. HIGH is the maximum.

## Designing the solution
`Patient` (validated data), `Gender`, `RiskLevel`, `DiagnosisCatalog` (code lookup), `RiskService` (rules).

**OOP principles:** Encapsulation in the catalog, single responsibility per class, catalog injected into the service.

## Optimization techniques
Map lookup and fixed rules: O(1) time.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
PatientRiskClassifier.java
Tests.java
model/Gender.java
model/Patient.java
model/RiskLevel.java
service/DiagnosisCatalog.java
service/RiskService.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java PatientRiskClassifier.java
```
JDK 17 to 21:
```bash
javac -d out PatientRiskClassifier.java Tests.java
java -cp out PatientRiskClassifier
```

## Testing
Manual check: enter `65`, `M`, `I10`. Expected: `Risk level: HIGH`.

Automated checks: add `--test` to the run command.

Covers: Young cold, senior cold, male and female cardiac thresholds, unknown code.
