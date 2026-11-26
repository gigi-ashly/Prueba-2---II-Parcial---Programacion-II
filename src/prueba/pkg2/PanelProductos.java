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
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author gigiw
 */
public class PanelProductos extends JPanel {

    private AdministradorRestaurante sistema;

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtDetalle;

    private JComboBox<String> cmbCategoria;

    private JLabel lblDetalle;

    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;

    public PanelProductos(AdministradorRestaurante sistema) {

        this.sistema = sistema;

        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);

        // Titulo
        JLabel titulo = new JLabel("GESTIÓN DE PRODUCTOS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBackground(Color.WHITE);

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtDetalle = new JTextField();

        cmbCategoria = new JComboBox<>(new String[]{
            "PLATO", "BEBIDA", "POSTRE"
        });

        lblDetalle = new JLabel("Tipo de plato:");

        panelFormulario.add(new JLabel("Código:"));
        panelFormulario.add(txtCodigo);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Precio:"));
        panelFormulario.add(txtPrecio);

        panelFormulario.add(new JLabel("Categoría:"));
        panelFormulario.add(cmbCategoria);

        panelFormulario.add(lblDetalle);
        panelFormulario.add(txtDetalle);

        JButton btnRegistrar = new JButton("Registrar producto");
        JButton btnLimpiar = new JButton("Limpiar campos");

        panelFormulario.add(btnRegistrar);
        panelFormulario.add(btnLimpiar);

        // Cambiar el campo adicional según la categoría
        cmbCategoria.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                actualizarEtiqueta();
            }
        });

        modeloTabla = new DefaultTableModel(
                new String[]{
                    "Código", "Nombre", "Categoría",
                    "Precio", "Detalle"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tablaProductos);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);

        JPanel panelCentral = new JPanel(new BorderLayout(10, 15));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.add(panelSuperior, BorderLayout.NORTH);
        panelCentral.add(scroll, BorderLayout.CENTER);

        add(panelCentral, BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrarProducto());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        actualizarTabla();
    }

    private void actualizarEtiqueta() {

        String categoria = cmbCategoria.getSelectedItem().toString();

        if (categoria.equals("PLATO")) {

            lblDetalle.setText("Tipo de plato:");

        } else if (categoria.equals("BEBIDA")) {

            lblDetalle.setText("Tamaño:");

        } else {

            lblDetalle.setText("Tipo de postre:");
        }
    }

    // Registrar un producto
    private void registrarProducto() {

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String detalle = txtDetalle.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty()
                || precioTexto.isEmpty() || detalle.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Todos los campos son obligatorios."
            );

            return;
        }

        double precio;

        try {

            precio = Double.parseDouble(precioTexto);

            if (precio <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "El precio debe ser mayor que cero."
                );

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un precio válido."
            );

            return;
        }

        String categoria = cmbCategoria.getSelectedItem().toString();

        Producto producto;

        if (categoria.equals("PLATO")) {

            producto = new Plato(
                    codigo, nombre, precio, detalle
            );

        } else if (categoria.equals("BEBIDA")) {

            producto = new Bebida(
                    codigo, nombre, precio, detalle
            );

        } else {

            producto = new Postre(
                    codigo, nombre, precio, detalle
            );
        }

        boolean registrado = sistema.agregarProducto(producto);

        if (registrado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Producto registrado correctamente."
            );

            actualizarTabla();
            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el producto. "
                    + "Verifique que el código no exista."
            );
        }
    }

    // Mostrar los productos en la tabla
    public void actualizarTabla() {

        modeloTabla.setRowCount(0);

        for (Producto p : sistema.getProductos()) {

            String detalle = "";

            if (p instanceof Plato) {

                detalle = ((Plato) p).getTipoPlato();

            } else if (p instanceof Bebida) {

                detalle = ((Bebida) p).getTamano();

            } else if (p instanceof Postre) {

                detalle = ((Postre) p).getTipoPostre();
            }

            modeloTabla.addRow(new Object[]{
                p.getCodigo(),
                p.getNombre(),
                p.getCategoria(),
                p.getPrecio(),
                detalle
            });
        }
    }

    private void limpiarCampos() {

        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtDetalle.setText("");

        cmbCategoria.setSelectedIndex(0);
        txtCodigo.requestFocus();
    }
}

