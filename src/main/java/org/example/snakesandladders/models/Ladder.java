package org.example.snakesandladders.models;

import org.example.snakesandladders.enums.ObstacleType;

public class Ladder extends Obstacle {

    public Ladder(int src, int dest) {
        super(src, dest);
    }

    @Override
    public ObstacleType getType() {
        return ObstacleType.LADDER;
    }
}
