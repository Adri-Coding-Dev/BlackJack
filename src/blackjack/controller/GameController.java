package blackjack.controller;

import blackjack.model.*;
import blackjack.view.GamePanel;
import blackjack.view.ControlPanel;

public class GameController {
    private BlackJackGame game;
    private GameState currentState;
    private GamePanel gamePanel;
    private ControlPanel controlPanel;

    public GameController(String playerName, int initialChips) {
        this.game = new BlackJackGame(playerName, initialChips);
        this.currentState = GameState.BETTING;
    }

    public void setViewComponents(GamePanel gamePanel, ControlPanel controlPanel) {
        this.gamePanel = gamePanel;
        this.controlPanel = controlPanel;
        updateView();
    }

    public void placeBet(int amount) {
        if (game.getPlayer().canPlaceBet(amount)) {
            game.getPlayer().placeBet(amount);
            startNewRound();
        }
    }

    private void startNewRound() {
        game.startNewRound();
        currentState = GameState.PLAYER_TURN;

        // Verificar BlackJack natural
        if (game.getPlayer().getHand().isBlackjack() ||
                game.getDealer().getHand().isBlackjack()) {
            endRound();
        }

        updateView();
    }

    public void playerHit() {
        if (currentState != GameState.PLAYER_TURN)
            return;

        game.playerHit();

        if (game.getPlayer().getHand().isBust()) {
            endRound();
        }

        updateView();
    }

    public void playerStand() {
        if (currentState != GameState.PLAYER_TURN)
            return;

        currentState = GameState.DEALER_TURN;
        game.playerStand();
        endRound();
    }

    private void endRound() {
        currentState = GameState.ROUND_OVER;
        BlackJackGame.GameResult result = game.determineWinner();

        // Actualizar fichas según resultado
        switch (result) {
            case PLAYER_BLACKJACK:
                game.getPlayer().blackjack();
                break;
            case PLAYER_WINS:
            case DEALER_BUST:
                game.getPlayer().winBet();
                break;
            case DEALER_WINS:
            case PLAYER_BUST:
            case DEALER_BLACKJACK:
                game.getPlayer().loseBet();
                break;
            case PUSH:
                game.getPlayer().push();
                break;
        }

        updateView();
    }

    public void startNewGame() {
        currentState = GameState.BETTING;
        updateView();
    }

    private void updateView() {
        if (gamePanel != null) {
            gamePanel.updateGameState(game, currentState);
        }
        if (controlPanel != null) {
            controlPanel.updateControlState(currentState);
        }
    }

    // Getters
    public GameState getCurrentState() {
        return currentState;
    }

    public BlackJackGame getGame() {
        return game;
    }
}