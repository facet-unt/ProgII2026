/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import java.awt.event.ActionEvent;
import usuarios.modelos.Cliente;

/**
 *
 * @author Usuario
 */
public class ControladorAMUsuario implements IControladorAMUsuario{

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        /*
        String correo = this.txtCorreo.getText().trim();
        String apellido = this.txtApellido.getText().trim();
        String nombre = this.txtNombre.getText().trim();
        String clave = new String(this.passClave.getPassword());
        Cliente unCliente = new Cliente(correo, clave, apellido, nombre);
        this.clientes.add(unCliente);
        
        System.out.println("Clientes");
        System.out.println("========");
        for(Cliente c : this.clientes) {
            c.mostrar();
            System.out.println();
        }
        */
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
    }
    
    
}
