/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author gigiw
 */

public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private LocalDate fecha;
    private ArrayList<DetallePedido> detalles;
    private ModalidadServicio modalidad;
    private EstadoPedido estado;

    public Pedido(int id, ModalidadServicio modalidad) {
        this.id = id;
        this.fecha = LocalDate.now();
        this.modalidad = modalidad;
        this.estado = EstadoPedido.PENDIENTE;
        detalles = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public ModalidadServicio getModalidad() {
        return modalidad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void setModalidad(ModalidadServicio modalidad) {
    this.modalidad = modalidad;
}
    public void agregarProducto(Producto producto, int cantidad) {
        DetallePedido detalle = new DetallePedido(producto, cantidad);
        detalles.add(detalle);
    }

    public void eliminarProducto(int posicion) {
        if (posicion >= 0 && posicion < detalles.size()) {
            detalles.remove(posicion);
        }
    }

    public double calcularTotal() {
        return calcularTotal(0);
    }

    private double calcularTotal(int posicion) {
        if (posicion >= detalles.size()) {
            return 0;
        }
        DetallePedido detalle = detalles.get(posicion);
        double subtotal = detalle.calcularSubtotal();
        return subtotal + calcularTotal(posicion + 1);
    }
}
