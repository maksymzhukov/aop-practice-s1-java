package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import homework.h15.T2.TreeNode;
import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  private TreeNode createTree() {
    TreeNode root = new TreeNode(10);
    root.left = new TreeNode(5);
    root.right = new TreeNode(15);
    root.left.left = new TreeNode(3);
    root.left.right = new TreeNode(7);
    root.right.right = new TreeNode(18);
    return root;
  }

  @Test
  void firstExample() {
    assertThat(solution.rangeSumBST(createTree(), 7, 15)).isEqualTo(32);
  }

  @Test
  void secondExample() {
    TreeNode root = createTree();
    root.left.left.left = new TreeNode(1);
    root.left.right.left = new TreeNode(6);
    root.right.left = new TreeNode(13);
    assertThat(solution.rangeSumBST(root, 6, 10)).isEqualTo(23);
  }

  @Test
  void includesBothBoundaries() {
    assertThat(solution.rangeSumBST(createTree(), 5, 7)).isEqualTo(12);
  }

  @Test
  void sumsEntireTree() {
    assertThat(solution.rangeSumBST(createTree(), 1, 20)).isEqualTo(58);
  }

  @Test
  void noValuesInRange() {
    assertThat(solution.rangeSumBST(createTree(), 8, 9)).isEqualTo(0);
  }

  @Test
  void singleNodeInsideRange() {
    TreeNode root = new TreeNode(10);
    assertThat(solution.rangeSumBST(root, 10, 10)).isEqualTo(10);
  }

  @Test
  void singleNodeOutsideRange() {
    TreeNode root = new TreeNode(10);
    assertThat(solution.rangeSumBST(root, 1, 9)).isEqualTo(0);
  }
}
