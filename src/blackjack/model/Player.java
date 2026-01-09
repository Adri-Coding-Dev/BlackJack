package blackjack.model;

public class Player {
    private Hand hand;
    private String name;
    private int chips;
    private int bet;

    public Player(String name, int initialChips) {
        this.name = name;
        this.hand = new Hand();
        this.chips = initialChips;
        this.bet = 0;
    }

    public void receiveCard(Card card) {
        hand.addCard(card);
    }

    public Hand getHand() {
        return hand;
    }

    public void clearHand() {
        hand.clear();
    }

    public void placeBet(int amount) {
        if (amount <= chips) {
            bet = amount;
            chips -= amount;
        }
    }

    public void winBet() {
        chips += bet * 2;
        bet = 0;
    }

    public void loseBet() {
        bet = 0;
    }

    public void push() {
        chips += bet;
        bet = 0;
    }

    public void blackjack() {
        chips += (int) (bet * 2.5);
        bet = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getChips() {
        return chips;
    }

    public int getBet() {
        return bet;
    }

    public boolean canPlaceBet(int amount) {
        return amount <= chips;
    }
}