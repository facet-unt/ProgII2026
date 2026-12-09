package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arebalo
 */
public class ModeloComboEstadosPedido extends DefaultComboBoxModel<Estado>{
    public ModeloComboEstadosPedido() {
        for (Estado e : Estado.values()) {
            this.addElement(e);
        }
    }

    public Estado obtenerEstado() {
        return (Estado) this.getSelectedItem();
    }

    public void seleccionarEstado(Estado estado) {
        this.setSelectedItem(estado);
    }
    
}
