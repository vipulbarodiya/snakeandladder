package org.example.snakesandladders.models;

import org.example.snakesandladders.enums.ObstacleType;

public class Snake extends Obstacle {

    public Snake(int src, int dest) {
        super(src, dest);
    }

    public ObstacleType getType() {
        return ObstacleType.SNAKE;
    }
}
