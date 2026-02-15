package org.example.snakesandladders.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.snakesandladders.enums.ObstacleType;

@Getter
@Setter
@RequiredArgsConstructor
public abstract class Obstacle {
    private int src;
    private int dest;

    private ObstacleType type;

    public Obstacle(int src, int dest) {
        this.src = src;
        this.dest = dest;
    }

    public int movePlayer(){
        return dest;
    }
}
