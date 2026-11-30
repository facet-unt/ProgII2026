
package interfaces;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;

/**
 * Define el contrato de operaciones para la gestión de los {@link Pedido pedidos}
 * del sistema y centraliza las constantes de mensajes de validación y resultado.
 *
 * @author foxeen
 */
public interface IGestorPedidos {
    
    /**
     * Mensaje devuelto al crear, modificar o cancelar un pedido correctamente.
     */
    public static final String EXITO = "Pedido creado/modificado/cancelado con éxito";
    
    /** Mensaje de error cuando la fecha del pedido es {@code null}. */
    public static final String ERROR_FECHA = "La fecha del pedido es incorrecta";
    
    /** Mensaje de error cuando la hora del pedido es {@code null}. */
    public static final String ERROR_HORA = "La hora del pedido es incorrecta";
    
    /** Mensaje de error cuando el pedido no posee productos asociados. */
    public static final String ERROR_PRODUCTOS_DEL_PEDIDO = "El pedido no tiene productos";
    
    /** Mensaje de error cuando el cliente del pedido es {@code null}. */
    public static final String ERROR_CLIENTE = "El pedido no tiene cliente";
    
    /** Mensaje de error cuando el pedido no posee un estado válido. */
    public static final String ERROR_ESTADO = "El pedido no tiene un estado";
    
    /** Mensaje de error cuando se intenta cancelar un pedido cuyo estado no lo permite. */
    public static final String ERROR_CANCELAR = "No se puede cancelar un pedido en este estado";
    
    /** Mensaje de error cuando ya existe un pedido registrado con el mismo número. */
    public static final String PEDIDOS_DUPLICADOS = "Ya existe un pedido con ese numero";
    
    /** Mensaje de error cuando el pedido especificado no se encuentra registrado. */
    public static final String PEDIDO_INEXISTENTE = "No existe el pedido especificado";
    
    /** Mensaje interno que indica que todos los datos del pedido superaron la validación. */
    public static final String VALIDACION_EXITO = "El pedido tiene los datos correctos";
    
    /**
     * Crea y registra un nuevo {@link Pedido}, asociándolo también al {@link Cliente}
     * correspondiente mediante {@link Cliente#agregarPedido(Pedido)}.
     *
     * @param fecha fecha de emisión del pedido
     * @param hora hora de emisión del pedido
     * @param productosDelPedido listado de {@link ProductoDelPedido} incluidos en el pedido
     * @param cliente {@link Cliente} que realiza el pedido
     * @return mensaje con el resultado de la operación
     */
    public String crearPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente);
    
    /**
     * Avanza el estado de un {@link Pedido} registrado siguiendo el flujo
     * {@link pedidos.modelos.Estado#CREADO} a {@link pedidos.modelos.Estado#PROCESANDO}
     * y de {@link pedidos.modelos.Estado#PROCESANDO} a {@link pedidos.modelos.Estado#ENTREGADO}.
     *
     * @param pedidoAModificar pedido cuyo estado se desea actualizar
     * @return mensaje con el resultado de la operación
     */
    public String cambiarEstado(Pedido pedidoAModificar);
    
    /**
     * Devuelve todos los pedidos registrados ordenados de forma ascendente por número.
     *
     * @return listado completo y ordenado de pedidos
     */
    public List<Pedido> verPedidos();
    
    /**
     * Verifica si existe al menos un {@link Pedido} asociado al {@link Cliente} especificado.
     *
     * @param cliente cliente a consultar
     * @return {@code true} si existe al menos un pedido del cliente; {@code false} en caso contrario
     */
    public boolean hayPedidosConEsteCliente(Cliente cliente);
    
    /**
     * Verifica si existe al menos un {@link Pedido} que incluya al {@link Producto} especificado.
     *
     * @param producto producto a consultar
     * @return {@code true} si existe al menos un pedido con el producto; {@code false} en caso contrario
     */
    public boolean hayPedidosConEsteProducto(Producto producto);
    
    /**
     * Cancela un {@link Pedido} registrado si su estado lo permite, eliminándolo tanto
     * del gestor como del conjunto de pedidos del {@link Cliente} mediante
     * {@link Cliente#cancelarPedido(Pedido)}.
     *
     * @param pedido pedido que se desea cancelar
     * @return mensaje con el resultado de la operación
     */
    public String cancelarPedido(Pedido pedido);
    
    /**
     * Verifica si el {@link Pedido} especificado se encuentra registrado.
     *
     * @param pedido pedido cuya existencia se desea comprobar
     * @return {@code true} si el pedido existe; {@code false} en caso contrario
     */
    public boolean existeEstePedido(Pedido pedido);
    
    /**
     * Obtiene el {@link Pedido} correspondiente al número especificado.
     *
     * @param numero número identificador del pedido buscado
     * @return pedido encontrado, o {@code null} si no existe ninguno con ese número
     */
    public Pedido obtenerPedido(Integer numero);
}
