package usuarios.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arebalo
 */
public class ModeloComboPerfiles extends DefaultComboBoxModel<Perfil>{
    public ModeloComboPerfiles() {
        for (Perfil p : Perfil.values()) {
            this.addElement(p);
        }
    }

    public Perfil obtenerPerfil() {
        return (Perfil) this.getSelectedItem();
    }

    public void seleccionarPerfil(Perfil perfil) {
        this.setSelectedItem(perfil);
    }
}
