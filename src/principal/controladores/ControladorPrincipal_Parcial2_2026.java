/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal.controladores;

import interfaces.IControladorPrincipal;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import pedidos.controladores.ControladorPedidos;
import principal.vistas.VentanaPrincipal;
import productos.controladores.ControladorProductos;
import usuarios.controladores.ControladorUsuarios;

/**
 *
 * @author lourdes
 */
public class ControladorPrincipal_Parcial2_2026 implements IControladorPrincipal {

    private VentanaPrincipal ventana;

    public ControladorPrincipal_Parcial2_2026() {
        this.ventana = new VentanaPrincipal(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnSalirClic(ActionEvent evt) {
        int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                "¿Desea salir del programa?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    @Override
    public void btnUsuariosClic(ActionEvent evt) {
        new ControladorUsuarios(this.ventana);
    }

    @Override
    public void btnProductosClic(ActionEvent evt) {
        new ControladorProductos(this.ventana);
    }

    @Override
    public void btnPedidosClic(ActionEvent evt) {
        new ControladorPedidos(this.ventana);
    }

    public static void main(String[] args) {
        establecerLookAndFeel("Nimbus");
        IControladorPrincipal controlador
                = new ControladorPrincipal_Parcial2_2026();
    }

    /**
     * Asigna el look and feel especificado a la ventana.
     *
     * @param laf cadena con el nombre del look and feel
     */
    public static void establecerLookAndFeel(String laf) {
        try {
            for (UIManager.LookAndFeelInfo info
                    : UIManager.getInstalledLookAndFeels()) {
                if (laf.equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e2) {
                // Se mantiene el look and feel predeterminado.
            }
        }
    }
}
