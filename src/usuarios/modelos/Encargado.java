///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package usuarios.modelos;

import interfaces.IGestorPedidos;
import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;



/**
 *
 * @author estudiante
 */
public class Encargado extends Usuario {

    public Encargado(String correo, String clave, String apellido, String nombre) {
        super(correo,clave,apellido,nombre);
    }
    
    //El método verPedidos devuelve todos los pedidos gracias a GestorPedidos.
    @Override
    public List<Pedido> verPedidos(){
        IGestorPedidos gp= GestorPedidos.instanciar();
        return gp.verPedidos();
    }

    @Override
    /**
     * Muestra por pantalla los datos del usuario
     */
    public void mostrar(){
        System.out.println("\tEncargado: "+verApellido() +", " +verNombre() );
        System.out.println("\tclave: "+verClave() +" | correo: " +verCorreo()+ "\n" );
    }

    
}
