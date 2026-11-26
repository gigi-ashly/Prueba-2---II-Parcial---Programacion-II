/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba.pkg2;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author gigiw
 */
public class ManejoArchivos {
    public static boolean guardarDatos(AdministradorRestaurante sistema) {
        try {
            ObjectOutputStream salidaProductos = new ObjectOutputStream(new FileOutputStream("productos.dat"));
            salidaProductos.writeObject(sistema.getProductos());
            salidaProductos.close();

            ObjectOutputStream salidaPedidos = new ObjectOutputStream(new FileOutputStream("pedidos.dat"));

            salidaPedidos.writeObject(sistema.getPedidos());
            salidaPedidos.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar los datos: " + e.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static boolean cargarDatos(AdministradorRestaurante sistema) {
        try {
            ObjectInputStream entradaProductos = new ObjectInputStream(new FileInputStream("productos.dat"));
            ArrayList<Producto> productos = (ArrayList<Producto>) entradaProductos.readObject();
            entradaProductos.close();

            ObjectInputStream entradaPedidos = new ObjectInputStream(new FileInputStream("pedidos.dat"));

            ArrayList<Pedido> pedidos = (ArrayList<Pedido>) entradaPedidos.readObject();
            entradaPedidos.close();

            sistema.getProductos().clear();
            sistema.getProductos().addAll(productos);

            sistema.getPedidos().clear();
            sistema.getPedidos().addAll(pedidos);

            return true;

        } catch (IOException e) {
            System.out.println("Error al leer los archivos: " + e.getMessage());
            return false;
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró una clase: " + e.getMessage());
            return false;
        }
    }
}

