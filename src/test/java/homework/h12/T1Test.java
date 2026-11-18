package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void alreadySorted() {
    assertThat(solution.heightChecker(new int[] {1, 2, 3, 4, 5})).isEqualTo(0);
  }

  @Test
  void allHeightsEqual() {
    assertThat(solution.heightChecker(new int[] {3, 3, 3, 3})).isEqualTo(0);
  }

  @Test
  void oneStudent() {
    assertThat(solution.heightChecker(new int[] {100})).isEqualTo(0);
  }

  @Test
  void twoStudentsSwapped() {
    assertThat(solution.heightChecker(new int[] {2, 1})).isEqualTo(2);
  }

  @Test
  void allPositionsWrong() {
    assertThat(solution.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }

  @Test
  void repeatedHeightsWithSomeWrongPositions() {
    assertThat(solution.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }
}
