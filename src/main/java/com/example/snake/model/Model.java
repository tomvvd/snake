package com.example.snake.model;

import java.util.*;

public class Model {
    private final int boardLength = 15;
    private Cell[][] board;
    private List<Position> emptyPlaces;
    private LinkedList<Position> snakeBody;
    private Position food;
    private Direction dir;
    private boolean gameOver;
    private Timer timer;

    public Model(){
        this.board = new Cell[this.boardLength][this.boardLength];
        this.emptyPlaces = new ArrayList<>();
        this.snakeBody = new LinkedList<>();
        for (int i = 0; i < this.boardLength; i++) {
            for (int j = 0; j < this.boardLength; j++) {
                Position pos = new Position(i,j);
                if(i == this.boardLength/2 && j < 3){
                    this.snakeBody.add(0,pos);
                    this.board[i][j] = Cell.SNAKE;
                }
                else{
                    this.emptyPlaces.add(pos);
                    this.board[i][j] = Cell.NOTHING;
                }
            }
        }

        this.addFood();
        this.dir = Direction.EAST;
        this.gameOver = false;
        this.timer = new Timer();
    }
    
    public void addFood(){
        int val = (int) (Math.random() * this.emptyPlaces.size());
        this.food = this.emptyPlaces.remove(val);
        this.board[food.getRow()][this.food.getColumn()] = Cell.FOOD;
    }

    public void start(){
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!gameOver && !emptyPlaces.isEmpty()) {
                    move();
                } else {
                    timer.cancel();
                }
            }
        }, 0, 1000);
    }

    private void move() {
        Position head = snakeBody.getFirst();
        Position newHead = head.next(this.dir);

        if (newHead.getRow() < 0 || newHead.getRow() >= boardLength || newHead.getColumn() < 0 || newHead.getColumn() >= boardLength) {
            this.gameOver = true;
            return;
        }

        if (snakeBody.contains(newHead)) {
            this.gameOver = true;
            return;
        }

        snakeBody.addFirst(newHead);
        this.board[newHead.getRow()][newHead.getColumn()] = Cell.SNAKE;

        if (newHead.equals(food)) {
            addFood();
        }
        else {
            this.emptyPlaces.remove(newHead);
            Position lastPositionSnake = snakeBody.removeLast();
            this.emptyPlaces.add(lastPositionSnake);
            this.board[lastPositionSnake.getRow()][lastPositionSnake.getColumn()] = Cell.NOTHING;
        }
    }

    public Cell[][] getBoard(){
        return this.board;
    }

    public void setDir(Direction dir){
        if(!this.dir.isOpposite(dir)){
            this.dir = dir;
        }
    }

    public int getBoardLength() {
        return this.boardLength;
    }
}
