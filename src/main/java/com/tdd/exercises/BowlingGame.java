package com.tdd.exercises;

public class BowlingGame {

  private static final int MAX_ROLLS = 21;
  private static final int TOTAL_FRAMES = 10;
  private static final int ALL_PINS = 10;

  private final int[] rolls = new int[MAX_ROLLS];
  private int currentRoll = 0;

  public void roll(int pins) {
    if (pins < 0 || pins > ALL_PINS) {
      throw new IllegalArgumentException("Pins must be between 0 and 10, got: " + pins);
    }
    if (currentRoll >= MAX_ROLLS) {
      throw new IllegalStateException(
          "Cannot roll more than " + MAX_ROLLS + " times in a game");
    }
    rolls[currentRoll++] = pins;
  }

  public int score() {
    int totalScore = 0;
    int rollIndex = 0;

    for (int frame = 0; frame < TOTAL_FRAMES; frame++) {
      if (isStrike(rollIndex)) {
        totalScore += ALL_PINS + strikeBonus(rollIndex);
        rollIndex += 1;
      } else if (isSpare(rollIndex)) {
        totalScore += ALL_PINS + spareBonus(rollIndex);
        rollIndex += 2;
      } else {
        totalScore += sumOfBallsInFrame(rollIndex);
        rollIndex += 2;
      }
    }

    return totalScore;
  }

  private boolean isStrike(int rollIndex) {
    return rolls[rollIndex] == ALL_PINS;
  }

  private boolean isSpare(int rollIndex) {
    return rolls[rollIndex] + rolls[rollIndex + 1] == ALL_PINS;
  }

  private int strikeBonus(int rollIndex) {
    return rolls[rollIndex + 1] + rolls[rollIndex + 2];
  }

  private int spareBonus(int rollIndex) {
    return rolls[rollIndex + 2];
  }

  private int sumOfBallsInFrame(int rollIndex) {
    return rolls[rollIndex] + rolls[rollIndex + 1];
  }
}