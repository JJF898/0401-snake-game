/*
 * Created on 2026-11-18
 *
 * Copyright (c) 2026 Nadine von Frankenberg
 */

public enum Direction {
    // TODO: Implement.
    UP, DOWN, LEFT, RIGHT;

    public Position deltaPosition() {
        // TODO: should return the change in position for this direction
        // The change should be either +1 or -1 along the x or y axis
        switch (this) {
            case UP:
                return new Position(0, -1);
            case DOWN:
                return new Position(0, 1);
            case LEFT:
                return new Position(-1, 0);
            case RIGHT:
                return new Position(1, 0);
            default:
                return new Position(0, 0); // default position if not moving
        }
    }
}

