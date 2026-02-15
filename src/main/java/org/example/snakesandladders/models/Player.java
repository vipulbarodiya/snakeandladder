package org.example.snakesandladders.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class Player {
    private int position = 1;
    private String name;

    public Player(String name, int position) {
        this.name = name;
        this.position = position;
    }

}
