/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;

/**
 *
 * @author ramayo
 */
public class GestorPedidos implements IGestorPedidos {
    private static List<Pedido> listaPedidos = new ArrayList<>();
    private static int cantidadPedidos = 1;

    //<editor-fold defaultstate="collapsed" desc="Patrón Singleton">
    private static GestorPedidos gestor;

    private GestorPedidos() {
    }

    /**
     * Patrón Sigleton.
     * @return Un gestor.
     */
    public static GestorPedidos instanciar() {
        if (gestor == null) {
            gestor = new GestorPedidos();
        }
        return gestor;
    }
    //</editor-fold>

    /**
     * Verifica que el metodo que crea los pedidos reciba valores correctos.
     * @param fecha.
     * @param hora.
     * @param productosDelPedido.
     * @param cliente.
     * @return String con información de si hubo un error o no.
     */
    public String validarPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente) {
        if (fecha == null) {
            return ERROR_FECHA;
        }
        if (hora == null) {
            return ERROR_HORA;
        }
        if (cliente == null) {
            return ERROR_CLIENTE;
        }
        if (productosDelPedido == null || productosDelPedido.isEmpty()) {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        return VALIDACION_EXITO;
    }

    /**
     * Crea un pedido borrador en memoria (con número correlativo, fecha y hora actuales)
     * para ir agregando/modificando productos antes de confirmar su creación.
     * @return Pedido borrador en estado CREADO.
     */
    @Override
    public Pedido crearPedido() {
        return new Pedido(cantidadPedidos, LocalDate.now(), LocalTime.now(), new ArrayList<>(), null);
    }

    /**
     * Crea un nuevo pedido, devolviendo el resultado de la operación.
     * Al crearlo, el pedido se agrega al cliente especificado (con el método agregarPedido() definido en la clase Cliente).
     * @param fecha de creación del pedido.
     * @param hora La hora del pedido.
     * @param productosDelPedido Lista de los productos del pedido.
     * @param cliente Un cliente.
     * @return Una cadena referente al error ocurrido o al exito en la operación.
     */
    @Override
    public String crearPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente) {
        String validacion = validarPedido(fecha, hora, productosDelPedido, cliente);
        if (validacion.equals(VALIDACION_EXITO)) {
            List<ProductoDelPedido> copiaProductos = new ArrayList<>(productosDelPedido);
            Pedido p = new Pedido(cantidadPedidos, fecha, hora, copiaProductos, cliente);
            if (!(listaPedidos.contains(p))) {
                cantidadPedidos++;
                cliente.agregarPedido(p);
                GestorPedidos.listaPedidos.add(p);
                return EXITO;
            } else {
                return PEDIDOS_DUPLICADOS;
            }
        } else {
            return validacion;
        }
    }

    /**
     * Modifica los productos y el estado de un pedido existente.
     * @param pedidoAModificar pedido a modificar.
     * @param productosDelPedido nueva lista de productos del pedido.
     * @param estado nuevo estado del pedido.
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String modificarPedido(Pedido pedidoAModificar, List<ProductoDelPedido> productosDelPedido, Estado estado) {
        if (pedidoAModificar == null || !existeEstePedido(pedidoAModificar)) {
            return PEDIDO_INEXISTENTE;
        }
        if (productosDelPedido == null || productosDelPedido.isEmpty()) {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        if (estado == null) {
            return ERROR_ESTADO;
        }

        pedidoAModificar.verListaProductos().clear();
        pedidoAModificar.verListaProductos().addAll(productosDelPedido);
        pedidoAModificar.asignarEstado(estado);
        return EXITO;
    }

    /**
     * Cambia el estado de un pedido: si está en Estado.CREADO lo pasa a Estado.PROCESANDO;
     * si está en Estado.PROCESANDO lo pasa a Estado.ENTREGADO.
     * @param pedidoAModificar (pedido que se modificará)
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String cambiarEstado(Pedido pedidoAModificar) {
        if (pedidoAModificar != null) {
            if (null == pedidoAModificar.verEstado()) {
                return "Error al cambiar de estado";
            } else {
                switch (pedidoAModificar.verEstado()) {
                    case CREADO -> {
                        pedidoAModificar.asignarEstado(Estado.PROCESANDO);
                        return EXITO;
                    }
                    case PROCESANDO -> {
                        pedidoAModificar.asignarEstado(Estado.ENTREGADO);
                        return EXITO;
                    }
                    default -> {
                        return "Error al cambiar de estado";
                    }
                }
            }
        }
        return PEDIDO_INEXISTENTE;
    }

    /**
     * Devuelve todos los pedidos.
     * @return Lista con pedidos ordenada.
     */
    @Override
    public List<Pedido> verPedidos() {
        Collections.sort(GestorPedidos.listaPedidos);
        return GestorPedidos.listaPedidos;
    }

    /**
     * Devuelve true si hay al menos un pedido con el cliente especificado, false en caso contrario.
     * @param cliente comparar.
     * @return booleano respondiendo la pregunta: ¿Hay pedidos con este cliente?
     */
    @Override
    public boolean hayPedidosConEsteCliente(Cliente cliente) {
        for (Pedido p : listaPedidos) {
            if (p.verCliente().equals(cliente)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve true si hay al menos un pedido con el producto especificado, false en caso contrario.
     * @param producto
     * @return booleano respondiendo la pregunta: ¿Hay pedidos con este producto?
     */
    @Override
    public boolean hayPedidosConEsteProducto(Producto producto) {
        for (Pedido p : listaPedidos) {
            for (ProductoDelPedido pdp : p.verListaProductos()) {
                if (pdp.verProducto().equals(producto)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Devuelve true si existe el pedido especificado, false en caso contrario.
     * @param pedido
     * @return booleano respondiendo la pregunta: ¿Existe este pedido?
     */
    @Override
    public boolean existeEstePedido(Pedido pedido) {
        if (pedido == null) {
            return false;
        }
        return listaPedidos.contains(pedido);
    }

    /**
     * Obtiene el pedido con el número especificado. Si no hay un pedido con ese número, devuelve null.
     * @param numero de pedido.
     * @return pedido buscado o null si no existe.
     */
    @Override
    public Pedido obtenerPedido(Integer numero) {
        if (numero != null) {
            for (Pedido p : listaPedidos) {
                if (p.verNumero() == numero) {
                    return p;
                }
            }
        }
        return null;
    }

    /**
     * Cancela un pedido y lo elimina tanto de la lista del cliente como de la lista del gestor.
     * @param unPedido, pedido a cancelar.
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String cancelarPedido(Pedido unPedido) {
        if (unPedido == null) {
            return PEDIDO_INEXISTENTE;
        }
        if (unPedido.verEstado() == Estado.CREADO) {
            for (Pedido p : listaPedidos) {
                if (p.equals(unPedido)) {
                    if (p.verCliente() != null) {
                        p.verCliente().cancelarPedido(unPedido);
                    }
                    listaPedidos.remove(p);
                    return EXITO;
                }
            }
            return PEDIDO_INEXISTENTE;
        } else {
            return ERROR_CANCELAR;
        }
    }
}
