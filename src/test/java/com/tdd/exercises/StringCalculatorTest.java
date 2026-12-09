package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exercise 3: String Calculator")
class StringCalculatorTest {

  private StringCalculator calculator;

  @BeforeEach
  void setUp() {
    calculator = new StringCalculator();
  }

  @Test
  @DisplayName("returns 0 for empty, blank, or null string")
  void returnsZeroForEmptyOrBlankString() {
    assertEquals(0, calculator.add(""));
    assertEquals(0, calculator.add("   "));
    assertEquals(0, calculator.add(null));
  }

  @Test
  @DisplayName("returns the number itself for a single number")
  void returnsSingleNumber() {
    assertEquals(1, calculator.add("1"));
    assertEquals(42, calculator.add("42"));
  }

  @Test
  @DisplayName("returns sum of two comma-separated numbers")
  void sumsTwoCommaSeparatedNumbers() {
    assertEquals(3, calculator.add("1,2"));
  }

  @Test
  @DisplayName("returns sum of multiple comma-separated numbers")
  void sumsMultipleNumbers() {
    assertEquals(15, calculator.add("1,2,3,4,5"));
  }

  @Test
  @DisplayName("supports newline characters as delimiters alongside commas")
  void supportsNewlinesAndCommas() {
    assertEquals(6, calculator.add("1\n2,3"));
    assertEquals(60, calculator.add("10\n20\n30"));
  }

  @Test
  @DisplayName("trims extra spaces around numbers")
  void trimsWhitespaceAroundNumbers() {
    assertEquals(6, calculator.add(" 1 , 2 \n 3 "));
  }

  @Test
  @DisplayName("throws exception on consecutive or trailing delimiters")
  void rejectsEmptyTokensBetweenDelimiters() {
    assertThrows(IllegalArgumentException.class, () -> calculator.add("1,\n"));
    assertThrows(IllegalArgumentException.class, () -> calculator.add("1,2,"));
  }

  @Test
  @DisplayName("throws exception listing all negative numbers")
  void rejectsNegativeNumbers() {
    IllegalArgumentException ex =
        assertThrows(IllegalArgumentException.class, () -> calculator.add("-1,2,-3"));
    assertTrue(ex.getMessage().contains("-1"));
    assertTrue(ex.getMessage().contains("-3"));
  }
}