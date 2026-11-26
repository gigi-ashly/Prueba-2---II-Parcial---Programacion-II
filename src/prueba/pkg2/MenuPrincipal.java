/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

/**
 *
 * @author gigiw
 */

public class MenuPrincipal extends JFrame {
    private AdministradorRestaurante sistema;
    private JPanel panelContenido;
    private CardLayout cardLayout;
    private PanelConsultaPedidos panelConsulta;
private PanelPedidos panelPedidos;
    public MenuPrincipal() {
        sistema = new AdministradorRestaurante();
        ManejoArchivos.cargarDatos(sistema);

        setTitle("Sistema de Gestión de Restaurante");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(new Color(35, 45, 65));
        panelMenu.setPreferredSize(new Dimension(220, 600));
        panelMenu.setLayout(new java.awt.GridLayout(8, 1, 5, 5));

        JLabel titulo = new JLabel(" RESTAURANTE");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 19));

        panelMenu.add(titulo);

        JButton btnInicio = crearBoton("Inicio");
        JButton btnProductos = crearBoton("Productos");
        JButton btnPedidos = crearBoton("Crear pedido");
        JButton btnConsulta = crearBoton("Consultar pedidos");
        JButton btnGuardar = crearBoton("Guardar información");

        panelMenu.add(btnInicio);
        panelMenu.add(btnProductos);
        panelMenu.add(btnPedidos);
        panelMenu.add(btnConsulta);
        panelMenu.add(btnGuardar);

        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);

        panelContenido.add(crearPanelInicio(), "inicio");

        panelContenido.add(
        new PanelProductos(sistema),
        "productos"
);

        panelPedidos = new PanelPedidos(sistema);

panelContenido.add(
        panelPedidos,
        "pedidos"
);

        panelConsulta = new PanelConsultaPedidos(sistema);

panelContenido.add(
        panelConsulta,
        "consulta"
);
JButton btnRecuperar = crearBoton("Recuperar información");
panelMenu.add(btnRecuperar);
        btnInicio.addActionListener(e ->
                cardLayout.show(panelContenido, "inicio")
        );

        btnProductos.addActionListener(e ->
                cardLayout.show(panelContenido, "productos")
        );

       btnPedidos.addActionListener(e -> {

    panelPedidos.actualizarProductos();

    cardLayout.show(panelContenido, "pedidos");

});

   btnConsulta.addActionListener(e -> {

    panelConsulta.actualizarTabla();

    cardLayout.show(panelContenido, "consulta");

});

        btnGuardar.addActionListener(e -> guardarInformacion());

        panelPrincipal.add(panelMenu, BorderLayout.WEST);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

        boton.setBackground(new Color(55, 70, 95));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setFocusPainted(false);

        return boton;
    }

    private JPanel crearPanelInicio() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel(
                "Bienvenido al Sistema de Restaurante",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel descripcion = new JLabel(
                "Administra productos, pedidos y ventas.",
                SwingConstants.CENTER
        );

        descripcion.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel centro = new JPanel(new java.awt.GridLayout(2, 1));
        centro.setBackground(Color.WHITE);

        centro.add(titulo);
        centro.add(descripcion);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelTemporal(String tituloTexto) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel(
                tituloTexto,
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(titulo, BorderLayout.CENTER);

        return panel;
    }

    private void guardarInformacion() {

        boolean guardado = ManejoArchivos.guardarDatos(sistema);

        if (guardado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Información guardada correctamente."
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar la información."
            );
        }
    }

    public AdministradorRestaurante getSistema() {
        return sistema;
    }
}
