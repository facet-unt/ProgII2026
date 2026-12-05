/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import usuarios.modelos.GestorUsuarios;
import usuarios.vistas.VentanaAMUsuario;

/**
 *
 * @author Usuario
 */
public class ControladorAMUsuario implements IControladorAMUsuario{
    private VentanaAMUsuario ventana;
    private IGestorUsuarios gestorUsuarios;

    public ControladorAMUsuario(Frame ventanaPadre) {
        gestorUsuarios = GestorUsuarios.instanciar();
        this.ventana = new VentanaAMUsuario(ventanaPadre, true);
        this.ventana.asignarControlador(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
        this.ventana.setResizable(false);
    }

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
        this.ventana.dispose();
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
    }
    
    
}
