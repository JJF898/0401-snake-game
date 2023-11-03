/*
 * Created on 2026-11-18
 *
 * Copyright (c) 2026 Nadine von Frankenberg
 */

import java.util.Objects;
import java.util.Random;

public class Position {
    private static Random rand = new Random();

    protected int x;
    protected int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position add(Position position) {
        return new Position(this.x + position.x, this.y + position.y);
    }

    // Two positions are equal if they have the same x and y
    @Override
    public boolean equals(Object other) {
        return other instanceof Position position && this.x == position.x && this.y == position.y;
    }

    // Equal positions must have the same hash code (e.g. for HashSet)
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public static Position randomPosition() {
        int randomX = SnakeGame.WIDTH / SnakeGame.SQUARE_SIZE;
        int randomY = SnakeGame.HEIGHT / SnakeGame.SQUARE_SIZE;

        return new Position(rand.nextInt(randomX), rand.nextInt(randomY));
    }
}
