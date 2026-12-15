package com.snakegame.patterns;

import com.snakegame.model.Board;
import com.snakegame.model.Food;
import com.snakegame.model.Position;
import com.snakegame.model.Snake;

import java.util.Random;

public class FoodFactory {
    private final Random random = new Random();

    public Food createFood(Board board, Snake snake) {
        Position pos;
        do {
            pos = new Position(random.nextInt(board.getWidth()), random.nextInt(board.getHeight()));
        } while (snake.collidesWith(pos));
        return new Food(pos);
    }
}