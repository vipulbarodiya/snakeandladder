package org.example.snakesandladders.services;

import lombok.NoArgsConstructor;
import org.example.snakesandladders.enums.ObstacleType;
import org.example.snakesandladders.factory.ObstacleFactory;
import org.example.snakesandladders.models.*;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Random;

@NoArgsConstructor
public class Game {
    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private final ObstacleFactory obstacleFactory = new ObstacleFactory();
    private int numOfSnakes;
    private int numOfLadders;

    public Game(int size, int snakes, int ladders, int dices){
        board = new Board(size);
        addObstacle(ObstacleType.SNAKE, snakes);
        addObstacle(ObstacleType.LADDER, ladders);
        dice = new Dice(dices);
        this.players = new ArrayDeque<>();
    }

    private void addObstacle(ObstacleType obstacleType, int count) {
        Random random  = new Random();
        int size = board.getSize();
        while(count>0) {
            int up = random.nextInt(size - 1) + 2;
            int down = random.nextInt(up-1) + 1;
            if(up == size - 1 || down == size - 1) continue;
            if(board.addObstacle(obstacleFactory.createObstacle(obstacleType, up, down))){
                count--;
            }
        }
    }

    public void addPlayers(Player player) {
        players.add(player);
    }

    public void startGame() {
        board.printBoard(players);
        while(players.size() > 1) {

            Player currPlayer = players.poll();
            assert currPlayer != null;
            int offset = dice.roll();

            System.out.println(currPlayer.getName()+"'s move -  currently at - " + currPlayer.getPosition());
            System.out.println(currPlayer.getName()+" rolled " + offset);

            int nextPosition = board.getNewPosition(currPlayer, offset);

            if(nextPosition == currPlayer.getPosition()) {
                players.offer(currPlayer);
                continue;
            }
            currPlayer.setPosition(nextPosition);


            if(nextPosition  == board.getSize()) {
                System.out.println(currPlayer.getName()+ " reached the castle.");
            } else {
                players.offer(currPlayer);
            }

            board.printBoard(players);

        }
    }

}
