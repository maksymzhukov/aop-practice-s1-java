package homework.h15;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    assertEquals(32, solution.rangeSumBST(createTree(), 7, 15));
  }

  @Test
  void secondExample() {
    TreeNode root = createTree();
    root.left.left.left = new TreeNode(1);
    root.left.right.left = new TreeNode(6);
    root.right.left = new TreeNode(13);
    assertEquals(23, solution.rangeSumBST(root, 6, 10));
  }

  @Test
  void includesBothBoundaries() {
    assertEquals(12, solution.rangeSumBST(createTree(), 5, 7));
  }

  @Test
  void sumsEntireTree() {
    assertEquals(58, solution.rangeSumBST(createTree(), 1, 20));
  }

  @Test
  void noValuesInRange() {
    assertEquals(0, solution.rangeSumBST(createTree(), 8, 9));
  }

  @Test
  void singleNodeInsideRange() {
    TreeNode root = new TreeNode(10);
    assertEquals(10, solution.rangeSumBST(root, 10, 10));
  }

  @Test
  void singleNodeOutsideRange() {
    TreeNode root = new TreeNode(10);
    assertEquals(0, solution.rangeSumBST(root, 1, 9));
  }
}
