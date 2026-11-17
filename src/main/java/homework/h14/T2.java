package homework.h14;

import java.util.Stack;

// https://leetcode.com/problems/implement-queue-using-stacks/

public class T2 {
  private final Stack<Integer> input = new Stack<>();
  private final Stack<Integer> output = new Stack<>();

  public void push(int x) {
    input.push(x);
  }

  public int pop() {
    transfer();
    return output.pop();
  }

  public int peek() {
    transfer();
    return output.peek();
  }

  public boolean empty() {
    return input.isEmpty() && output.isEmpty();
  }

  private void transfer() {
    if (output.isEmpty()) {
      while (!input.isEmpty()) {
        output.push(input.pop());
      }
    }
  }
}
