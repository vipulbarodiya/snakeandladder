package org.example.snakesandladders.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class Cell {
    private int position;
    private Obstacle obstacle;

    public boolean hasObstacle() {
        return obstacle != null;
    }

    public Cell(int position){
        this.position = position;
        this.obstacle = null;
    }

    public int getFinalPosition() {
        return hasObstacle()? obstacle.movePlayer() :  position;
    }

}
