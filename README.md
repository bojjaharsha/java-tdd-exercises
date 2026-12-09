# Java TDD Exercises

A collection of 7 Test-Driven Development (TDD) exercises implemented in Java using Maven and JUnit 5, developed incrementally with the **Red → Green → Refactor** workflow.

## Exercises Included

1. **FizzBuzz** — `FizzBuzz` / `FizzBuzzTest`
2. **Leap Year Calculator** — `LeapYearCalculator` / `LeapYearCalculatorTest`
3. **String Calculator** — `StringCalculator` / `StringCalculatorTest`
4. **Prime Number Checker** — `PrimeNumberChecker` / `PrimeNumberCheckerTest`
5. **Password Validator** — `PasswordValidator` / `PasswordValidatorTest`
6. **Roman Numeral Converter** — `RomanNumeralConverter` / `RomanNumeralConverterTest`
7. **Bowling Game Scorer** — `BowlingGame` / `BowlingGameTest`

## How to Run Tests

Run all tests:
```bash
mvn clean test
```

Run a single exercise's tests:
```bash
mvn test -Dtest=BowlingGameTest
```