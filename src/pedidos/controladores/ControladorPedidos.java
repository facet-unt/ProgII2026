/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import static interfaces.IControladorProductos.MENSAJE_CONFIRMACION;
import static interfaces.IControladorProductos.TITULO_VENTANA;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.ModeloTablaPedidos;
import pedidos.vistas.VentanaPedidos;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;

/**
 *
 * @author estudiante
 */
public class ControladorPedidos implements IControladorPedidos {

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

        //Pedido de prueba
        /*
        Cliente cliente = (Cliente) GestorUsuarios.instanciar()
                .verUsuarios().stream()
                .filter(u -> u instanceof Cliente)
                .findFirst()
                .orElse(null);

        Producto producto = GestorProductos.instanciar()
                .menu().get(0);

        List<ProductoDelPedido> productosDelPedido = new ArrayList<>();
        productosDelPedido.add(new ProductoDelPedido(producto, 2));
        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now();
        gestor.crearPedido(fecha, hora, productosDelPedido, cliente);
         */
        this.ventana.setTitle(TITULO_VENTANA);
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
        Pedido pedidoSeleccionado = this.ventana.obtenerPedidoSeleccionado();
        List<Pedido> listaPedidos = gestor.verPedidos();
        if (pedidoSeleccionado == null) {
            System.out.println("Seleccione un producto a eliminar");
            return;
        }
        int opcAceptar = JOptionPane.showConfirmDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION);
        if (opcAceptar == JOptionPane.YES_OPTION) {
            gestor.cancelarPedido(pedidoSeleccionado);
            this.modelo.actualizarTabla(listaPedidos);
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
