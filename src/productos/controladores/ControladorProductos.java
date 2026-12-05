/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import static interfaces.IControladorAMProducto.TITULO_NUEVO;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloTablaProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author LUCRECIA
 */
public class ControladorProductos implements IControladorProductos{
    IGestorProductos gp = GestorProductos.instanciar();
    VentanaProductos ventana;
    ModeloTablaProductos tabla = new ModeloTablaProductos(gp);

    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaProductos(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    public void mostrarProductosBuscados(){
        List<Producto> productos;
        String texto = ventana.verTextoDescripcion();
        productos = gp.buscarProductos(texto.trim());
        tabla.ProductosBuscados(productos);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        this.mostrarProductosBuscados();
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMProducto(this.ventana, null);
        tabla.refrescar();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  //fila puede ser null!!! agregar ventana de error
        new ControladorAMProducto(this.ventana, tabla.verProductoPorFila(fila));
        tabla.refrescar();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  //puede ser null!! manejar exepcion o lo q sea
        String resultado = gp.borrarProducto(tabla.verProductoPorFila(fila));
        System.out.println(resultado);
        if (resultado.equals(IGestorUsuarios.EXITO)) {
                this.ventana.dispose();
            } else {
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        this.mostrarProductosBuscados();
    }
    
    
    
}
