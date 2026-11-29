/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;

/**
 *
 * @author Peralta
 */
public class Encargado extends Usuario {
    //====================================================================================
    //                            Constructor Encargado
    //==================================================================================== 

    public Encargado(String correo, String clave, String apellido, String nombre) {
        super(correo, clave, apellido, nombre);
    }
    //====================================================================================
    //                            Metodos Encargado
    //==================================================================================== 
    @Override
    public List<Pedido> verPedidos(){
        return GestorPedidos.instanciar().verPedidos();
    }

    @Override
    public void mostrar() {
        System.out.println("Datos del encargado");
        super.mostrar();
    }
}
    
   
    
