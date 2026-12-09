package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exercise 7: Bowling Game Scorer")
class BowlingGameTest {

  private BowlingGame game;

  @BeforeEach
  void setUp() {
    game = new BowlingGame();
  }

  private void rollMany(int rolls, int pins) {
    for (int i = 0; i < rolls; i++) {
      game.roll(pins);
    }
  }

  private void rollSpare() {
    game.roll(5);
    game.roll(5);
  }

  private void rollStrike() {
    game.roll(10);
  }

  @Test
  @DisplayName("gutter game scores 0")
  void gutterGameScoresZero() {
    rollMany(20, 0);
    assertEquals(0, game.score());
  }

  @Test
  @DisplayName("all ones scores 20")
  void allOnesScoresTwenty() {
    rollMany(20, 1);
    assertEquals(20, game.score());
  }

  @Test
  @DisplayName("single spare adds next roll as bonus")
  void singleSpareAddsNextRollBonus() {
    rollSpare();
    game.roll(3);
    rollMany(17, 0);
    assertEquals(16, game.score());
  }

  @Test
  @DisplayName("single strike adds next two rolls as bonus")
  void singleStrikeAddsNextTwoRollsBonus() {
    rollStrike();
    game.roll(3);
    game.roll(4);
    rollMany(16, 0);
    assertEquals(24, game.score());
  }

  @Test
  @DisplayName("perfect game (12 strikes) scores 300")
  void perfectGameScoresThreeHundred() {
    rollMany(12, 10);
    assertEquals(300, game.score());
  }

  @Test
  @DisplayName("all spares (21 rolls of 5) scores 150")
  void allSparesScoresOneHundredFifty() {
    rollMany(21, 5);
    assertEquals(150, game.score());
  }

  @Test
  @DisplayName("scores a full realistic game with mixed frames and 10th-frame bonus")
  void scoresMixedRealisticGame() {
    int[] rolls = {1, 4, 4, 5, 6, 4, 5, 5, 10, 0, 1, 7, 3, 6, 4, 10, 2, 8, 6};
    for (int pins : rolls) {
      game.roll(pins);
    }
    assertEquals(133, game.score());
  }

  @Test
  @DisplayName("rejects invalid pin counts below 0 or above 10")
  void rejectsInvalidPinCounts() {
    assertThrows(IllegalArgumentException.class, () -> game.roll(-1));
    assertThrows(IllegalArgumentException.class, () -> game.roll(11));
  }
}