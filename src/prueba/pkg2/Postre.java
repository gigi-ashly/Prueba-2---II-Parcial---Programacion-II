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
public class Postre extends Producto {
    private static final long serialVersionUID = 1L;
    private String tipoPostre;

    public Postre(String codigo, String nombre, double precio, String tipoPostre) {
        super(codigo, nombre, precio, Categoria.POSTRE);
        this.tipoPostre = tipoPostre;
    }

    public String getTipoPostre() {
        return tipoPostre;
    }

    public void setTipoPostre(String tipoPostre) {
        this.tipoPostre = tipoPostre;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + tipoPostre;
    }
}
