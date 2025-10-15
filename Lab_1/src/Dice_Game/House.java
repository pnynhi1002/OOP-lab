package Dice_Game;

public class House {
    //Limits to determine "small" or "big" results
    private final byte min_small = 4;
    private final byte max_small = 10;
    private final byte min_big = 11;
    private final byte max_big = 17;

    private Dice[] dices = new Dice[3];
    private int wallet;

    public House (int walletStart) {
        this.wallet = walletStart;
        for  (int i = 0; i < 3; i++) {
            dices[i] = new Dice();
        }
    }

    public void rollDices() {
        for (Dice  d : dices) {
            d.roll();
        }
    }

    public int sumDices() {
        int sum = 0;
        for (Dice d : dices) {
            sum += d.getValue();
        }
        return sum;
    }
}
