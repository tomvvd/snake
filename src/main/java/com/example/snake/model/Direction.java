package com.example.snake.model;

public enum Direction {
    NORTH(-1,0),
    SOUTH(1,0),
    EAST(0,1),
    WEST(0,-1);

    private int deltaRow;
    private int deltaColumn;

    private Direction(int deltaRow, int deltaColumn){
        this.deltaRow = deltaRow;
        this.deltaColumn = deltaColumn;
    }

    public int getDeltaRow() {
        return this.deltaRow;
    }

    public int getDeltaColumn() {
        return this.deltaColumn;
    }

    public boolean isOpposite(Direction dir){
        return (this.deltaRow == dir.deltaRow && this.deltaColumn != dir.deltaColumn)
                || (this.deltaColumn == dir.deltaColumn && this.deltaRow != dir.deltaRow);
    }
}