package principal.controladores;

import interfaces.IControladorPedidos;
import interfaces.IControladorPrincipal;
import interfaces.IControladorProductos;
import interfaces.IControladorUsuarios;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import pedidos.controladores.ControladorPedidos;
import principal.vistas.VentanaPrincipal;
import productos.controladores.ControladorProductos;
import usuarios.controladores.ControladorUsuarios;

public class ControladorPrincipal_Parcial2_2026 implements IControladorPrincipal {
    private VentanaPrincipal ventana;
    
    public ControladorPrincipal_Parcial2_2026() { 
        this.ventana = new VentanaPrincipal();
        this.ventana.asignarControlador(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
        this.ventana.setResizable(false);
        this.ventana.setTitle(TITULO_VENTANA);
    } 

    @Override
    public void btnSalirClic(ActionEvent evt) {
        int opcSalir = JOptionPane.showConfirmDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION);
        
        if (opcSalir == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    @Override
    public void btnUsuariosClic(ActionEvent evt) {
        IControladorUsuarios controlador = new ControladorUsuarios(this.ventana);
    }

    @Override
    public void btnProductosClic(ActionEvent evt) {
        IControladorProductos controlador = new ControladorProductos(this.ventana);
    }

    @Override
    public void btnPedidosClic(ActionEvent evt) {
        IControladorPedidos controlador = new ControladorPedidos(this.ventana);
    }
    
    
    
    public static void main(String[] args) {
        establecerLookAndFeel("Nimbus"); 
        IControladorPrincipal controlador = new ControladorPrincipal_Parcial2_2026();
    }  
    
    /**
     * Asigna el look and feel especificado a la ventana
     * @param laf cadena con el nombre del look and feel
     */
    public static void establecerLookAndFeel(String laf) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if (laf.equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } 
            catch (Exception e2) {
            }
        }
    }
}
