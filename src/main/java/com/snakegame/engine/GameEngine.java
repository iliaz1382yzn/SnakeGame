package com.snakegame.engine;

import com.snakegame.model.*;
import com.snakegame.patterns.FoodFactory;
import com.snakegame.patterns.GameObserver;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private final Board board;
    private final Snake snake;
    private Food food;
    private int score = 0;
    private boolean running = true;
    private final FoodFactory foodFactory = new FoodFactory();
    private final List<GameObserver> observers = new ArrayList<>();

    public GameEngine(int width, int height) {
        this.board = new Board(width, height);
        this.snake = new Snake(new Position(width / 2, height / 2));
        this.food = foodFactory.createFood(board, snake);
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public boolean move(Direction dir) {
        if (!running) return false;

        Position newHead = snake.getHead().move(dir);
        if (!board.isInside(newHead) || snake.collidesWith(newHead)) {
            running = false;
            observers.forEach(o -> o.onGameOver(score));
            return false;
        }

        boolean eats = newHead.equals(food.getPosition());
        snake.move(newHead, eats);

        if (eats) {
            score += 10;
            food = foodFactory.createFood(board, snake);
            observers.forEach(o -> o.onScoreChanged(score));
        }
        return true;
    }

    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public Board getBoard() { return board; }
    public int getScore() { return score; }
    public boolean isRunning() { return running; }
}