package blackjack.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import blackjack.controller.GameController;
import blackjack.controller.GameState;

public class ControlPanel extends JPanel {
    private GameController controller;
    private JButton hitButton;
    private JButton standButton;
    private JButton bet10Button;
    private JButton bet50Button;
    private JButton bet100Button;
    private JButton newGameButton;

    public ControlPanel(GameController controller) {
        this.controller = controller;
        setLayout(new FlowLayout());
        setBackground(Color.DARK_GRAY);

        // Crear botones
        hitButton = createStyledButton("PEDIR", Color.GREEN);
        standButton = createStyledButton("PLANTARSE", Color.ORANGE);
        bet10Button = createStyledButton("$10", Color.CYAN);
        bet50Button = createStyledButton("$50", Color.CYAN);
        bet100Button = createStyledButton("$100", Color.CYAN);
        newGameButton = createStyledButton("NUEVO JUEGO", Color.MAGENTA);

        // Añadir listeners
        hitButton.addActionListener(e -> controller.playerHit());
        standButton.addActionListener(e -> controller.playerStand());
        bet10Button.addActionListener(e -> controller.placeBet(10));
        bet50Button.addActionListener(e -> controller.placeBet(50));
        bet100Button.addActionListener(e -> controller.placeBet(100));
        newGameButton.addActionListener(e -> controller.startNewGame());

        // Añadir botones
        add(bet10Button);
        add(bet50Button);
        add(bet100Button);
        add(hitButton);
        add(standButton);
        add(newGameButton);

        // Estado inicial
        updateControlState(GameState.BETTING);
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setPreferredSize(new Dimension(120, 40));
        return button;
    }

    public void updateControlState(GameState state) {
        boolean bettingEnabled = (state == GameState.BETTING);
        boolean playerTurnEnabled = (state == GameState.PLAYER_TURN);
        boolean gameOverEnabled = (state == GameState.ROUND_OVER);

        bet10Button.setEnabled(bettingEnabled);
        bet50Button.setEnabled(bettingEnabled);
        bet100Button.setEnabled(bettingEnabled);
        hitButton.setEnabled(playerTurnEnabled);
        standButton.setEnabled(playerTurnEnabled);
        newGameButton.setEnabled(gameOverEnabled);
    }
}