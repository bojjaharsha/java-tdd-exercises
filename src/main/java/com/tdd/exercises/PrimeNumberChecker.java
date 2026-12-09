package com.tdd.exercises;

public class PrimeNumberChecker {
  public boolean isPrime(int number) {
    if (number <= 1) {
      return false;
    }
    if (number == 2) {
      return true;
    }
    if (number % 2 == 0) {
      return false;
    }
    // Use `divisor <= number / divisor` instead of `divisor * divisor <= number`
    // to prevent integer overflow near Integer.MAX_VALUE.
    for (int divisor = 3; divisor <= number / divisor; divisor += 2) {
      if (number % divisor == 0) {
        return false;
      }
    }
    return true;
  }
}