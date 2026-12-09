package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Exercise 4: Prime Number Checker")
class PrimeNumberCheckerTest {

  private PrimeNumberChecker checker;

  @BeforeEach
  void setUp() {
    checker = new PrimeNumberChecker();
  }

  @ParameterizedTest
  @ValueSource(ints = {Integer.MIN_VALUE, -10, -1, 0, 1})
  @DisplayName("returns false for numbers less than or equal to 1")
  void numbersLessThanOrEqualToOneAreNotPrime(int number) {
    assertFalse(checker.isPrime(number));
  }

  @ParameterizedTest
  @ValueSource(ints = {2, 3, 5, 7, 11, 13, 29, 97})
  @DisplayName("returns true for prime numbers")
  void identifiesPrimeNumbers(int number) {
    assertTrue(checker.isPrime(number));
  }

  @ParameterizedTest
  @ValueSource(ints = {4, 6, 8, 9, 15, 25, 49, 100})
  @DisplayName("returns false for composite numbers")
  void identifiesCompositeNumbers(int number) {
    assertFalse(checker.isPrime(number));
  }

  @Test
  @DisplayName("handles Integer.MAX_VALUE without overflow")
  void handlesMaxIntPrimeWithoutOverflow() {
    assertTrue(checker.isPrime(Integer.MAX_VALUE));
  }
}