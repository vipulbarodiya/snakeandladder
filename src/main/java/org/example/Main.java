package org.example;

import org.example.snakesandladders.services.Game;
import org.example.snakesandladders.models.Player;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println(String.format("Hello to snake and ladders game!"));

        System.out.println("Enter the size of the board: ");
        int boardSize = sc.nextInt();

        System.out.println("Enter the number of the snakes in the board: ");
        int snakes = sc.nextInt();

        System.out.println("Enter the number of the ladders in the board: ");
        int ladders = sc.nextInt();

        System.out.println("Enter the size of the no. of dices in the board: ");
        int dice = sc.nextInt();

        Game game = new Game(boardSize, snakes, ladders, dice);

        System.out.println("Enter the number of players you want to play the game with: ");
        int players = sc.nextInt();

        for(int i=0; i< players; i++) {
            System.out.println("Enter the name of player " + i);
            String name = sc.next();
            game.addPlayers(new Player(name, 1));
        }

        game.startGame();
    }
}
