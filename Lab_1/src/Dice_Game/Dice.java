package Dice_Game;

import java.util.Random;

public class Dice {
    private int value;

    public void roll() {
        Random rand = new Random();
        value = rand.nextInt(6) + 1; // từ 1 đến 6
    }

    public int getValue() {
        return value;
    }
}

