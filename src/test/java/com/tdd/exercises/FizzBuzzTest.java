package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Exercise 1: FizzBuzz")
class FizzBuzzTest {

  private FizzBuzz fizzBuzz;

  @BeforeEach
  void setUp() {
    fizzBuzz = new FizzBuzz();
  }

  @ParameterizedTest
  @CsvSource({"1, 1", "2, 2", "4, 4", "7, 7"})
  @DisplayName("returns number as string when not divisible by 3 or 5")
  void returnsNumberAsString(int input, String expected) {
    assertEquals(expected, fizzBuzz.convert(input));
  }

  @ParameterizedTest
  @ValueSource(ints = {3, 6, 9, 12})
  @DisplayName("returns Fizz when divisible by 3")
  void returnsFizzForMultiplesOfThree(int input) {
    assertEquals("Fizz", fizzBuzz.convert(input));
  }

  @ParameterizedTest
  @ValueSource(ints = {5, 10, 20, 25})
  @DisplayName("returns Buzz when divisible by 5")
  void returnsBuzzForMultiplesOfFive(int input) {
    assertEquals("Buzz", fizzBuzz.convert(input));
  }

  @Test
  @DisplayName("returns FizzBuzz when divisible by both 3 and 5")
  void returnsFizzBuzzForMultiplesOfThreeAndFive() {
    assertEquals("FizzBuzz", fizzBuzz.convert(15));
    assertEquals("FizzBuzz", fizzBuzz.convert(30));
  }
}