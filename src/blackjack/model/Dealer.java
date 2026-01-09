package blackjack.model;

public class Dealer extends Player {
    private boolean hideFirstCard;

    public Dealer() {
        super("Dealer", 0);
        hideFirstCard = true;
    }

    @Override
    public void receiveCard(Card card) {
        super.receiveCard(card);

        // Debug: mostrar información de la carta recibida para verificar imágenes
        System.out.println("Dealer recibe carta: " + card);
        System.out.println("  - Ruta de imagen: " + card.getImagePath());
        System.out.println("  - Valor: " + card.getValue() + ", Es As: " + card.isAce());

        // Solo ocultar la primera carta en el reparto inicial
        if (getHand().getCardCount() == 1) {
            hideFirstCard = true;
        }
    }

    /**
     * Determina si el dealer debe pedir otra carta según las reglas del BlackJack
     * Reglas estándar: dealer pide hasta 17, se planta en 17 suave
     * 
     * @return true si debe pedir carta, false si debe plantarse
     */
    public boolean shouldHit() {
        int score = getHand().calculateScore();

        // Si tiene menos de 17, siempre pide
        if (score < 17) {
            System.out.println("Dealer tiene " + score + " - DEBE PEDIR (menos de 17)");
            return true;
        }

        // Si tiene 17 suave (17 con un As que cuenta como 11), debe pedir
        if (score == 17 && hasSoft17()) {
            System.out.println("Dealer tiene 17 SUAVE - DEBE PEDIR");
            return true;
        }

        // En cualquier otro caso, se planta
        System.out.println("Dealer tiene " + score + " - SE PLANTA");
        return false;
    }

    /**
     * Verifica si el dealer tiene un 17 suave
     * 17 suave es cuando hay un As que todavía cuenta como 11
     * 
     * @return true si es 17 suave, false si es 17 duro
     */
    private boolean hasSoft17() {
        Hand hand = getHand();
        int score = hand.calculateScore();

        // Si no tiene exactamente 17, no es 17 suave
        if (score != 17) {
            return false;
        }

        // Verificar si hay un As en la mano
        boolean hasAce = false;
        for (Card card : hand.getCards()) {
            if (card.isAce()) {
                hasAce = true;
                break;
            }
        }

        if (!hasAce) {
            return false; // No hay As, es 17 duro
        }

        // Verificar si al convertir todos los Ases a 1 la puntuación sería menor que 17
        // Esto indica que al menos un As está contando como 11
        int scoreWithoutSoftAces = 0;
        int aceCount = 0;

        for (Card card : hand.getCards()) {
            if (card.isAce()) {
                aceCount++;
                scoreWithoutSoftAces += 1; // As contando como 1
            } else {
                scoreWithoutSoftAces += card.getValue();
            }
        }

        // Si con todos los Ases como 1 tenemos menos de 17, entonces es 17 suave
        return (scoreWithoutSoftAces < 17);
    }

    /**
     * Revela la primera carta oculta del dealer
     * Se llama cuando el jugador termina su turno
     */
    public void revealFirstCard() {
        System.out.println("Dealer revela su primera carta");
        hideFirstCard = false;

        // Mostrar información de todas las cartas del dealer
        Hand hand = getHand();
        System.out.println("Cartas del dealer:");
        for (int i = 0; i < hand.getCardCount(); i++) {
            Card card = hand.getCards().get(i);
            System.out.println("  Carta " + (i + 1) + ": " + card +
                    " (Valor: " + card.getValue() + ")");
        }
        System.out.println("Puntuación total del dealer: " + hand.calculateScore());
    }

    /**
     * Reinicia la mano del dealer para una nueva ronda
     */
    @Override
    public void clearHand() {
        super.clearHand();
        hideFirstCard = true;
        System.out.println("Mano del dealer reiniciada");
    }

    /**
     * Juega el turno automático del dealer
     * Pide cartas hasta cumplir con las reglas del dealer
     * 
     * @param deck El mazo del que tomar cartas
     */
    public void playTurn(Deck deck) {
        System.out.println("\n=== TURNO DEL DEALER ===");
        revealFirstCard();

        while (shouldHit()) {
            System.out.println("Dealer pide carta...");
            Card newCard = deck.dealCard();
            receiveCard(newCard);

            // Verificar si el dealer se pasó
            if (getHand().isBust()) {
                System.out.println("¡Dealer se ha pasado! Puntuación: " +
                        getHand().calculateScore());
                break;
            }

            try {
                // Pequeña pausa para simular pensamiento del dealer
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("=== FIN TURNO DEALER ===");
        System.out.println("Puntuación final del dealer: " + getHand().calculateScore());
        System.out.println("¿Se pasó?: " + getHand().isBust());
        System.out.println("¿Blackjack?: " + getHand().isBlackjack());
    }

    /**
     * Obtiene una versión de la mano del dealer considerando si la primera carta
     * está oculta
     * Útil para la vista cuando necesita mostrar cartas parcialmente ocultas
     * 
     * @return Lista de cartas visibles del dealer
     */
    public java.util.List<Card> getVisibleCards() {
        java.util.List<Card> visibleCards = new java.util.ArrayList<>();
        java.util.List<Card> allCards = getHand().getCards();

        for (int i = 0; i < allCards.size(); i++) {
            if (i == 0 && hideFirstCard) {
                // Si es la primera carta y está oculta, no la incluimos
                continue;
            }
            visibleCards.add(allCards.get(i));
        }

        return visibleCards;
    }

    /**
     * Calcula la puntuación visible del dealer (sin contar la carta oculta)
     * 
     * @return Puntuación de las cartas visibles
     */
    public int calculateVisibleScore() {
        if (!hideFirstCard || getHand().getCardCount() == 0) {
            return getHand().calculateScore();
        }

        // Calcular puntuación sin la primera carta
        int score = 0;
        int aceCount = 0;
        java.util.List<Card> cards = getHand().getCards();

        for (int i = 1; i < cards.size(); i++) { // Empezar desde la segunda carta
            Card card = cards.get(i);
            score += card.getValue();
            if (card.isAce()) {
                aceCount++;
            }
        }

        // Ajustar Ases si es necesario
        while (score > 21 && aceCount > 0) {
            score -= 10;
            aceCount--;
        }

        return score;
    }

    // Getters y setters
    public boolean isFirstCardHidden() {
        return hideFirstCard;
    }

    public void setFirstCardHidden(boolean hidden) {
        this.hideFirstCard = hidden;
    }

    /**
     * Método para debug: muestra el estado completo del dealer
     */
    public void printStatus() {
        System.out.println("\n=== ESTADO DEL DEALER ===");
        System.out.println("Nombre: " + getName());
        System.out.println("Cartas en mano: " + getHand().getCardCount());
        System.out.println("¿Primera carta oculta?: " + hideFirstCard);
        System.out.println("Puntuación total: " + getHand().calculateScore());
        System.out.println("Puntuación visible: " + calculateVisibleScore());
        System.out.println("¿Blackjack?: " + getHand().isBlackjack());
        System.out.println("¿Se pasó?: " + getHand().isBust());

        if (getHand().getCardCount() > 0) {
            System.out.println("Cartas:");
            for (int i = 0; i < getHand().getCardCount(); i++) {
                Card card = getHand().getCards().get(i);
                String visibility = (i == 0 && hideFirstCard) ? "(OCULTA)" : "(VISIBLE)";
                System.out.println("  " + (i + 1) + ". " + card + " " + visibility);
            }
        }
        System.out.println("=========================\n");
    }
}