package blackjack.view;

import javax.swing.*;
import java.awt.*;
import blackjack.controller.GameController;

public class MainFrame extends JFrame {
    private GamePanel gamePanel;
    private ControlPanel controlPanel;
    private ScorePanel scorePanel;
    private GameController controller;

    public MainFrame() {
        setTitle("BlackJack Retro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Verificar recursos antes de iniciar
        checkResources();

        // Crear componentes
        controller = new GameController("Jugador", 1000);
        gamePanel = new GamePanel();
        controlPanel = new ControlPanel(controller);
        scorePanel = new ScorePanel();

        // Configurar controlador
        controller.setViewComponents(gamePanel, controlPanel);
        gamePanel.setController(controller);

        // Añadir componentes
        add(scorePanel, BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void checkResources() {
        System.out.println("=== VERIFICACIÓN DE RECURSOS ===");
        System.out.println("Directorio de trabajo: " +
                new java.io.File(".").getAbsolutePath());

        // Verificar algunas imágenes de ejemplo
        String[] testImages = {
                "../assets/cards/1-C.png", // As de tréboles
                "../assets/cards/10-H.png", // 10 de corazones
                "../assets/cards/13-S.png" // Rey de picas
        };

        for (String imgPath : testImages) {
            java.net.URL url = getClass().getResource(imgPath);
            if (url != null) {
                System.out.println("✓ Encontrado: " + imgPath);
            } else {
                System.out.println("✗ NO encontrado: " + imgPath);
            }
        }
        System.out.println("================================");
    }
}