/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloTablaUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author LUCRECIA
 */
public class ControladorUsuarios implements IControladorUsuarios {
    IGestorUsuarios gu = GestorUsuarios.instanciar();
    VentanaUsuarios ventana;
    ModeloTablaUsuarios tabla = new ModeloTablaUsuarios(gu);

    public ControladorUsuarios(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaUsuarios(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    public void mostrarProductosBuscados(){
        List<Usuario> usuarios;
        String texto = ventana.verTextoDescripcion();
        usuarios = gu.buscarUsuarios(texto.trim());
        tabla.ProductosBuscados(usuarios);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        this.mostrarProductosBuscados();
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMUsuario(this.ventana, null);
        this.tabla.refrescar();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  //fila puede ser null!!! agregar ventana de error
        new ControladorAMUsuario(this.ventana, tabla.verUsuarioPorFila(fila));
        tabla.refrescar();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {  //no funciona jajjaja arreglar
        int fila = ventana.verFilaSeleccionada();
        String resultado = gu.borrarUsuario(tabla.verUsuarioPorFila(fila));
        if(!resultado.equals(IGestorUsuarios.EXITO)){
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            }
            
        tabla.refrescar();
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        this.mostrarProductosBuscados();
    
    }
}
