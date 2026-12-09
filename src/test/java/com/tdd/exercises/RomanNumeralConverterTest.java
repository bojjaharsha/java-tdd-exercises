package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Exercise 6: Roman Numeral Converter")
class RomanNumeralConverterTest {

  private RomanNumeralConverter converter;

  @BeforeEach
  void setUp() {
    converter = new RomanNumeralConverter();
  }

  @ParameterizedTest
  @CsvSource({
    "1, I",
    "2, II",
    "3, III",
    "4, IV",
    "5, V",
    "9, IX",
    "10, X",
    "40, XL",
    "58, LVIII",
    "90, XC",
    "400, CD",
    "900, CM",
    "1994, MCMXCIV",
    "3999, MMMCMXCIX"
  })
  @DisplayName("converts integers in range 1..3999 to Roman numerals")
  void convertsValidIntegersToRomanNumerals(int input, String expected) {
    assertEquals(expected, converter.convert(input));
  }

  @ParameterizedTest
  @ValueSource(ints = {-5, 0, 4000})
  @DisplayName("throws exception for numbers outside 1..3999")
  void rejectsOutOfRangeNumbers(int invalidInput) {
    assertThrows(IllegalArgumentException.class, () -> converter.convert(invalidInput));
  }
}