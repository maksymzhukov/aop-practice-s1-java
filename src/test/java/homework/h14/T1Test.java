package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void firstExample() {
    assertThat(solution.removeDuplicates("abbaca")).isEqualTo("ca");
  }

  @Test
  void secondExample() {
    assertThat(solution.removeDuplicates("azxxzy")).isEqualTo("ay");
  }

  @Test
  void noDuplicates() {
    assertThat(solution.removeDuplicates("abc")).isEqualTo("abc");
  }

  @Test
  void removesAllLetters() {
    assertThat(solution.removeDuplicates("abba")).isEqualTo("");
  }

  @Test
  void singleLetter() {
    assertThat(solution.removeDuplicates("a")).isEqualTo("a");
  }

  @Test
  void oddNumberOfSameLetters() {
    assertThat(solution.removeDuplicates("aaaaa")).isEqualTo("a");
  }
}
