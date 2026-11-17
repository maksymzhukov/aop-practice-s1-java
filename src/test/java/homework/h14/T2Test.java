package homework.h14;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void newQueueIsEmpty() {
    T2 queue = new T2();
    assertTrue(queue.empty());
  }

  @Test
  void leetCodeExample() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    assertEquals(1, queue.peek());
    assertEquals(1, queue.pop());
    assertFalse(queue.empty());
  }

  @Test
  void removesInInsertionOrder() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    queue.push(3);
    assertEquals(1, queue.pop());
    assertEquals(2, queue.pop());
    assertEquals(3, queue.pop());
    assertTrue(queue.empty());
  }

  @Test
  void peekDoesNotRemoveElement() {
    T2 queue = new T2();
    queue.push(5);
    assertEquals(5, queue.peek());
    assertEquals(5, queue.peek());
    assertFalse(queue.empty());
    assertEquals(5, queue.pop());
    assertTrue(queue.empty());
  }

  @Test
  void mixesPushAndPop() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    assertEquals(1, queue.pop());
    queue.push(3);
    queue.push(4);
    assertEquals(2, queue.pop());
    assertEquals(3, queue.pop());
    assertEquals(4, queue.pop());
    assertTrue(queue.empty());
  }

  @Test
  void reusesEmptyQueue() {
    T2 queue = new T2();
    queue.push(7);
    assertEquals(7, queue.pop());
    assertTrue(queue.empty());
    queue.push(8);
    assertEquals(8, queue.pop());
    assertTrue(queue.empty());
  }
}
