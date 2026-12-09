 ///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package usuarios.modelos;

import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;

/**
 * Representa a un usuario con el rol de empleado dentro del sistema.
 * <p>
 * Hereda los datos de perfil y credenciales de la clase {@link Usuario} e
 * implementa la consulta de los pedidos
 *
 * @author foxeen
 */
public class Empleado extends Usuario {

    /**
     * Referencia al gestor de pedidos utilizada para consultar todos los
     * pedidos del sistema.
     */
    private final GestorPedidos gestorPedidos = GestorPedidos.instanciar();
    //==================================================
    //             Constructor de Empleado
    //==================================================

    /**
     * Constructor de Empleado
     * <p>
     * Construye un nuevo empleado inicializando sus credenciales y datos
     * personales.
     *
     * @param correo correo electrónico del empleado
     * @param clave contraseña de acceso del empleado
     * @param apellido apellido del empleado
     * @param nombre nombre del empleado
     */
    public Empleado(String correo, String clave, String apellido, String nombre) {
        super(correo, clave, apellido, nombre);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Perfil verPerfil() {
        return Perfil.EMPLEADO;
    }
    //==================================================
    //               Métodos de Empleado
    //==================================================

    /**
     * Devuelve todos los pedidos registrados en el sistema mediante
     * {@link GestorPedidos#verPedidos()}.
     *
     * @return listado completo de {@link Pedido pedidos} del sistema
     */
    @Override
    public List<Pedido> verPedidos() {
        return gestorPedidos.verPedidos();
    }
}
