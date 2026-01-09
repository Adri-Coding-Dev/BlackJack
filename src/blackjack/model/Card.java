package blackjack.model;

public class Card {
    public enum Suit {
        HEARTS("H"), DIAMONDS("D"), CLUBS("C"), SPADES("P");

        private final String code;

        Suit(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }
    }

    public enum Rank {
        ACE("As", 11, 1), TWO("2", 2, 2), THREE("3", 3, 3), FOUR("4", 4, 4),
        FIVE("5", 5, 5), SIX("6", 6, 6), SEVEN("7", 7, 7), EIGHT("8", 8, 8),
        NINE("9", 9, 9), TEN("10", 10, 10), JACK("J", 10, 11),
        QUEEN("Q", 10, 12), KING("K", 10, 13);

        private final String display;
        private final int value;
        private final int imageValue;

        Rank(String display, int value, int imageValue) {
            this.display = display;
            this.value = value;
            this.imageValue = imageValue;
        }

        public int getValue() {
            return value;
        }

        public String getDisplay() {
            return display;
        }

        public int getImageValue() {
            return imageValue;
        }
    }

    private final Suit suit;
    private final Rank rank;
    private final String imagePath;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
        // Genera ruta según tu formato: ValorNumerico-Palo(Ingles)
        this.imagePath = String.format("../assets/cards/%d-%s.png",
                rank.getImageValue(), suit.getCode());
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public int getValue() {
        return rank.getValue();
    }

    public String getImagePath() {
        return imagePath;
    }

    public boolean isAce() {
        return rank == Rank.ACE;
    }

    @Override
    public String toString() {
        return rank.getDisplay() + " de " + suit;
    }
}