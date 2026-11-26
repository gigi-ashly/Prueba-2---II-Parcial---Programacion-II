/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.util.ArrayList;

/**
 *
 * @author gigiw
 */

public class AdministradorRestaurante {
    private ArrayList<Producto> productos;
    private ArrayList<Pedido> pedidos;

    public AdministradorRestaurante() {
        productos = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            return false;
        }

        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(producto.getCodigo())) {
                return false;
            }
        }

        if (producto.getPrecio() <= 0) {
            return false;
        }
        productos.add(producto);
        return true;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProducto(String codigo) {
        Producto producto = buscarProducto(codigo);
        if (producto != null) {
            return productos.remove(producto);
        }
        return false;
    }

    public boolean agregarPedido(Pedido pedido) {
        if (pedido == null || pedido.getDetalles().isEmpty()) {
            return false;
        }
        
        for (Pedido p : pedidos) {
            if (p.getId() == pedido.getId()) {
                return false;
            }
        }
        pedidos.add(pedido);
        return true;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public Pedido buscarPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean actualizarEstado(int id, EstadoPedido estado) {
        Pedido pedido = buscarPedido(id);
        if (pedido != null && estado != null) {
            pedido.setEstado(estado);
            return true;
        }
        return false;
    }
}
