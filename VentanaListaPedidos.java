package vista;

import modelo.Pedido;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class VentanaListaPedidos extends JFrame {
    private JPanel panel1;
    private JTable table1;
    private DefaultTableModel modeloTabla;

    public VentanaListaPedidos(ArrayList<Pedido> lista) {
        setContentPane(panel1);
        setTitle("Lista de Pedidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Configurar JTable (Paso 3)
        String[] columnas = {"ID", "Tipo", "Dirección", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        table1.setModel(modeloTabla);

        // Timer para refrescar la tabla cada segundo y ver el avance de los hilos
        Timer timer = new Timer(1000, e -> refrescarTabla(lista));
        timer.start();

        refrescarTabla(lista);
        pack();
    }

    private void refrescarTabla(ArrayList<Pedido> lista) {
        modeloTabla.setRowCount(0);
        for (Pedido p : lista) {
            Object[] fila = {
                    p.getId(),
                    p.getClass().getSimpleName().replace("Pedido", ""),
                    p.getDireccionEntrega(),
                    p.getEstado()
            };
            modeloTabla.addRow(fila);
        }
    }
}