///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package usuarios.modelos;

import java.util.ArrayList;
import java.util.List;
import pedidos.modelos.Pedido;

/**
 *
 * @author estudiante
 */
public class Cliente extends Usuario {
    
    //Relacion:Un cliente tiene muchos pedidos:
    private List<Pedido> listaPedidos;

    /**
     * Constructor Cliente.
     * @param correo
     * @param clave
     * @param apellido
     * @param nombre 
     */
    public Cliente(String correo, String clave, String apellido, String nombre) {
        super(correo, clave, apellido, nombre);
        this.listaPedidos = new ArrayList<>();
    }  

    /**
     * Asigna los pedidos que le llegan a un objeto de clase Cliente.
     * @param pedidos 
     */
    public void asignarPedidos(List<Pedido> pedidos) {
        this.listaPedidos = pedidos;
    }

    /**
     * Agrega un nuevo pedido a un cliente, y si ya existe lo reemplaza.
     * @param pedido 
     */
    public void agregarPedido(Pedido pedido) {
        if (this.listaPedidos.contains(pedido)) {
            int indice = this.listaPedidos.indexOf(pedido);
            this.listaPedidos.set(indice, pedido);
        } else {
            this.listaPedidos.add(pedido);
        }
    }

    /**
     * Elimina un pedido de un cliente.
     * @param pedido 
     */
    public void cancelarPedido(Pedido pedido) {
        if (listaPedidos.contains(pedido)){
            listaPedidos.remove(pedido);
            System.out.println("Pedido cancelado con exito");
        }
    }

    /**
     * Muestra los pedidos de este cliente.
     * @return ArrayList
     */
    @Override
    public List<Pedido> verPedidos() {
        return this.listaPedidos;
    }    
}
