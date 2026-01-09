package blackjack.view;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import blackjack.model.*;
import blackjack.controller.GameController;
import blackjack.controller.GameState;

public class GamePanel extends JPanel {
    private GameController controller;
    private BlackJackGame game;
    private GameState currentState;
    private Image cardBackImage;

    public GamePanel() {
        setBackground(new Color(0, 100, 0));
        setLayout(new GridBagLayout());
        loadCardBackImage();
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void loadCardBackImage() {
        try {
            // Carga la imagen del dorso de la carta
            java.net.URL imgUrl = getClass().getResource("../assets/cards/BACK.png");
            if (imgUrl != null) {
                cardBackImage = new ImageIcon(imgUrl).getImage();
            } else {
                // Si no existe, crea un dorso por defecto
                createDefaultCardBack();
            }
        } catch (Exception e) {
            e.printStackTrace();
            createDefaultCardBack();
        }
    }

    private void createDefaultCardBack() {
        // Crea un dorso de carta por defecto
        BufferedImage img = new BufferedImage(100, 140, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(new Color(220, 20, 60));
        g2d.fillRect(0, 0, 100, 140);
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        for (int i = 0; i < 4; i++) {
            g2d.drawOval(20 + i * 15, 30, 20, 20);
            g2d.drawOval(20 + i * 15, 80, 20, 20);
        }
        g2d.dispose();
        cardBackImage = img;
    }

    public void updateGameState(BlackJackGame game, GameState state) {
        this.game = game;
        this.currentState = state;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (game == null)
            return;

        // Dibujar título
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("BLACKJACK RETRO", 300, 30);

        // Dibujar cartas del dealer
        drawDealerHand(g2d);

        // Dibujar cartas del jugador
        drawPlayerHand(g2d);

        // Dibujar estado del juego
        drawGameState(g2d);
    }

    private void drawDealerHand(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString("DEALER", 50, 80);

        Dealer dealer = game.getDealer();
        Hand dealerHand = dealer.getHand();
        int x = 50;
        int y = 100;

        for (int i = 0; i < dealerHand.getCardCount(); i++) {
            if (i == 0 && dealer.isFirstCardHidden() &&
                    currentState == GameState.PLAYER_TURN) {
                // Dibujar dorso de carta
                g2d.drawImage(cardBackImage, x, y, 100, 140, this);
            } else {
                drawCardImage(g2d, dealerHand.getCards().get(i), x, y);
            }
            x += 110;
        }

        // Mostrar puntuación
        if (!dealer.isFirstCardHidden() || currentState != GameState.PLAYER_TURN) {
            g2d.drawString("Puntuación: " + dealerHand.calculateScore(), 50, 250);
        }
    }

    private void drawPlayerHand(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString("JUGADOR", 50, 300);

        Player player = game.getPlayer();
        Hand playerHand = player.getHand();
        int x = 50;
        int y = 320;

        for (Card card : playerHand.getCards()) {
            drawCardImage(g2d, card, x, y);
            x += 110;
        }

        // Mostrar información
        g2d.drawString("Puntuación: " + playerHand.calculateScore(), 50, 470);
        g2d.drawString("Fichas: " + player.getChips(), 50, 500);
        g2d.drawString("Apuesta: " + player.getBet(), 50, 530);
    }

    private void drawCardImage(Graphics2D g2d, Card card, int x, int y) {
        try {
            // Cargar la imagen desde la ruta especificada en la carta
            java.net.URL imgUrl = getClass().getResource(card.getImagePath());

            if (imgUrl != null) {
                ImageIcon cardImage = new ImageIcon(imgUrl);
                // Dibujar la imagen
                g2d.drawImage(cardImage.getImage(), x, y, 100, 140, this);

                // Añadir borde a la carta
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRect(x, y, 100, 140);
            } else {
                // Si no se encuentra la imagen, dibujar carta por defecto
                System.err.println("No se encontró la imagen: " + card.getImagePath());
                drawDefaultCard(g2d, card, x, y);
            }
        } catch (Exception e) {
            e.printStackTrace();
            drawDefaultCard(g2d, card, x, y);
        }
    }

    private void drawDefaultCard(Graphics2D g2d, Card card, int x, int y) {
        // Dibujar carta por defecto cuando no hay imagen
        g2d.setColor(Color.WHITE);
        g2d.fillRoundRect(x, y, 100, 140, 10, 10);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRoundRect(x, y, 100, 140, 10, 10);

        g2d.setFont(new Font("Arial", Font.BOLD, 24));

        // Color según palo
        if (card.getSuit() == Card.Suit.HEARTS || card.getSuit() == Card.Suit.DIAMONDS) {
            g2d.setColor(Color.RED);
        } else {
            g2d.setColor(Color.BLACK);
        }

        g2d.drawString(card.getRank().getDisplay(), x + 10, y + 30);

        // Dibujar símbolo de palo
        String suitSymbol = getSuitSymbol(card.getSuit());
        g2d.drawString(suitSymbol, x + 10, y + 60);
    }

    private String getSuitSymbol(Card.Suit suit) {
        switch (suit) {
            case HEARTS:
                return "♥";
            case DIAMONDS:
                return "♦";
            case CLUBS:
                return "♣";
            case SPADES:
                return "♠";
            default:
                return "";
        }
    }

    private void drawGameState(Graphics2D g2d) {
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));

        String message = "";
        switch (currentState) {
            case BETTING:
                message = "Coloca tu apuesta";
                break;
            case PLAYER_TURN:
                message = "Tu turno - ¿Pedir o Plantarse?";
                break;
            case ROUND_OVER:
                message = "Ronda terminada - Nuevo juego?";
                break;
        }

        g2d.drawString(message, 300, 550);
    }
}