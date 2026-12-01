/*
 * Created on 2026-11-18
 *
 * Copyright (c) 2026 Nadine von Frankenberg
 */

import java.util.ArrayList;

public class Snake {
  private SnakeSegment head;
  private Direction direction = Direction.RIGHT; // Set the default direction to RIGHT

  private boolean shouldGrow = false;

  public Snake() {
    // You may change this code for extra credit (implement some fancy stuff!)
    // Feel free to make the starting position random
    Position startingPosition = new Position(10, 10);
    head = new SnakeSegment(startingPosition);
  }

  public void shouldGrow() {
    shouldGrow = true;
  }

  // Removes the last node (tail) of the snake, leaves head untouched
  private void removeTail() {
    SnakeSegment node = head.getNext();
    SnakeSegment prevNode = head;
    while (node != null) {
      node = node.getNext();
      prevNode.getNext();
    }
    prevNode.setNext(null);
  }

  // Returns true if the snake is colliding with itself
  public boolean isColliding() {
    if (isBodyPartAt(head.getPosition())) {
      return true;
    }
    return false;
  }

  // Returns true if the specified position is inside the body of the snake
  public boolean isBodyPartAt(Position position) {
    SnakeSegment node = head.getNext();
    while (node != null) {
      if (node.getPosition() == position)
        return true;
      node = node.getNext();
    }
    return false;
  }

  // Sets the direction the snake will move in
  public void setDirection(Direction direction) {
    this.direction = direction;
  }

  // Gets the length of the snake
  public int getLength() {
    SnakeSegment node = head.getNext();
    int count = 1;
    while (node != null) {
      ++count;
      node = node.getNext();
    }
    return count;
  }

  // Moves the snake by one in the next direction
  public void move() {
    Position newPosition = head.getPosition().add(direction.deltaPosition());

    // HINT: Add and remove nodes here

    if (!shouldGrow) {
      removeTail();
    } else {
      shouldGrow = false;
    }

    // OPTIONAL: Handle the edges of the board (SnakeGame.WIDTH / SnakeGame.HEIGHT)
    // Either wrap around to the opposite side, or treat hitting an edge as a
    // collision
  }

  // Return the head of the snake
  public SnakeSegment getHead() {
    return this.head;
  }

  // TODO: Implement getBody()
  // Returns the start of the snake's body (NOT the head!)
  public SnakeSegment getBody() {
    return null;
  }

  // OPTIONAL: Implement an algorithm that moves the snake towards the food
  public Direction findNextMove(ArrayList<Food> food) {
    return null;
  }
}

class SnakeSegment {
  private Position position;
  private SnakeSegment next;

  public SnakeSegment(Position pos) {
    this.position = pos;
  }

  public Position getPosition() {
    return this.position;
  }

  public SnakeSegment getNext() {
    return this.next;
  }

  public void setNext(SnakeSegment next) {
    this.next = next;
  }
}
