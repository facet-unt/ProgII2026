/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import productos.modelos.GestorProductos;
import productos.vistas.VentanaProductos;
import productos.modelos.Producto;



/**
 *
 * @author lourdes
 */

public class ControladorProductos implements IControladorProductos {
    private VentanaProductos ventana;
private IGestorProductos gestor;
    

public ControladorProductos(java.awt.Frame parent) {
    this.gestor = GestorProductos.instanciar();
    this.ventana = new VentanaProductos(parent, true, this);
    this.ventana.setLocationRelativeTo(parent);
    this.ventana.setVisible(true);
    this.ventana.mostrarProductos(this.gestor.menu());
}

    @Override
public void btnBuscarClic(ActionEvent evt) {
    String descripcion = ventana.obtenerDescripcionIngresada();

    if (descripcion.isEmpty()) {
        ventana.mostrarProductos(gestor.menu());
    } else {
        ventana.mostrarProductos(gestor.buscarProductos(descripcion));
    }
}

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMProducto(ventana, null);
    ventana.mostrarProductos(gestor.menu());
}
    @Override
public void btnModificarClic(ActionEvent evt) {
    Integer codigo = ventana.obtenerCodigoSeleccionado();

    if (codigo == null) {
        javax.swing.JOptionPane.showMessageDialog(
            ventana, "Seleccione un producto."
        );
        return;
    }

    Producto producto = gestor.obtenerProducto(codigo);
    new ControladorAMProducto(ventana, producto);
    ventana.mostrarProductos(gestor.menu());
}
    @Override
public void btnBorrarClic(ActionEvent evt) {
    Integer codigo = ventana.obtenerCodigoSeleccionado();

    if (codigo == null) {
        javax.swing.JOptionPane.showMessageDialog(
            ventana, "Seleccione un producto."
        );
        return;
    }

    Producto producto = gestor.obtenerProducto(codigo);

    int respuesta = javax.swing.JOptionPane.showConfirmDialog(
        ventana,
        IControladorProductos.MENSAJE_CONFIRMACION,
        "Confirmar eliminación",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
        String mensaje = gestor.borrarProducto(producto);
        javax.swing.JOptionPane.showMessageDialog(ventana, mensaje);
        ventana.mostrarProductos(gestor.menu());
    }
}
    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

   @Override
public void txtDescripcionPresionarEnter(KeyEvent evt) {
    btnBuscarClic(null);
}
    
}

