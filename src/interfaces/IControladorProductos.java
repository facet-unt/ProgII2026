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
public interface IControladorProductos {
    public static final String TITULO_VENTANA = "Productos";
    public static final String MENSAJE_CONFIRMACION = "¿Desea borrar el producto especificado?";

    /**
     * Acción a ejecutar cuando se selecciona el botón Buscar
     * Permite filtrar los productos según lo escrito en el campo de texto txtDescripcion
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
     * Acción a ejecutar cuando se presiona Enter en el campo txtDescripcion
     * Permite filtrar los productos según lo escrito en el campo de texto txtDescripcion cuando se presiona Enter
     * @param evt evento
    */
    public void txtDescripcionPresionarEnter(KeyEvent evt);
    
}
