package homework.h16;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void firstExample() {
    int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
    int[][] expected = {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}};
    assertThat(solution.floodFill(image, 1, 1, 2)).isDeepEqualTo(expected);
  }

  @Test
  void sameColorChangesNothing() {
    int[][] image = {{0, 0, 0}, {0, 0, 0}};
    int[][] expected = {{0, 0, 0}, {0, 0, 0}};
    assertThat(solution.floodFill(image, 0, 0, 0)).isDeepEqualTo(expected);
  }

  @Test
  void doesNotFillDiagonally() {
    int[][] image = {{1, 0}, {0, 1}};
    int[][] expected = {{2, 0}, {0, 1}};
    assertThat(solution.floodFill(image, 0, 0, 2)).isDeepEqualTo(expected);
  }

  @Test
  void singlePixel() {
    int[][] image = {{1}};
    int[][] expected = {{5}};
    assertThat(solution.floodFill(image, 0, 0, 5)).isDeepEqualTo(expected);
  }

  @Test
  void singleRowWithBarrier() {
    int[][] image = {{1, 1, 0, 1}};
    int[][] expected = {{2, 2, 0, 1}};
    assertThat(solution.floodFill(image, 0, 0, 2)).isDeepEqualTo(expected);
  }

  @Test
  void fillsLargeArea() {
    int[][] image = new int[50][50];
    int[][] expected = new int[50][50];
    for (int[] row : expected) {
      Arrays.fill(row, 7);
    }
    assertThat(solution.floodFill(image, 0, 0, 7)).isDeepEqualTo(expected);
  }
}
