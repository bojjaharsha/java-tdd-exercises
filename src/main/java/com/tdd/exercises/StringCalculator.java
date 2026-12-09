package com.tdd.exercises;

import java.util.ArrayList;
import java.util.List;

public class StringCalculator {

  private static final String DELIMITER_REGEX = "[,\n]";

  public int add(String numbers) {
    if (numbers == null || numbers.isBlank()) {
      return 0;
    }

    String[] tokens = numbers.split(DELIMITER_REGEX, -1);
    List<Integer> parsedNumbers = parseNumbers(tokens);
    validateNoNegatives(parsedNumbers);

    int sum = 0;
    for (int value : parsedNumbers) {
      sum += value;
    }
    return sum;
  }

  private List<Integer> parseNumbers(String[] tokens) {
    List<Integer> values = new ArrayList<>();
    for (String token : tokens) {
      String trimmed = token.trim();
      if (trimmed.isEmpty()) {
        throw new IllegalArgumentException(
            "Invalid input format: empty number between delimiters");
      }
      values.add(Integer.parseInt(trimmed));
    }
    return values;
  }

  private void validateNoNegatives(List<Integer> values) {
    List<Integer> negatives = new ArrayList<>();
    for (int value : values) {
      if (value < 0) {
        negatives.add(value);
      }
    }
    if (!negatives.isEmpty()) {
      throw new IllegalArgumentException("Negatives not allowed: " + negatives);
    }
  }
}