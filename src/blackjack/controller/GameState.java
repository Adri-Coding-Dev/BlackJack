package blackjack.controller;

public enum GameState {
    INITIAL,
    BETTING,
    PLAYER_TURN,
    DEALER_TURN,
    GAME_OVER,
    ROUND_OVER
}