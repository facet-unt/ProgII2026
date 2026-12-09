package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arebalo
 */
public class ModeloComboEstados extends DefaultComboBoxModel{
    public ModeloComboEstados(){
        for (Estado estado : Estado.values()){
            this.addElement(estado);
        }
    }
    public Estado obtenerEstado(){
        return (Estado) this.getSelectedItem();
    }
    public void seleccionarEstado(Estado estado){
        this.setSelectedItem(estado);
    }
}
