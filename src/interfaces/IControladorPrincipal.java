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
public interface IControladorPrincipal {
     public static final String TITULO_VENTANA = "Bar";
    public static final String MENSAJE_CONFIRMACION = "¿Desea terminar la aplicación?";
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Usuarios
     * @param evt evento
     */                        
    public void btnUsuariosClic(ActionEvent evt); 
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Productos
     * @param evt evento
     */                        
    public void btnProductosClic(ActionEvent evt); 
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Pedidos
     * @param evt evento
     */                        
    public void btnPedidosClic(ActionEvent evt); 
    
    /**
     * Acción a ejecutar cuando se selecciona el botón Cancelar
     * @param evt evento
     */                        
    public void btnSalirClic(ActionEvent evt); 

}
