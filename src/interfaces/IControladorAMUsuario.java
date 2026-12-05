/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import java.awt.event.ActionEvent;

/**
 *
 * @author lourdes
 */
public interface IControladorAMUsuario {
    public static final String TITULO_NUEVO = "Nuevo usuario"; 
    public static final String TITULO_MODIFICAR = "Modificar usuario";
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Aceptar
     * @param evt evento
     */                        
    public void btnAceptarClic(ActionEvent evt);

    /**
     * Acción a ejecutar cuando se selecciona el botón Cancelar
     * @param evt evento
     */                        
    public void btnCancelarClic(ActionEvent evt);

    /**
     * Acción a ejecutar cuando se selecciona una opción en el combo de perfiles
     * @param evt evento
     */                            
    public void comboPerfilesSeleccion(ActionEvent evt);    
}

