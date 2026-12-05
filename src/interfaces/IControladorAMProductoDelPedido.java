/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.awt.event.ActionEvent;

public interface IControladorAMProductoDelPedido {
    public static final String TITULO_VENTANA = "Productos";
    public static final String MENSAJE_CONFIRMACION = "¿Desea borrar el producto del pedido?";
    public static final String ERROR_CANTIDAD = "La cantidad especificada es incorrecta";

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
