package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void followsOrderFromArr2() {
    assertThat(solution.relativeSortArray(new int[] {1, 2, 1, 2}, new int[] {2, 1}))
        .containsExactly(2, 2, 1, 1);
  }

  @Test
  void sortsValuesMissingFromArr2() {
    assertThat(solution.relativeSortArray(new int[] {5, 3, 4, 1}, new int[] {3}))
        .containsExactly(3, 1, 4, 5);
  }

  @Test
  void keepsAllDuplicates() {
    assertThat(solution.relativeSortArray(new int[] {2, 7, 2, 7, 7}, new int[] {7}))
        .containsExactly(7, 7, 7, 2, 2);
  }

  @Test
  void handlesZero() {
    assertThat(solution.relativeSortArray(new int[] {3, 0, 2, 0}, new int[] {0}))
        .containsExactly(0, 0, 2, 3);
  }

  @Test
  void handlesLargestAllowedValue() {
    assertThat(solution.relativeSortArray(new int[] {5, 1000, 1, 1000}, new int[] {1000}))
        .containsExactly(1000, 1000, 1, 5);
  }

  @Test
  void singleElement() {
    assertThat(solution.relativeSortArray(new int[] {4}, new int[] {4})).containsExactly(4);
  }
}
