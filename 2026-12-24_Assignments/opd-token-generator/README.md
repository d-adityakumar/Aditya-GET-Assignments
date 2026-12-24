# OPD Token Generator

## Problem statement
Assign a sequential token to each patient.

## Problem understanding
Tokens start at 1 and increase by 1. "Each of the problems" in the request was read as each patient.

## Analysis
A counter is enough. It lasts only while the program runs.

## Designing the solution
`TokenSequence` (counter), `OpdDesk` (registration), `OpdToken` (result).

**OOP principles:** The counter is private and can only move forward.

## Optimization techniques
`AtomicInteger` is O(1) and safe across threads.

## Project structure
One class, record or enum per file. `model` holds data types, `service` or `util` holds logic.
```
OpdTokenGenerator.java
Tests.java
model/OpdToken.java
service/OpdDesk.java
service/TokenSequence.java
```

## How to run
Run these from this folder.

JDK 22 or later:
```bash
java OpdTokenGenerator.java
```
JDK 17 to 21:
```bash
javac -d out OpdTokenGenerator.java Tests.java
java -cp out OpdTokenGenerator
```

## Testing
Manual check: enter `Asha`, `Ravi`, blank line. Expected: Tokens 1 and 2.

Automated checks: add `--test` to the run command.

Covers: First and second token, blank name rejected, no token wasted.
