package org.example.snakesandladders.models;

import lombok.Getter;
import lombok.Setter;
import org.example.Main;
import org.example.snakesandladders.enums.ObstacleType;

import java.util.Queue;

@Getter
@Setter
public class Board {
    private int size;
    private int sideLength;

    private Cell[][] grid;

    public Board(int size) {
        this.size = size;
        this.sideLength = (int) Math.sqrt(size);
        this.grid = new Cell[sideLength][sideLength];
        initialiseBoard();
    }

    public void initialiseBoard(){
        int position = 1;
        boolean leftToRight = false;

        for(int i=sideLength-1; i>=0; i--) {
            if(leftToRight) {
                for(int j = 0; j<sideLength; j++) {
                    grid[i][j] = new Cell(position++);
                }
            } else {
                for(int j = sideLength-1; j>=0; j--) {
                    grid[i][j] = new Cell(position++);
                }
            }
            leftToRight = !leftToRight;
        }

    }



    public int getRow(int position) {
        int row =  (position -1) / sideLength;
        return sideLength -1 -row;
    }

    public int getCol(int position) {
        int row = getRow(position);
        int col = (position -1) % sideLength;
        return (row%2 == 1 )? (sideLength - 1 - col) : col;
    }

    public Cell getCell(int position) {
        return grid[getRow(position)][getCol(position)];
    }

    public boolean addObstacle(Obstacle obstacle) {
        Cell src = getCell(obstacle.getSrc());
        Cell dest = getCell(obstacle.getDest());

        if(src.hasObstacle() || dest.hasObstacle()) {
            return false;
        }
        src.setObstacle(obstacle);
        return true;
    }

    public int getNewPosition(Player player, int offset) {
        int newPosition = player.getPosition() + offset;

        if(newPosition > size) {
            System.out.println("Out of the board, retry.");
            return player.getPosition();
        }
        Cell cell = grid[getRow(newPosition)][getCol(newPosition)];
        int finalPosition = cell.getFinalPosition();

        if(finalPosition < newPosition) {
            System.out.println("Snake has bitten :  moving from " + newPosition +" to "+ finalPosition);
        } else if (finalPosition > newPosition){
            System.out.println("Ladder found: moving from " + newPosition +" to "+ finalPosition);
        } else {
            System.out.println(player.getName() + " moved from " + player.getPosition() + " to " + newPosition);
        }
        return finalPosition;
    }

    public void printBoard(Queue<Player> players) {
        System.out.println("\nCurrent Board State:");

        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                int position = grid[i][j].getPosition();
                String cellContent = String.valueOf(position);

                if (grid[i][j].hasObstacle()) {
                    Obstacle obstacle = grid[i][j].getObstacle();
                    cellContent = (obstacle.getType() == ObstacleType.SNAKE) ? "🐍" + obstacle.getDest() : "🪜" + obstacle.getDest();
                }

                for (Player player : players) {
                    if (player.getPosition() == position) {
//                        cellContent = player.getName().substring(0, 1);
                        cellContent = player.getName();
                    }
                }

                System.out.printf("%-8s", cellContent);
            }
            System.out.println();
        }
        System.out.println();
    }

}
