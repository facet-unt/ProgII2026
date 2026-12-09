package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author luis
 */
public class ModeloComboCategorias extends DefaultComboBoxModel {
    
    public ModeloComboCategorias() {
        for(Categoria c : Categoria.values()) {
            this.addElement(c);
        }
    }
    
    public Categoria obtenerCategoria() {
        return (Categoria)this.getSelectedItem();
    }
    
}
