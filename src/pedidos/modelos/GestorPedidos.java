/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;

/**
 * Gestiona la creación, actualización de estado, cancelación y consulta de los
 * {@link Pedido pedidos} del sistema.
 * <p>
 * Implementa {@link IGestorPedidos} aplicando el patrón Singleton y asigna
 * automáticamente un número incremental a cada pedido creado.
 *
 * @author foxeen
 */
public class GestorPedidos implements IGestorPedidos {

    /**
     * Lista en memoria que almacena los pedidos registrados.
     */
    private static final List<Pedido> pedidos = new ArrayList<>();

    /**
     * Contador incremental utilizado para asignar el número único de cada
     * pedido.
     */
    private static int cantidadDePedidos = 0;

    /**
     * Comparador que ordena pedidos de forma ascendente según su número
     * identificador.
     */
    private final Comparator<Pedido> comparadorNumAsc = Comparator.comparing(Pedido::verNumero);

    //=====================
    //      Singleton
    //=====================
    /**
     * Instancia única de {@link GestorPedidos} creada de forma anticipada.
     */
    private static final GestorPedidos instancia = new GestorPedidos();

    /**
     * Inicializa la instancia única del gestor de pedidos.
     */
    private GestorPedidos() {
    }

    /**
     * Obtiene la instancia única de {@link GestorPedidos}.
     *
     * @return instancia única del gestor de pedidos
     */
    public static GestorPedidos instanciar() {
        return instancia;
    }

    //=================
    //      Metodos
    //=================
    /**
     * Valida los datos obligatorios para registrar un nuevo {@link Pedido}.
     *
     * @param fecha fecha del pedido, no {@code null}
     * @param hora hora del pedido, no {@code null}
     * @param productosDelPedido listado de {@link ProductoDelPedido}, no
     * {@code null} ni vacío
     * @param cliente {@link Cliente} solicitante, no {@code null}
     * @return {@link #VALIDACION_EXITO} si todos los datos son válidos, o la
     * constante de error correspondiente
     */
    private String corroborarDatos(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente) {
        if (fecha == null) {
            return ERROR_FECHA;
        }
        if (hora == null) {
            return ERROR_HORA;
        }
        if (productosDelPedido == null || productosDelPedido.isEmpty()) {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        if (cliente == null) {
            return ERROR_CLIENTE;
        }

        return VALIDACION_EXITO;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String crearPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente) {
        String proceso = corroborarDatos(fecha, hora, productosDelPedido, cliente);

        if (proceso.equals(VALIDACION_EXITO)) {
            LocalDateTime fechaYHora = LocalDateTime.of(fecha, hora);
            cantidadDePedidos++;
            Pedido p = new Pedido(cantidadDePedidos, fechaYHora, productosDelPedido, cliente);
            GestorPedidos.pedidos.add(p);
            cliente.agregarPedido(p);
            return EXITO;
        }
        return proceso;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String cambiarEstado(Pedido pedidoAModificar) {
        if (pedidoAModificar == null || !pedidos.contains(pedidoAModificar)) {
            return PEDIDO_INEXISTENTE;
        }
        if (pedidoAModificar.verEstado() == null) {
            return ERROR_ESTADO;
        }
        switch (pedidoAModificar.verEstado()) {
            case Estado.CREADO ->
                pedidoAModificar.asignarEstado(Estado.PROCESANDO);
            case Estado.PROCESANDO ->
                pedidoAModificar.asignarEstado(Estado.ENTREGADO);
            default -> {
                return ERROR_ESTADO;
            }
        }
        return EXITO;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Pedido> verPedidos() {
        Collections.sort(GestorPedidos.pedidos, comparadorNumAsc);
        return GestorPedidos.pedidos;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hayPedidosConEsteCliente(Cliente cliente) {
        if (cliente == null) {
            return false;
        }
        for (Pedido p : pedidos) {
            if (cliente.equals(p.verCliente())) {
                return true;
            }
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hayPedidosConEsteProducto(Producto producto) {
        if (producto == null) {
            return false;
        }
        for (Pedido p : pedidos) {
            List<ProductoDelPedido> productosLista = p.verProductoDelPedido();

            for (ProductoDelPedido pdp : productosLista) {
                if (producto.equals(pdp.verProducto())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existeEstePedido(Pedido pedido) {
        return pedidos.contains(pedido);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Pedido obtenerPedido(Integer numero) {
        if (numero == null) {
            return null;
        }
        for (Pedido p : pedidos) {
            if (p.verNumero() == numero) {
                return p;
            }
        }
        return null;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Solo permite la cancelación cuando el pedido se encuentra en estado
     * {@link Estado#CREADO}.
     */
    @Override
    public String cancelarPedido(Pedido pedido) {
        if (pedido == null || !pedidos.contains(pedido)) {
            return PEDIDO_INEXISTENTE;
        }
        Pedido p = pedidos.get(pedidos.indexOf(pedido));
        if (p.verEstado() != Estado.CREADO) {
            return ERROR_CANCELAR;
        }
        if (p.verCliente() != null) {
            p.verCliente().cancelarPedido(p);
        }
        pedidos.remove(p);

        return EXITO;
    }

    /**
     * Crea una instancia temporal de {@link Pedido} con el próximo número
     * disponible, la fecha y hora actuales, una lista vacía de productos y
     * estado inicial {@link Estado#CREADO}, sin registrarlo todavía en el
     * gestor.
     * <p>
     * Su finalidad es inicializar y precargar los datos en la ventana de alta
     * de pedido antes de que el usuario confirme la operación.
     *
     * @return instancia temporal de {@link Pedido}
     */
    @Override
    public Pedido crearPedido() {
        return new Pedido(cantidadDePedidos + 1, LocalDateTime.now(), new ArrayList<>(), null);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Reemplaza el listado de productos y actualiza el {@link Estado} del
     * pedido registrado sin alterar su número, fecha, hora ni cliente.
     */
    @Override
    public String modificarPedido(Pedido pedidoAModificar, List<ProductoDelPedido> productosDelPedido, Estado estado) {
        if (pedidoAModificar == null || !pedidos.contains(pedidoAModificar)) {
            return PEDIDO_INEXISTENTE;
        }
        if (productosDelPedido == null || productosDelPedido.isEmpty()) {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        if (estado == null) {
            return ERROR_ESTADO;
        }
        Pedido p = pedidos.get(pedidos.indexOf(pedidoAModificar));
        p.asignarProductosDelPedido(productosDelPedido);
        p.asignarEstado(estado);
        return EXITO;
    }
}
