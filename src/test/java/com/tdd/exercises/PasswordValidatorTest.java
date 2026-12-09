package com.tdd.exercises;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Exercise 5: Password Validator")
class PasswordValidatorTest {

  private PasswordValidator validator;

  @BeforeEach
  void setUp() {
    validator = new PasswordValidator();
  }

  @Test
  @DisplayName("rejects null password")
  void rejectsNullPassword() {
    assertFalse(validator.isValid(null));
  }

  @ParameterizedTest
  @ValueSource(strings = {"", "Ab1", "Abcdef1"})
  @DisplayName("rejects passwords shorter than 8 characters")
  void rejectsShortPasswords(String password) {
    assertFalse(validator.isValid(password));
  }

  @Test
  @DisplayName("rejects passwords without an uppercase letter")
  void rejectsPasswordWithoutUppercase() {
    assertFalse(validator.isValid("abcdefg1"));
  }

  @Test
  @DisplayName("rejects passwords without a lowercase letter")
  void rejectsPasswordWithoutLowercase() {
    assertFalse(validator.isValid("ABCDEFG1"));
  }

  @Test
  @DisplayName("rejects passwords without a digit")
  void rejectsPasswordWithoutDigit() {
    assertFalse(validator.isValid("Abcdefgh"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"Abcdefg1", "SecurePass2026", "P@ssw0rd"})
  @DisplayName("accepts passwords meeting all criteria")
  void acceptsValidPasswords(String password) {
    assertTrue(validator.isValid(password));
  }
}