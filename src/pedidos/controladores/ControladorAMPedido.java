/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.modelos.ProductoDelPedidoTabla;
import pedidos.vistas.VentanaAMPedidos;
import pedidos.vistas.VentanaPedidos;
import pedidos.modelos.Estado;
import usuarios.modelos.Cliente;

/**
 *
 * @author Usuario
 */
public class ControladorAMPedido implements IControladorAMPedido{
    
    private final VentanaAMPedidos ventana;
    private final IGestorPedidos gestor = GestorPedidos.instanciar();
    private final ProductoDelPedidoTabla modeloTabla = new ProductoDelPedidoTabla();
    private final Pedido pedidoAModificar;
    private final List<ProductoDelPedido> productosDelPedido = new ArrayList<>();
    private final LocalDate fecha = LocalDate.now();
    private final LocalTime hora = LocalTime.now();
    
    public ControladorAMPedido(VentanaPedidos ventanaPadre, Pedido pedidoAModificar) {
        this.pedidoAModificar = pedidoAModificar;
        this.ventana = new VentanaAMPedidos(ventanaPadre, this);
        this.ventana.asignarModelo(this.modeloTabla);

        if (this.pedidoAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
            String fechaStr = fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            String horaStr = hora.format(DateTimeFormatter.ofPattern("HH:mm"));
            this.ventana.cargarDatosNuevos(GestorPedidos.instanciar().verProximoNumero(), fechaStr, horaStr);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            for (ProductoDelPedido pdp : pedidoAModificar.verProductoDelPedido()) {
                this.productosDelPedido.add(new ProductoDelPedido(pdp.verProducto(), pdp.verCantidad()));
            }
            this.ventana.cargarDatosAModificar(pedidoAModificar);
        }

        actualizarTabla();
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
       
     @Override
     public void btnAgregarClic(ActionEvent evt){
         IControladorAMProductoDelPedido controlador = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, null);
         actualizarTabla();
     }
    
     @Override
      public void btnModificarClic(ActionEvent evt){
        ProductoDelPedido seleccionado = ventana.obtenerProductoDelPedido();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(ventana, "No hay ningún producto seleccionado", ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }
        IControladorAMProductoDelPedido c = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, seleccionado);
        actualizarTabla();
      }
      
     @Override
      public void btnQuitarClic(ActionEvent evt){
        
        ProductoDelPedido seleccionado = ventana.obtenerProductoDelPedido();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(ventana, "No hay ningún producto seleccionado", ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(ventana,
                IControladorAMProductoDelPedido.MENSAJE_CONFIRMACION,
                ventana.getTitle(),
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Sí", "No"},
                "No");
        if (opcion == 0) {
            productosDelPedido.remove(seleccionado);
            actualizarTabla();
        }
      }
      
     @Override
      public void btnAceptarClic(ActionEvent evt){
        String resultado;
        if (pedidoAModificar == null) {
            Cliente cliente = ventana.verCliente();
            resultado = gestor.crearPedido(fecha, hora, productosDelPedido, cliente);
        } else {
            Estado estado = ventana.verEstado();
            resultado = gestor.modificarPedido(pedidoAModificar, productosDelPedido, estado);
        }

        if (resultado.equals(IGestorPedidos.EXITO)) {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
        }
      }
      
     @Override
       public void btnCancelarClic(ActionEvent evt){
           ventana.dispose();
       }
       
       private void actualizarTabla() {
        modeloTabla.verProductos(productosDelPedido);
        ventana.habilitarAceptar(!productosDelPedido.isEmpty());
       }
}
