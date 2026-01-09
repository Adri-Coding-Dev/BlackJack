package blackjack.view;

import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {
    private JLabel chipsLabel;
    private JLabel betLabel;
    private JLabel winsLabel;
    private JLabel lossesLabel;

    private int wins = 0;
    private int losses = 0;

    public ScorePanel() {
        setLayout(new GridLayout(1, 4));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createLineBorder(Color.YELLOW, 2));

        chipsLabel = createLabel("Fichas: 1000", Color.GREEN);
        betLabel = createLabel("Apuesta: 0", Color.YELLOW);
        winsLabel = createLabel("Victorias: 0", Color.CYAN);
        lossesLabel = createLabel("Derrotas: 0", Color.RED);

        add(chipsLabel);
        add(betLabel);
        add(winsLabel);
        add(lossesLabel);
    }

    private JLabel createLabel(String text, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(color);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        return label;
    }

    public void updateStats(int chips, int bet, boolean won) {
        if (won)
            wins++;
        else
            losses++;

        chipsLabel.setText("Fichas: " + chips);
        betLabel.setText("Apuesta: " + bet);
        winsLabel.setText("Victorias: " + wins);
        lossesLabel.setText("Derrotas: " + losses);
    }
}