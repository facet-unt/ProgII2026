package usuarios.modelos;

import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;

/**
 * Representa a un usuario con el rol de encargado dentro del sistema.
 * <p>
 * Hereda los datos de perfil y credenciales de la clase {@link Usuario} e
 * implementa la consulta de los pedidos
 *
 * @author foxeen
 */
public class Encargado extends Usuario {

    /**
     * Referencia al gestor de pedidos utilizada para consultar todos los
     * pedidos del sistema.
     */
    private final GestorPedidos gestorPedidos = GestorPedidos.instanciar();
    //==================================================
    //             Constructor de Encargado
    //==================================================

    /**
     * Constructor de Encargado
     * <p>
     * Construye un nuevo encargado inicializando sus credenciales y datos
     * personales.
     *
     * @param correo correo electrónico del encargado
     * @param clave contraseña de acceso del encargado
     * @param apellido apellido del encargado
     * @param nombre nombre del encargado
     */
    public Encargado(String correo, String clave, String apellido, String nombre) {
        super(correo, clave, apellido, nombre);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Perfil verPerfil() {
        return Perfil.ENCARGADO;
    }

    //==================================================
    //               Métodos de Encargado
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
