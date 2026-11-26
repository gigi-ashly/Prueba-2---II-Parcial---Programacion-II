/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.FlowLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author gigiw
 */
public class PanelConsultaPedidos extends JPanel {

    private AdministradorRestaurante sistema;

    private JTable tablaPedidos;
    private DefaultTableModel modeloTabla;

    private JComboBox<EstadoPedido> cmbEstado;

    public PanelConsultaPedidos(AdministradorRestaurante sistema) {

        this.sistema = sistema;

        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);

        JLabel titulo = new JLabel("CONSULTA DE PEDIDOS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
                new String[]{
                    "ID", "Fecha", "Modalidad",
                    "Estado", "Total"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaPedidos = new JTable(modeloTabla);
        tablaPedidos.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaPedidos);

        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelInferior.setBackground(Color.WHITE);

        cmbEstado = new JComboBox<>(EstadoPedido.values());

        JButton btnActualizar = new JButton("Actualizar estado");
        JButton btnRefrescar = new JButton("Refrescar tabla");

        panelInferior.add(new JLabel("Nuevo estado:"));
        panelInferior.add(cmbEstado);
        panelInferior.add(btnActualizar);
        panelInferior.add(btnRefrescar);

        add(panelInferior, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> actualizarEstado());

        btnRefrescar.addActionListener(e -> actualizarTabla());

        actualizarTabla();
    }

    public void actualizarTabla() {

        modeloTabla.setRowCount(0);

        for (Pedido p : sistema.getPedidos()) {

            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getFecha(),
                p.getModalidad(),
                p.getEstado(),
                String.format("%.2f", p.calcularTotal())
            });
        }
    }

    private void actualizarEstado() {

        int fila = tablaPedidos.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un pedido."
            );

            return;
        }

        int id = Integer.parseInt(
                modeloTabla.getValueAt(fila, 0).toString()
        );

        EstadoPedido nuevoEstado =
                (EstadoPedido) cmbEstado.getSelectedItem();

        boolean actualizado =
                sistema.actualizarEstado(id, nuevoEstado);

        if (actualizado) {

            actualizarTabla();

            JOptionPane.showMessageDialog(
                    this,
                    "Estado actualizado correctamente."
            );
        }
    }
}

