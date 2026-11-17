package homework.h14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void firstExample() {
    assertEquals("ca", solution.removeDuplicates("abbaca"));
  }

  @Test
  void secondExample() {
    assertEquals("ay", solution.removeDuplicates("azxxzy"));
  }

  @Test
  void noDuplicates() {
    assertEquals("abc", solution.removeDuplicates("abc"));
  }

  @Test
  void removesAllLetters() {
    assertEquals("", solution.removeDuplicates("abba"));
  }

  @Test
  void singleLetter() {
    assertEquals("a", solution.removeDuplicates("a"));
  }

  @Test
  void oddNumberOfSameLetters() {
    assertEquals("a", solution.removeDuplicates("aaaaa"));
  }
}
