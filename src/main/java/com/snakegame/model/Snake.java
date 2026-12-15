package com.snakegame.model;

import java.util.LinkedList;

public class Snake {
    private final LinkedList<Position> body = new LinkedList<>();

    public Snake(Position start) {
        body.add(start);
    }

    public Position getHead() {
        return body.getFirst();
    }

    public LinkedList<Position> getBody() {
        return body;
    }

    public void move(Position newHead, boolean grow) {
        body.addFirst(newHead);
        if (!grow) {
            body.removeLast();
        }
    }

    public boolean collidesWith(Position pos) {
        return body.contains(pos);
    }
}