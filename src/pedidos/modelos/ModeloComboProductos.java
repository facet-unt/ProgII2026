package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.modelos.Estado;

/**
 *
 * @author Arebalo
 */
public class ModeloComboProductos extends DefaultComboBoxModel<Producto> {
    public ModeloComboProductos() {
        for (Producto p : GestorProductos.instanciar().menu()) {
            if (p.verEstado() == Estado.DISPONIBLE) {
                this.addElement(p);
            }
        }
    }

    public Producto obtenerProducto() {
        return (Producto) this.getSelectedItem();
    }

    public void seleccionarProducto(Producto producto) {
        this.setSelectedItem(producto);
    }
    
}
