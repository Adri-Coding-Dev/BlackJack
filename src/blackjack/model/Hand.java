package blackjack.model;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private List<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }

    public int calculateScore() {
        int score = 0;
        int aceCount = 0;

        for (Card card : cards) {
            score += card.getValue();
            if (card.isAce()) {
                aceCount++;
            }
        }

        // Ajustar Ases si es necesario
        while (score > 21 && aceCount > 0) {
            score -= 10; // Cambiar As de 11 a 1
            aceCount--;
        }

        return score;
    }

    public boolean isBust() {
        return calculateScore() > 21;
    }

    public boolean isBlackjack() {
        return cards.size() == 2 && calculateScore() == 21;
    }

    public boolean canSplit() {
        return cards.size() == 2 &&
                cards.get(0).getValue() == cards.get(1).getValue();
    }

    public void clear() {
        cards.clear();
    }

    public int getCardCount() {
        return cards.size();
    }
}