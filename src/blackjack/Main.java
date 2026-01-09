package blackjack;

import blackjack.view.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Establecer Look and Feel
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());

                // Crear y mostrar la ventana principal
                new MainFrame();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}