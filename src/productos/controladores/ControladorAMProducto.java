/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloComboCategorias;
import productos.modelos.ModeloComboEstados;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;

/**
 *
 * @author Arebalo
 */
public class ControladorAMProducto implements IControladorAMProducto{
    private VentanaAMProducto ventana;
    private Producto productoAModificar;

    public ControladorAMProducto(Dialog ventanaPadre, Producto productoAModificar) {
        this.productoAModificar = productoAModificar;
        this.ventana = new VentanaAMProducto(ventanaPadre, this);
        this.ventana.verComboCategoria().setModel(new ModeloComboCategorias());
        this.ventana.verComboEstado().setModel(new ModeloComboEstados());

        if (this.productoAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.verTxtCodigo().setText(String.valueOf(productoAModificar.verCodigo()));
            this.ventana.verTxtCodigo().setEnabled(false);

            this.ventana.verTxtDescripcion().setText(productoAModificar.verDescripcion());
            this.ventana.verTxtPrecio().setText(String.valueOf(productoAModificar.verPrecio()));
            this.ventana.verComboCategoria().setSelectedItem(productoAModificar.verCategoria());
            this.ventana.verComboEstado().setSelectedItem(productoAModificar.verEstado());
        }

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        int codigo = 0;
        try {
            codigo = Integer.parseInt(this.ventana.verTxtCodigo().getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this.ventana, IGestorProductos.ERROR_CODIGO, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        float precio = 0;
        try {
            precio = Float.parseFloat(this.ventana.verTxtPrecio().getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this.ventana, IGestorProductos.ERROR_PRECIO, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        String descripcion = this.ventana.verTxtDescripcion().getText();
        Categoria categoria = (Categoria) this.ventana.verComboCategoria().getSelectedItem();
        Estado estado = (Estado) this.ventana.verComboEstado().getSelectedItem();

        IGestorProductos gp = GestorProductos.instanciar();
        String resultado;

        if (this.productoAModificar == null) {
            resultado = gp.crearProducto(codigo, descripcion, precio, categoria, estado);
        } else {
            resultado = gp.modificarProducto(this.productoAModificar, descripcion, precio, categoria, estado);
        }

        if (resultado.equals(IGestorProductos.EXITO)) {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            this.ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
