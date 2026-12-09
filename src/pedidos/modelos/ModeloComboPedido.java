/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorUsuarios;
import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

/**
 * Modelo de combo que carga los {@link usuarios.modelos.Cliente clientes}
 * registrados para seleccionar el solicitante de un pedido.
 *
 * @author tinytuber2
 */
public class ModeloComboPedido extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando todos los {@link Cliente clientes}
     * registrados en el gestor de usuarios.
     */
    public ModeloComboPedido() {
        IGestorUsuarios gu = GestorUsuarios.instanciar();
        for (Usuario u : gu.verUsuarios()) {
            if (u instanceof Cliente) {
                this.addElement((Cliente) u);
            }
        }
    }

    /**
     * Devuelve el {@link Cliente} seleccionado actualmente en el combo.
     *
     * @return cliente seleccionado
     */
    public Cliente obtenerCliente() {
        return (Cliente) this.getSelectedItem();
    }

}
