package org.example.snakesandladders.factory;

import org.example.snakesandladders.enums.ObstacleType;
import org.example.snakesandladders.models.*;

public class ObstacleFactory {

    public Obstacle createObstacle(ObstacleType type, int from, int to) {
        return switch (type) {
            case SNAKE -> new Snake(from, to);
            case LADDER -> new Ladder(to, from);
        };
    }

}
