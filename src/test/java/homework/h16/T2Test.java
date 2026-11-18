package homework.h16;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void firstExample() {
    int[][] trust = {{1, 2}};
    assertThat(solution.findJudge(2, trust)).isEqualTo(2);
  }

  @Test
  void secondExample() {
    int[][] trust = {{1, 3}, {2, 3}};
    assertThat(solution.findJudge(3, trust)).isEqualTo(3);
  }

  @Test
  void judgeCannotTrustAnyone() {
    int[][] trust = {{1, 3}, {2, 3}, {3, 1}};
    assertThat(solution.findJudge(3, trust)).isEqualTo(-1);
  }

  @Test
  void singlePersonIsJudge() {
    int[][] trust = new int[0][2];
    assertThat(solution.findJudge(1, trust)).isEqualTo(1);
  }

  @Test
  void noTrustBetweenSeveralPeople() {
    int[][] trust = new int[0][2];
    assertThat(solution.findJudge(3, trust)).isEqualTo(-1);
  }

  @Test
  void notEveryoneTrustsCandidate() {
    int[][] trust = {{1, 3}, {2, 3}};
    assertThat(solution.findJudge(4, trust)).isEqualTo(-1);
  }

  @Test
  void otherPeopleCanTrustEachOther() {
    int[][] trust = {{1, 2}, {1, 3}, {2, 3}};
    assertThat(solution.findJudge(3, trust)).isEqualTo(3);
  }
}
