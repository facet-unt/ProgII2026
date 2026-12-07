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
    private List<Pedido> pedidos = new ArrayList<>(); 

    public Cliente(String correo, String clave, String apellido, String nombre) {
        super(correo,clave,apellido,nombre);
    }

    /**
     * Agrega un pedido a la lista de pedidos si este aun no pertenece a ella
     * y lo modifica si ya se encuentra en ella
     * @param pedido
     */
    public void agregarPedido (Pedido pedido){
        if(this.pedidos.isEmpty()){
          pedidos.add(pedido);
          return;
        }
        if(!this.pedidos.contains(pedido)){
            System.out.println("Se ha agregado su pedido.");
            pedidos.add(pedido);
        }else{
            pedidos.set(pedidos.indexOf(pedido), pedido);
            System.out.println("Se ha modificado su pedido.");
        }
    }
    
    /**
     * Elimina un elemento de la lista pedidos
     * @param pedido 
     */
    public void cancelarPedido(Pedido pedido){
        if(pedidos.contains(pedido)){
            pedidos.remove(pedido);
            System.out.println("Se ha cancelado su pedido.");
        }
    }
    //Se redefine el metodo verPedidos de la clase Usuario para que retorne un List de pedidos
    @Override
    public List<Pedido> verPedidos(){
        return pedidos;
    }
    
    @Override
    /**
     * Muestra por pantalla los datos del usuario
     */
    public void mostrar(){
        System.out.println("\tCliente: "+verApellido() +", " +verNombre() );
        System.out.println("\tclave: "+verClave() +" | correo: " +verCorreo()+ "\n");
    }

}
