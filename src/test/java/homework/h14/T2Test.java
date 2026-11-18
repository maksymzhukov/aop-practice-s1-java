package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void newQueueIsEmpty() {
    T2 queue = new T2();
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void leetCodeExample() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    assertThat(queue.peek()).isEqualTo(1);
    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.empty()).isFalse();
  }

  @Test
  void removesInInsertionOrder() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    queue.push(3);
    assertThat(queue.pop()).isEqualTo(1);
    assertThat(queue.pop()).isEqualTo(2);
    assertThat(queue.pop()).isEqualTo(3);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void peekDoesNotRemoveElement() {
    T2 queue = new T2();
    queue.push(5);
    assertThat(queue.peek()).isEqualTo(5);
    assertThat(queue.peek()).isEqualTo(5);
    assertThat(queue.empty()).isFalse();
    assertThat(queue.pop()).isEqualTo(5);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void mixesPushAndPop() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    assertThat(queue.pop()).isEqualTo(1);
    queue.push(3);
    queue.push(4);
    assertThat(queue.pop()).isEqualTo(2);
    assertThat(queue.pop()).isEqualTo(3);
    assertThat(queue.pop()).isEqualTo(4);
    assertThat(queue.empty()).isTrue();
  }

  @Test
  void reusesEmptyQueue() {
    T2 queue = new T2();
    queue.push(7);
    assertThat(queue.pop()).isEqualTo(7);
    assertThat(queue.empty()).isTrue();
    queue.push(8);
    assertThat(queue.pop()).isEqualTo(8);
    assertThat(queue.empty()).isTrue();
  }
}
