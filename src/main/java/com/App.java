package com;

public class App {
    public static void main( String[] args ) {

        BoundaryChecker boundaryChecker = new SquareBoard(8);
        Position position = new Position(3,0);
        Robot robot = new Robot(position, Direction.UP, boundaryChecker);
        robot.move(12);
    }
}
