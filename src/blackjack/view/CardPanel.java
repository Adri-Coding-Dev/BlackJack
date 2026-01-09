package blackjack.view;

import javax.swing.*;
import java.awt.*;
import blackjack.model.Card;

public class CardPanel extends JPanel {
    private Card card;
    private boolean hidden;

    public CardPanel(Card card, boolean hidden) {
        this.card = card;
        this.hidden = hidden;
        setPreferredSize(new Dimension(100, 140));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        if (hidden) {
            drawCardBack(g2d);
        } else if (card != null) {
            drawCard(g2d, card);
        }
    }

    private void drawCard(Graphics2D g2d, Card card) {
        // Implementación similar a GamePanel.drawCard
    }

    private void drawCardBack(Graphics2D g2d) {
        // Implementación similar a GamePanel.drawCardBack
    }
}