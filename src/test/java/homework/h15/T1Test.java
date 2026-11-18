package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import homework.h15.T1.TreeNode;
import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void emptyTree() {
    assertThat(solution.invertTree(null)).isNull();
  }

  @Test
  void singleNode() {
    TreeNode root = new TreeNode(5);
    TreeNode result = solution.invertTree(root);
    assertThat(result).isSameAs(root);
    assertThat(result.val).isEqualTo(5);
    assertThat(result.left).isNull();
    assertThat(result.right).isNull();
  }

  @Test
  void swapsChildren() {
    TreeNode root = new TreeNode(2);
    root.left = new TreeNode(1);
    root.right = new TreeNode(3);
    TreeNode result = solution.invertTree(root);
    assertThat(result.val).isEqualTo(2);
    assertThat(result.left.val).isEqualTo(3);
    assertThat(result.right.val).isEqualTo(1);
  }

  @Test
  void invertsAllLevels() {
    TreeNode root = new TreeNode(4);
    root.left = new TreeNode(2);
    root.right = new TreeNode(7);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);
    root.right.left = new TreeNode(6);
    root.right.right = new TreeNode(9);
    TreeNode result = solution.invertTree(root);
    assertThat(result.val).isEqualTo(4);
    assertThat(result.left.val).isEqualTo(7);
    assertThat(result.right.val).isEqualTo(2);
    assertThat(result.left.left.val).isEqualTo(9);
    assertThat(result.left.right.val).isEqualTo(6);
    assertThat(result.right.left.val).isEqualTo(3);
    assertThat(result.right.right.val).isEqualTo(1);
  }

  @Test
  void leftBranchBecomesRightBranch() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.left.left = new TreeNode(3);
    TreeNode result = solution.invertTree(root);
    assertThat(result.left).isNull();
    assertThat(result.right.val).isEqualTo(2);
    assertThat(result.right.left).isNull();
    assertThat(result.right.right.val).isEqualTo(3);
  }
}
