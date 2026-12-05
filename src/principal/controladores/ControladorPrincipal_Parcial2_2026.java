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
 * Controlador principal de la aplicación que gestiona la {@link VentanaPrincipal}
 * y coordina el acceso a los módulos de Usuarios, Productos y Pedidos.
 *
 * @author foxeen

*/
public class ControladorPrincipal_Parcial2_2026 implements IControladorPrincipal {
    private VentanaPrincipal ventana;
    
    /**
     * Crea e inicializa la {@link VentanaPrincipal}, la centra en pantalla y la
     * muestra.
     */
    public ControladorPrincipal_Parcial2_2026() { 
        this.ventana = new VentanaPrincipal(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    } 

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnSalirClic(ActionEvent evt) {
        int opcion = JOptionPane.showConfirmDialog(this.ventana,
        MENSAJE_CONFIRMACION,
        TITULO_VENTANA,
        JOptionPane.YES_NO_OPTION
        );
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnUsuariosClic(ActionEvent evt) {
        new ControladorUsuarios(this.ventana);   

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnProductosClic(ActionEvent evt) {
        new ControladorProductos(this.ventana);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnPedidosClic(ActionEvent evt) {
        new ControladorPedidos(this.ventana);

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
