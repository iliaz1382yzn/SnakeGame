package com.snakegame.patterns;

import com.snakegame.model.Direction;

public interface MovementStrategy {
    Direction getNextDirection(Direction current);
}