/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaPedidos;
import principal.vistas.VentanaPrincipal;

/**
 *
 * @author 1
 */
public class ControladorPedidos implements IControladorPedidos {

    private IGestorPedidos gestor;
    private VentanaPedidos vista;
    
    public ControladorPedidos(VentanaPrincipal ventana) {
        this.gestor = GestorPedidos.instanciar();
        this.vista = new VentanaPedidos(ventana, this);
    }

    public void mostrar(){
        vista.cargarTabla(gestor.verPedidos());
        vista.setVisible(true);
    }
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        ControladorAMPedido contAMPedido = new ControladorAMPedido(vista);
        contAMPedido.mostrar();
        vista.cargarTabla(gestor.verPedidos());

    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ControladorAMPedido controlAMPedido = new ControladorAMPedido(vista);
        Pedido p = vista.obtenerPedidoSeleccionado();
        if (p == null) vista.mostrarMensaje("Seleccionar un pedido");
        controlAMPedido.mostrarMod(gestor.obtenerPedido(p.verNumero()));
        vista.cargarTabla(gestor.verPedidos());
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        Pedido p = vista.obtenerPedidoSeleccionado();
        if (vista.confirmar("Eliminar el producto " + p.verNumero() + " ?")){
            gestor.cancelarPedido(gestor.obtenerPedido(p.verNumero()));
            vista.cargarTabla(gestor.verPedidos());
        }    
        else vista.cargarTabla(gestor.verPedidos());
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        vista.dispose();
    }
    
}
