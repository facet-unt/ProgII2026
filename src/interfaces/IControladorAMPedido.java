/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.awt.event.ActionEvent;

public interface IControladorAMPedido {
    public static final String TITULO_NUEVO = "Nuevo pedido"; 
    public static final String TITULO_MODIFICAR = "Modificar pedido"; 
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Agregar
     * @param evt evento
    */                        
    public void btnAgregarClic(ActionEvent evt);
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Modificar
     * @param evt evento
    */                        
    public void btnModificarClic(ActionEvent evt);
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Quitar
     * @param evt evento
    */                        
    public void btnQuitarClic(ActionEvent evt);
    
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
    
}
