/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;

/**
 *
 * @author gigiw
 */
public class Plato extends Producto {
    private static final long serialVersionUID = 1L;
    private String tipoPlato;

    public Plato(String codigo, String nombre, double precio, String tipoPlato) {
        super(codigo, nombre, precio, Categoria.PLATO);
        this.tipoPlato = tipoPlato;
    }

    public String getTipoPlato() {
        return tipoPlato;
    }

    public void setTipoPlato(String tipoPlato) {
        this.tipoPlato = tipoPlato;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + tipoPlato;
    }
}