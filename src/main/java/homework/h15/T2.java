package homework.h15;

import java.util.Stack;

// https://leetcode.com/problems/range-sum-of-bst/

public class T2 {
  public static class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
      this.val = val;
    }
  }

  public int rangeSumBST(TreeNode root, int low, int high) {
    int sum = 0;
    Stack<TreeNode> stack = new Stack<>();
    if (root != null) {
      stack.push(root);
    }
    while (!stack.isEmpty()) {
      TreeNode current = stack.pop();
      if (current.val >= low && current.val <= high) {
        sum += current.val;
      }
      if (current.left != null && current.val > low) {
        stack.push(current.left);
      }
      if (current.right != null && current.val < high) {
        stack.push(current.right);
      }
    }
    return sum;
  }
}
