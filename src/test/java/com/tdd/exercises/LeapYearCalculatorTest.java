package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Exercise 2: Leap Year Calculator")
class LeapYearCalculatorTest {

  private LeapYearCalculator calculator;

  @BeforeEach
  void setUp() {
    calculator = new LeapYearCalculator();
  }

  @ParameterizedTest
  @ValueSource(ints = {2019, 2021, 2023})
  @DisplayName("returns false for years not divisible by 4")
  void nonDivisibleByFourIsNotLeapYear(int year) {
    assertFalse(calculator.isLeapYear(year));
  }

  @ParameterizedTest
  @ValueSource(ints = {1996, 2020, 2024})
  @DisplayName("returns true for years divisible by 4 and not 100")
  void divisibleByFourIsLeapYear(int year) {
    assertTrue(calculator.isLeapYear(year));
  }

  @ParameterizedTest
  @ValueSource(ints = {1700, 1800, 1900, 2100})
  @DisplayName("returns false for century years not divisible by 400")
  void divisibleByHundredButNotFourHundredIsNotLeapYear(int year) {
    assertFalse(calculator.isLeapYear(year));
  }

  @ParameterizedTest
  @ValueSource(ints = {1600, 2000, 2400})
  @DisplayName("returns true for century years divisible by 400")
  void divisibleByFourHundredIsLeapYear(int year) {
    assertTrue(calculator.isLeapYear(year));
  }
}