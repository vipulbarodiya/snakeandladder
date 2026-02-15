package org.example.snakesandladders.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Random;

@RequiredArgsConstructor
@Setter
@Getter
public class Dice {
    private static final Random random = new Random();
    private int size;

    public Dice(int size) {
        this.size = size;
    }


    public int roll(){
        int sum = 0;
        for(int i=0; i< size; i++) {
            sum += (random.nextInt(6) + 1);
        }
        return sum;
    }

}
