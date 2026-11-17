package homework.h15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import homework.h15.T1.TreeNode;
import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void emptyTree() {
    assertNull(solution.invertTree(null));
  }

  @Test
  void singleNode() {
    TreeNode root = new TreeNode(5);
    TreeNode result = solution.invertTree(root);
    assertSame(root, result);
    assertEquals(5, result.val);
    assertNull(result.left);
    assertNull(result.right);
  }

  @Test
  void swapsChildren() {
    TreeNode root = new TreeNode(2);
    root.left = new TreeNode(1);
    root.right = new TreeNode(3);
    TreeNode result = solution.invertTree(root);
    assertEquals(2, result.val);
    assertEquals(3, result.left.val);
    assertEquals(1, result.right.val);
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
    assertEquals(4, result.val);
    assertEquals(7, result.left.val);
    assertEquals(2, result.right.val);
    assertEquals(9, result.left.left.val);
    assertEquals(6, result.left.right.val);
    assertEquals(3, result.right.left.val);
    assertEquals(1, result.right.right.val);
  }

  @Test
  void leftBranchBecomesRightBranch() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.left.left = new TreeNode(3);
    TreeNode result = solution.invertTree(root);
    assertNull(result.left);
    assertEquals(2, result.right.val);
    assertNull(result.right.left);
    assertEquals(3, result.right.right.val);
  }
}
