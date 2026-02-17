package main;

import vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Iniciamos la aplicación con la Ventana Principal
            new VentanaPrincipal().setVisible(true);
        });
    }
}