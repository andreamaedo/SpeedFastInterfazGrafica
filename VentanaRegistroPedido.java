package vista;

import modelo.*;
import javax.swing.*;
import java.util.ArrayList;

public class VentanaRegistroPedido extends JFrame {
    private JPanel panel1;
    private JTextField txtId;        // Antes textField1
    private JTextField txtDireccion; // Antes textField2
    private JComboBox<String> comboTipo;
    private JButton btnGuardar;

    public VentanaRegistroPedido(ArrayList<Pedido> lista) {
        setContentPane(panel1);
        setTitle("Registrar Pedido - SpeedFast");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        comboTipo.addItem("Comida");
        comboTipo.addItem("Encomienda");
        comboTipo.addItem("Express");

        btnGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String dir = txtDireccion.getText();
                String tipo = (String) comboTipo.getSelectedItem();

                Pedido nuevo;
                if ("Comida".equals(tipo)) nuevo = new PedidoComida(id, dir);
                else if ("Encomienda".equals(tipo)) nuevo = new PedidoEncomienda(id, dir);
                else nuevo = new PedidoExpress(id, dir);

                lista.add(nuevo);
                JOptionPane.showMessageDialog(this, "Pedido registrado con éxito");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El ID debe ser numérico");
            }
        });

        pack();
        setLocationRelativeTo(null);
    }
}