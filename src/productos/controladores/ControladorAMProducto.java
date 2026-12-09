/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;
import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
/**
 *
 * @author lourdes
 */
public class ControladorAMProducto implements IControladorAMProducto {

    private VentanaAMProducto ventana;
    private IGestorProductos gestor;
    private Producto producto;

    public ControladorAMProducto(java.awt.Dialog parent, Producto producto) {
        this.gestor = GestorProductos.instanciar();
        this.producto = producto;

        this.ventana = new VentanaAMProducto(parent, this);

        if (producto == null) {
    ventana.setTitle(IControladorAMProducto.TITULO_NUEVO);
} else {
    ventana.setTitle(IControladorAMProducto.TITULO_MODIFICAR);
    ventana.cargarProducto(producto);
}

        ventana.setLocationRelativeTo(parent);
        ventana.setVisible(true);
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
public void btnAceptarClic(ActionEvent evt) {
    String mensaje;

    if (producto == null) {
        mensaje = gestor.crearProducto(
            ventana.obtenerCodigo(),
            ventana.obtenerDescripcion(),
            ventana.obtenerPrecio(),
            ventana.obtenerCategoria(),
            ventana.obtenerEstado()
        );
    } else {
        mensaje = gestor.modificarProducto(
            producto,
            ventana.obtenerCodigo(),
            ventana.obtenerDescripcion(),
            ventana.obtenerPrecio(),
            ventana.obtenerCategoria(),
            ventana.obtenerEstado()
        );
    }

    javax.swing.JOptionPane.showMessageDialog(ventana, mensaje);

    if (mensaje.equals(IGestorProductos.EXITO)) {
        ventana.dispose();
    }
}
    }
