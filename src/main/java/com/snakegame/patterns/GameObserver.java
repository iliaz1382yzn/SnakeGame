package com.snakegame.patterns;

public interface GameObserver {
    void onScoreChanged(int score);
    void onGameOver(int finalScore);
}