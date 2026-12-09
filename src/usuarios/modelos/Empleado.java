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
public class Empleado extends Usuario {

    public Empleado(String correo, String apellido, String nombre, String clave) {
        super(correo, apellido, nombre, clave);
    }

    /**
     * metodo heredado de Usuario Muestra la lista de pedidos realizados En
     * Empleado devuelve una lista vacia
     *
     * @return GestorPedidos.instanciar().verPedidos()
     */
    @Override
    public List<Pedido> verPedidos() {
        return GestorPedidos.instanciar().verPedidos();
    }
}
