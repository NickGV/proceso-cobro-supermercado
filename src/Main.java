import Main.SupermercadoApp;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Redirigir a la aplicación principal
        SwingUtilities.invokeLater(() -> {
            new SupermercadoApp().setVisible(true);
        });
    }
}
