package com.tdd.exercises;

import java.util.List;

public class RomanNumeralConverter {

  private static final int MIN_VALUE = 1;
  private static final int MAX_VALUE = 3999;

  private record Numeral(int value, String symbol) {}

  private static final List<Numeral> NUMERALS = List.of(
      new Numeral(1000, "M"),
      new Numeral(900, "CM"),
      new Numeral(500, "D"),
      new Numeral(400, "CD"),
      new Numeral(100, "C"),
      new Numeral(90, "XC"),
      new Numeral(50, "L"),
      new Numeral(40, "XL"),
      new Numeral(10, "X"),
      new Numeral(9, "IX"),
      new Numeral(5, "V"),
      new Numeral(4, "IV"),
      new Numeral(1, "I")
  );

  public String convert(int number) {
    if (number < MIN_VALUE || number > MAX_VALUE) {
      throw new IllegalArgumentException(
          "Number must be between " + MIN_VALUE + " and " + MAX_VALUE + ", got: " + number);
    }

    StringBuilder result = new StringBuilder();
    int remaining = number;

    for (Numeral numeral : NUMERALS) {
      while (remaining >= numeral.value()) {
        result.append(numeral.symbol());
        remaining -= numeral.value();
      }
    }

    return result.toString();
  }
}