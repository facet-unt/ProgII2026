 ///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package usuarios.modelos;

import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;

/**
 *
 * @author estudiante
 */
public class Encargado extends Usuario {

    public Encargado(String correo, String apellido, String nombre, String clave) {
        super(correo, apellido, nombre, clave);
    }

    /**
     * metodo heredado de Usuario Muestra la lista de pedidos realizados En
     * Encargado devuelve una lista vacia
     *
     * @return pedidos un ArrayList vacio
     */
    @Override
    public List<Pedido> verPedidos() {
        return GestorPedidos.instanciar().verPedidos();
    }
}
