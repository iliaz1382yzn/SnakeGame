package com.snakegame;

import com.snakegame.engine.GameEngine;
import com.snakegame.model.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    @Test
    void snakeMovesRight() {
        GameEngine engine = new GameEngine(10, 10);
        var start = engine.getSnake().getHead();
        assertTrue(engine.move(Direction.RIGHT));
        assertEquals(start.getX() + 1, engine.getSnake().getHead().getX());
    }

    @Test
    void snakeDiesAtWall() {
        GameEngine engine = new GameEngine(5, 5);
        for (int i = 0; i < 3; i++) engine.move(Direction.RIGHT);
        assertFalse(engine.move(Direction.RIGHT));
        assertFalse(engine.isRunning());
    }

    @Test
    void scoreStartsAtZero() {
        GameEngine engine = new GameEngine(10, 10);
        assertEquals(0, engine.getScore());
        assertNotNull(engine.getFood());
    }
}