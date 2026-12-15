package com.snakegame;

import com.snakegame.db.ScoreRepository;
import com.snakegame.engine.GameEngine;
import com.snakegame.model.*;
import com.snakegame.patterns.GameObserver;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScoreRepository repo = new ScoreRepository();
        GameEngine engine = new GameEngine(20, 15);

        engine.addObserver(new GameObserver() {
            @Override
            public void onScoreChanged(int score) {
                System.out.println("Score: " + score);
            }
            @Override
            public void onGameOver(int finalScore) {
                System.out.println("Game Over! Final Score: " + finalScore);
                repo.saveScore(finalScore);
                System.out.println("High Score: " + repo.getHighScore());
            }
        });

        Scanner scanner = new Scanner(System.in);
        System.out.println("Controls: w=UP, s=DOWN, a=LEFT, d=RIGHT, q=QUIT");

        while (engine.isRunning()) {
            System.out.print("Move: ");
            String input = scanner.nextLine().toLowerCase();
            Direction dir = switch (input) {
                case "w" -> Direction.UP;
                case "s" -> Direction.DOWN;
                case "a" -> Direction.LEFT;
                case "d" -> Direction.RIGHT;
                case "q" -> null;
                default -> null;
            };
            if (dir == null) break;
            engine.move(dir);
            System.out.println("Head: " + engine.getSnake().getHead() + ", Food: " + engine.getFood().getPosition());
        }
        scanner.close();
    }
}