package com;

public class Robot implements Movable {
    private Position position;
    private Direction direction;
    private BoundaryChecker boundaryChecker;

    public Robot(Position position, Direction direction, BoundaryChecker boundaryChecker) {
        if (!boundaryChecker.isValidPosition(position)) {
            System.out.println("Initial position must be inside the board !!!");
            throw new IllegalArgumentException();
        }
        this.position = position;
        this.direction = direction;
        this.boundaryChecker = boundaryChecker;
    }

    @Override
    public void move(int steps) {
        for (int i = 0; i < steps; i++) {
            moveOneStep();
        }
    }

    private void moveOneStep() {
        Position nextPosition = position.next(direction);

        if (boundaryChecker.isValidPosition(nextPosition)) {
            position = nextPosition;
            System.out.println("Change position: " + position.getX() + ", " + position.getY());
        } else {
            direction = direction.turnRight();
            System.out.println("Change direction: " + direction);
            moveOneStep();
        }
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public Direction getDirection() {
        return direction;
    }
}
