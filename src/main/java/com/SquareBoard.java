package com;

public class SquareBoard implements BoundaryChecker {

    private final int size;

    public  SquareBoard(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    @Override
    public boolean isValidPosition(Position position) {
        return position.getX() >= 0 && position.getX() < size && position.getY() >= 0 && position.getY() < size;
    }
}
