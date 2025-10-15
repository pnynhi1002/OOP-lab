package Dice_Game;

public class Player {
    private String choice;
    private int bet;
    private int wallet;

    public Player(int walletStart) {
        wallet = walletStart;
    }

    public void setBet(int bet) {
        this.bet = bet;
    }

    public int getBet() {
        return bet;
    }

    public void setChoice(String choice) {
        this.choice = choice.toLowerCase();
    }

    public String getChoice() {
        return choice;
    }

    public int getWallet() {
        return wallet;
    }

    public void addWallet(int amount) {
        wallet += amount;
    }
}

