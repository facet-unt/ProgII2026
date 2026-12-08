/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ModeloComboProductos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Estado;
import productos.modelos.Producto;

/**
 *
 * @author MARYPAZ
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
    private VentanaAMProductoDelPedido ventana;
    private List<ProductoDelPedido> productosDelPedido;
    private ProductoDelPedido itemAModificar;
    private boolean esModificar;

    /**
     * Crea una nueva instancia del controlador para agregar o modificar un producto
     * dentro de un pedido, inicializando la ventana modal y el desplegable de productos
     * disponibles según se trate de un alta o una modificación.
     * @param ventanaPadre la ventana de alta o modificación de pedido que actúa como ventana padre.
     * @param productosDelPedido la lista de productos asociados al pedido en curso.
     * @param itemAModificar el producto del pedido a modificar o null si se va a agregar uno nuevo.
     */
    public ControladorAMProductoDelPedido(VentanaAMPedido ventanaPadre, List<ProductoDelPedido> productosDelPedido, ProductoDelPedido itemAModificar) {
        this.productosDelPedido=productosDelPedido;
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this);
        this.ventana.asignarComboProductos(new ModeloComboProductos());
        this.ventana.setTitle(TITULO_VENTANA);
        
        if (itemAModificar != null) {
            this.esModificar = true;
            this.itemAModificar = itemAModificar;
            this.ventana.llenarVentanaModificar(itemAModificar);
        }else 
            this.esModificar = false;
        
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Producto producto = this.ventana.verProducto();
        if(producto==null){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto.",TITULO_VENTANA,JOptionPane.ERROR_MESSAGE);
        }
        if(producto.verEstado()==Estado.NO_DISPONIBLE){
            JOptionPane.showMessageDialog(this.ventana, "El producto seleccionado no está disponible",TITULO_VENTANA,JOptionPane.ERROR_MESSAGE);
            return;
        }
        int cantidad;
        try{
            cantidad= Integer.parseInt(this.ventana.verCantidad());
            if(cantidad<=0){
                JOptionPane.showMessageDialog(this.ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
                return;
            }
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this.ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!this.esModificar){
            for(ProductoDelPedido item : this.productosDelPedido){
                if(item.verUnProducto().equals(producto)){
                    JOptionPane.showMessageDialog(this.ventana, "El producto ya está agregado en el pedido. Puede modificar su cantidad desde la tabla.", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
        this.productosDelPedido.add(new ProductoDelPedido(producto,cantidad));
        }else{
            int indice = this.productosDelPedido.indexOf(itemAModificar);
            if(indice>=0){
                this.productosDelPedido.set(indice,new ProductoDelPedido(producto,cantidad));
            }
        }
        this.ventana.dispose();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
       this.ventana.dispose();
    }
    
}
