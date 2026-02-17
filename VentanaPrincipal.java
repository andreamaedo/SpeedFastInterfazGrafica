package vista;

import modelo.Pedido;
import modelo.Repartidor;
import modelo.ZonaDeCarga;
import javax.swing.*;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {
    private JPanel panel1;
    private JButton btnregistrarPedido;
    private JButton btnlistarPedidos;
    private JButton btniniciarEntrega;

    private ArrayList<Pedido> listaPedidos;

    public VentanaPrincipal() {
        this.listaPedidos = new ArrayList<>();

        // Vincula el diseño
        setContentPane(panel1);
        setTitle("SpeedFast - Gestión de Entregas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Eventos para abrir las otras ventanas
        btnregistrarPedido.addActionListener(e -> {
            new VentanaRegistroPedido(listaPedidos).setVisible(true);
        });

        btnlistarPedidos.addActionListener(e -> {
            new VentanaListaPedidos(listaPedidos).setVisible(true);
        });

        btniniciarEntrega.addActionListener(e -> {
            if (listaPedidos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay pedidos registrados.");
                return;
            }
            iniciarEntregas();
        });

        pack();
        setLocationRelativeTo(null); // Centrar
    }

    private void iniciarEntregas() {
        ZonaDeCarga zona = new ZonaDeCarga();
        for (Pedido p : listaPedidos) {
            zona.agregarPedido(p);
        }

        // Hilos de repartidores
        Thread r1 = new Thread(new Repartidor("Carlos", zona));
        Thread r2 = new Thread(new Repartidor("Elena", zona));
        r1.start();
        r2.start();

        JOptionPane.showMessageDialog(this, "Entregas iniciadas con éxito.");
    }
}