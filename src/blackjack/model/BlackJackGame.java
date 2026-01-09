package blackjack.model;

public class BlackJackGame {
    private Deck deck;
    private Player player;
    private Dealer dealer;

    public BlackJackGame(String playerName, int initialChips) {
        this.deck = new Deck();
        this.player = new Player(playerName, initialChips);
        this.dealer = new Dealer();
    }

    public void startNewRound() {
        deck.reset();
        player.clearHand();
        dealer.clearHand();

        // Repartir cartas iniciales
        player.receiveCard(deck.dealCard());
        dealer.receiveCard(deck.dealCard());
        player.receiveCard(deck.dealCard());
        dealer.receiveCard(deck.dealCard());
    }

    public void playerHit() {
        player.receiveCard(deck.dealCard());
    }

    public void playerStand() {
        // El dealer juega automáticamente
        dealer.revealFirstCard();
        while (dealer.shouldHit()) {
            dealer.receiveCard(deck.dealCard());
        }
    }

    public GameResult determineWinner() {
        int playerScore = player.getHand().calculateScore();
        int dealerScore = dealer.getHand().calculateScore();

        if (player.getHand().isBlackjack() && !dealer.getHand().isBlackjack()) {
            return GameResult.PLAYER_BLACKJACK;
        } else if (!player.getHand().isBlackjack() && dealer.getHand().isBlackjack()) {
            return GameResult.DEALER_BLACKJACK;
        } else if (player.getHand().isBust()) {
            return GameResult.PLAYER_BUST;
        } else if (dealer.getHand().isBust()) {
            return GameResult.DEALER_BUST;
        } else if (playerScore > dealerScore) {
            return GameResult.PLAYER_WINS;
        } else if (playerScore < dealerScore) {
            return GameResult.DEALER_WINS;
        } else {
            return GameResult.PUSH;
        }
    }

    // Getters
    public Player getPlayer() {
        return player;
    }

    public Dealer getDealer() {
        return dealer;
    }

    public Deck getDeck() {
        return deck;
    }

    public enum GameResult {
        PLAYER_BLACKJACK,
        DEALER_BLACKJACK,
        PLAYER_WINS,
        DEALER_WINS,
        PLAYER_BUST,
        DEALER_BUST,
        PUSH
    }
}