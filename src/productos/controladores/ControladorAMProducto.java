/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;

/**
 *
 * @author Usuario
 */
public class ControladorAMProducto implements IControladorAMProducto {

    private List<Producto> listaProductos;
    private VentanaAMProducto ventana;
    private IGestorProductos gestor;
    private Producto productoAModificar;

    public ControladorAMProducto(Dialog ventanaPadre, Producto productoAModificar, boolean clicEnAgregar) {
        gestor = GestorProductos.instanciar();
        this.productoAModificar = productoAModificar;
        ventana = new VentanaAMProducto(ventanaPadre, true);
        ventana.asignarControlador(this);
        ventana.asignarNombreVentana(clicEnAgregar);
        if (productoAModificar != null) {
            this.ventana.asignarCodigo(String.valueOf(productoAModificar.verCodigo()));
            this.ventana.asignarDescripcion(productoAModificar.verDescripcion());
            this.ventana.asignarPrecio(String.valueOf(productoAModificar.verPrecio()));
            this.ventana.asignarCategoria(productoAModificar.verCategoria());
            this.ventana.asignarEstado(productoAModificar.verEstado());
            this.ventana.editarCodigo(false);
        }
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }

    public ControladorAMProducto(Dialog ventanaPadre, boolean clicEnAgregar) {
        this(ventanaPadre, null, clicEnAgregar);
    }

    public ControladorAMProducto(Dialog ventanaPadre, Producto productoAModificar) {
        this(ventanaPadre, productoAModificar, false);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Categoria categoria = null;
        Estado estado = null;
        String resultado;
        int codigo = 0;
        float precio;
        String descripcion = ventana.obtenerDescripcion();

        try {
            precio = Float.parseFloat(ventana.obtenerPrecio());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this.ventana, "Precio inválido", this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Categoria c : Categoria.values()) {
            if (c.toString().equals(ventana.obtenerCategoria())) {
                categoria = c;
                break;
            }
        }

        for (Estado e : Estado.values()) {
            if (e.toString().equals(ventana.obtenerEstado())) {
                estado = e;
                break;
            }
        }

        if (productoAModificar == null) {
            try {
                codigo = Integer.parseInt(this.ventana.obtenerCodigo());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this.ventana, "Código inválido", this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        if (productoAModificar == null) {
            resultado = gestor.crearProducto(codigo, descripcion, precio, categoria, estado);
        } else {
            resultado = gestor.modificarProducto(productoAModificar, descripcion, precio, categoria, estado);
        }

        if (resultado.equals(IGestorProductos.EXITO)) {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            this.ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);

        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
