package com.tdd.exercises;

public class PasswordValidator {

  private static final int MIN_LENGTH = 8;

  public boolean isValid(String password) {
    if (password == null) {
      return false;
    }
    return hasMinimumLength(password)
        && hasUppercase(password)
        && hasLowercase(password)
        && hasDigit(password);
  }

  private boolean hasMinimumLength(String password) {
    return password.length() >= MIN_LENGTH;
  }

  private boolean hasUppercase(String password) {
    return password.chars().anyMatch(Character::isUpperCase);
  }

  private boolean hasLowercase(String password) {
    return password.chars().anyMatch(Character::isLowerCase);
  }

  private boolean hasDigit(String password) {
    return password.chars().anyMatch(Character::isDigit);
  }
}