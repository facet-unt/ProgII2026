/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IGestorPedidos;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;

/**
 *
 * @author 1
 */
public class ControladorAMPedido implements IControladorAMPedido {

    private IGestorPedidos gestor;
    private IGestorUsuarios gu;
    private VentanaAMPedido vista;
    private List<ProductoDelPedido> pdp = new ArrayList<>(); 
    private Pedido pedidoEditado;
    
    
    public ControladorAMPedido(VentanaPedidos ventana) {
        this.gestor = GestorPedidos.instanciar();
        this.gu = GestorUsuarios.instanciar();
        this.vista = new VentanaAMPedido(ventana, this, gestor.getContadorPedidos() + 1);
    }

    public void mostrar(){
        pedidoEditado = null;
        pdp.clear();
        vista.cargarClientes(gu.verClientes());
        vista.setVisible(true);
    }
    
    public void mostrarMod(Pedido p){
        pedidoEditado = p;
        pdp.clear();
        for (ProductoDelPedido l : p.verPedido()) {
            pdp.add(new ProductoDelPedido(l.verProducto(), l.verCantidad()));
            }   
        vista.cargarTabla(pdp);                       
        vista.setVisible(true); 
        vista.modificarPedido(p);
    } 
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        ControladorAMProductoDelPedido controladorAMProductoDelPedido = new ControladorAMProductoDelPedido(vista, pdp);
        controladorAMProductoDelPedido.mostrar();
        vista.cargarTabla(pdp);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ControladorAMProductoDelPedido controladorAMProductoDelPedido = new ControladorAMProductoDelPedido(vista, pdp);
        controladorAMProductoDelPedido.mostrarMod(vista.obtenerProductoDelPedidoSeleccionado());
        vista.cargarTabla(pdp);       
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        ProductoDelPedido p = vista.obtenerProductoDelPedidoSeleccionado();
        if (vista.confirmar("Eliminar el Producto " + p.verProducto() + " ?")){
            pdp.remove(p);
            vista.cargarTabla(pdp);
        }    
        else vista.cargarTabla(pdp);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");
        try {
            LocalDate fecha = LocalDate.parse(vista.obtenerFecha(), FORMATO_FECHA);
            LocalTime hora = LocalTime.parse(vista.obtenerHora(), FORMATO_HORA);
            Cliente c = vista.obtenerCliente();
            Estado e = vista.obtenerEstado();
            String salida;
            if (pedidoEditado == null) {
                salida = gestor.crearPedido(fecha, hora, pdp, c);
            } else {
                salida = gestor.modificarPedido(pedidoEditado, c, pdp , e);
            }
            vista.mostrarMensaje(salida);
            if (salida.equals(IGestorPedidos.EXITO)) {    // la constante que uses
                vista.dispose();
            }
        } catch (DateTimeParseException e) {
            vista.mostrarMensaje("Fecha (dd/MM/aaaa) u hora (HH:mm) inválida");
        } finally {
            vista.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        vista.dispose();
    }
    
}
