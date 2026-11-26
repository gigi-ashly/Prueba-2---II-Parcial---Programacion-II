/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author gigiw
 */
public class PanelPedidos extends JPanel {

    private AdministradorRestaurante sistema;

    private JComboBox<Producto> cmbProductos;
    private JComboBox<String> cmbModalidad;

    private JTextField txtCantidad;

    private JTable tablaDetalles;
    private DefaultTableModel modeloTabla;

    private JLabel lblTotal;

    private Pedido pedidoActual;

    public PanelPedidos(AdministradorRestaurante sistema) {

        this.sistema = sistema;

        pedidoActual = new Pedido(
                0, ModalidadServicio.CONSUMO_LOCAL
        );

        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);

        JLabel titulo = new JLabel("CREAR PEDIDO");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        JPanel panelSeleccion = new JPanel(new GridLayout(3, 2, 10, 10));
        panelSeleccion.setBackground(Color.WHITE);

        cmbProductos = new JComboBox<>();
        txtCantidad = new JTextField();

        cmbModalidad = new JComboBox<>(new String[]{
            "CONSUMO_LOCAL", "DOMICILIO"
        });

        panelSeleccion.add(new JLabel("Producto:"));
        panelSeleccion.add(cmbProductos);

        panelSeleccion.add(new JLabel("Cantidad:"));
        panelSeleccion.add(txtCantidad);

        panelSeleccion.add(new JLabel("Modalidad:"));
        panelSeleccion.add(cmbModalidad);

        JButton btnAgregar = new JButton("Agregar producto");
        JButton btnEliminar = new JButton("Eliminar producto");
        JButton btnRegistrar = new JButton("Registrar pedido");

        JPanel panelBotones = new JPanel();

        panelBotones.setBackground(Color.WHITE);

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRegistrar);

        modeloTabla = new DefaultTableModel(
                new String[]{
                    "Código", "Producto", "Precio",
                    "Cantidad", "Subtotal"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaDetalles = new JTable(modeloTabla);
        tablaDetalles.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tablaDetalles);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(Color.WHITE);

        panelSuperior.add(panelSeleccion, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);

        lblTotal = new JLabel("TOTAL: L. 0.00");

        lblTotal.setFont(new Font("Arial", Font.BOLD, 22));

        panelInferior.add(lblTotal, BorderLayout.WEST);

        JPanel panelCentro = new JPanel(new BorderLayout(10, 15));
        panelCentro.setBackground(Color.WHITE);

        panelCentro.add(panelSuperior, BorderLayout.NORTH);
        panelCentro.add(scroll, BorderLayout.CENTER);
        panelCentro.add(panelInferior, BorderLayout.SOUTH);

        add(panelCentro, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregarProducto());

        btnEliminar.addActionListener(e -> eliminarProducto());

        btnRegistrar.addActionListener(e -> registrarPedido());

        actualizarProductos();
    }

    public void actualizarProductos() {

        cmbProductos.removeAllItems();

        for (Producto p : sistema.getProductos()) {
            cmbProductos.addItem(p);
        }
    }

    private void agregarProducto() {

        Producto producto =
                (Producto) cmbProductos.getSelectedItem();

        if (producto == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No hay productos disponibles."
            );

            return;
        }

        int cantidad;

        try {

            cantidad = Integer.parseInt(txtCantidad.getText());

            if (cantidad <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "La cantidad debe ser mayor que cero."
                );

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una cantidad válida."
            );

            return;
        }

        ModalidadServicio modalidad =
                ModalidadServicio.valueOf(
                        cmbModalidad.getSelectedItem().toString()
                );

        pedidoActual.setModalidad(modalidad);

        pedidoActual.agregarProducto(producto, cantidad);

        actualizarTabla();

        txtCantidad.setText("");
    }

    private void eliminarProducto() {

        int fila = tablaDetalles.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un producto de la tabla."
            );

            return;
        }

        pedidoActual.eliminarProducto(fila);

        actualizarTabla();
    }

    private void actualizarTabla() {

        modeloTabla.setRowCount(0);

        for (DetallePedido detalle : pedidoActual.getDetalles()) {

            Producto producto = detalle.getProducto();

            modeloTabla.addRow(new Object[]{
                producto.getCodigo(),
                producto.getNombre(),
                producto.getPrecio(),
                detalle.getCantidad(),
                detalle.calcularSubtotal()
            });
        }

        double total = pedidoActual.calcularTotal();

        lblTotal.setText(
                String.format("TOTAL: L. %.2f", total)
        );
    }

    private void registrarPedido() {

        if (pedidoActual.getDetalles().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se puede registrar un pedido vacío."
            );

            return;
        }

        int id = generarId();

        ModalidadServicio modalidad =
                ModalidadServicio.valueOf(
                        cmbModalidad.getSelectedItem().toString()
                );

        Pedido nuevoPedido = new Pedido(id, modalidad);

        for (DetallePedido detalle : pedidoActual.getDetalles()) {

            nuevoPedido.agregarProducto(
                    detalle.getProducto(),
                    detalle.getCantidad()
            );
        }

        boolean registrado = sistema.agregarPedido(nuevoPedido);

        if (registrado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pedido registrado correctamente.\n"
                    + "Número de pedido: " + id
            );

            pedidoActual = new Pedido(
                    0, ModalidadServicio.CONSUMO_LOCAL
            );

            actualizarTabla();

            txtCantidad.setText("");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el pedido."
            );
        }
    }

    private int generarId() {

        int mayor = 0;

        for (Pedido p : sistema.getPedidos()) {

            if (p.getId() > mayor) {
                mayor = p.getId();
            }
        }

        return mayor + 1;
    }
}
