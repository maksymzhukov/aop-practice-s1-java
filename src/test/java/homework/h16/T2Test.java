package homework.h16;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void firstExample() {
    int[][] trust = {{1, 2}};
    assertEquals(2, solution.findJudge(2, trust));
  }

  @Test
  void secondExample() {
    int[][] trust = {{1, 3}, {2, 3}};
    assertEquals(3, solution.findJudge(3, trust));
  }

  @Test
  void judgeCannotTrustAnyone() {
    int[][] trust = {{1, 3}, {2, 3}, {3, 1}};
    assertEquals(-1, solution.findJudge(3, trust));
  }

  @Test
  void singlePersonIsJudge() {
    int[][] trust = new int[0][2];
    assertEquals(1, solution.findJudge(1, trust));
  }

  @Test
  void noTrustBetweenSeveralPeople() {
    int[][] trust = new int[0][2];
    assertEquals(-1, solution.findJudge(3, trust));
  }

  @Test
  void notEveryoneTrustsCandidate() {
    int[][] trust = {{1, 3}, {2, 3}};
    assertEquals(-1, solution.findJudge(4, trust));
  }

  @Test
  void otherPeopleCanTrustEachOther() {
    int[][] trust = {{1, 2}, {1, 3}, {2, 3}};
    assertEquals(3, solution.findJudge(3, trust));
  }
}
