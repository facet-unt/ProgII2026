/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.ModeloTablaPedidos;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author estudiante
 */
public class ControladorPedidos implements IControladorPedidos{
    private VentanaPedidos ventana;
    private IGestorPedidos gestor;
    private List<Pedido> listaPedidos;
    private ModeloTablaPedidos modelo;

    public ControladorPedidos(Frame ventanaPadre) {
        gestor = GestorPedidos.instanciar();
        ventana = new VentanaPedidos(ventanaPadre, true);
        ventana.asignarControlador(this);
        listaPedidos = gestor.verPedidos();
        modelo = new ModeloTablaPedidos(listaPedidos);
        this.ventana.asignarModeloTablaPedidos(modelo);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
        this.ventana.setResizable(false);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
    
}
