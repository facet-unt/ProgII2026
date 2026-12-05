/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
/**
 *
 * @author lourdes
 */
public interface IControladorUsuarios {
     public static final String TITULO_VENTANA = "Usuarios";
    public static final String MENSAJE_CONFIRMACION = "¿Desea borrar el usuario especificado?";

    /**
     * Acción a ejecutar cuando se selecciona el botón Buscar
     * Permite filtrar los usuarios según lo escrito en el campo de texto txtApellido
     * @param evt evento
    */                        
    public void btnBuscarClic(ActionEvent evt);
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Nuevo
     * @param evt evento
    */                        
    public void btnNuevoClic(ActionEvent evt);
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Modificar
     * @param evt evento
     */                        
    public void btnModificarClic(ActionEvent evt);
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Borrar
     * @param evt evento
     */                        
    public void btnBorrarClic(ActionEvent evt);
        
    /**
     * Acción a ejecutar cuando se selecciona el botón Volver
     * @param evt evento
    */                        
    public void btnVolverClic(ActionEvent evt);
            
    /**
     * Acción a ejecutar cuando se presiona Enter en el campo txtApellido
     * Permite filtrar los usuarios según lo escrito en el campo de texto txtApellido cuando se presiona Enter
     * @param evt evento
    */
    public void txtApellidoPresionarEnter(KeyEvent evt);
    
}


