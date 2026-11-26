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
public class Bebida extends Producto {
    private static final long serialVersionUID = 1L;
    private String tamano;
    
    public Bebida(String codigo, String nombre, double precio, String tamano) {
        super(codigo, nombre, precio, Categoria.BEBIDA);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + tamano;
    }
}
