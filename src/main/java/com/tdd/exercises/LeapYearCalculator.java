package com.tdd.exercises;

public class LeapYearCalculator {

  public boolean isLeapYear(int year) {
    if (isDivisibleBy(year, 400)) {
      return true;
    }
    if (isDivisibleBy(year, 100)) {
      return false;
    }
    return isDivisibleBy(year, 4);
  }

  private boolean isDivisibleBy(int year, int divisor) {
    return year % divisor == 0;
  }
}