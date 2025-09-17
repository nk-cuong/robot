package com;

public enum Direction {
    DOWN(0, -1),
    LEFT(-1, 0),
    UP(0, 1),
    RIGHT(1, 0);

    private final int dx, dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }

    public Direction turnRight() {
        return switch (this) {
            case DOWN -> LEFT;
            case LEFT -> UP;
            case UP -> RIGHT;
            case RIGHT -> DOWN;
        };
    }
}
