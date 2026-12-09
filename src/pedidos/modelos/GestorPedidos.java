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
import java.util.List;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;

/**
 *
 * @author tobias150
 */
public class GestorPedidos implements IGestorPedidos{
    List<Pedido> pedidos = new ArrayList<>();
    private static GestorPedidos gestor;
    private final String PEDIDO_BORRADO = "El pedido fue borrado exitosamente";
    private static int contadorPedidos = 1;
    
    //Patron Singleton
    private GestorPedidos(){        
    }
    
    public static GestorPedidos instanciar(){
        if(gestor == null)
            gestor = new GestorPedidos();
        
        return gestor;
    }

    //<editor-fold defaultstate="collapsed" desc="Crear Pedido">
    /**
     * Crea un pedido nuevo, recibiendo fecha, hora, productosdelPedido y un cliente que luego se agrega a pedidos
     * @param fecha fecha del pedido
     * @param hora hora del pedido
     * @param productosDelPedido productos del pedido con su cantidad
     * @param cliente el cliente que realizo el pedido
     * @return una cadena que registra el resultado
     */
    @Override
    public String crearPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente) {
        String respuesta = this.validarDatos(fecha, hora, productosDelPedido, cliente);
        
        if(!respuesta.equals(VALIDACION_EXITO)){
            return respuesta;
        }
        
        LocalDateTime fechaYHora = LocalDateTime.of(fecha, hora);
        Pedido unPedido = new Pedido(contadorPedidos, fechaYHora, productosDelPedido, cliente);
        contadorPedidos++;
        
        if(this.existeEstePedido(unPedido)){
            return PEDIDOS_DUPLICADOS;
        }
        
        pedidos.add(unPedido);
        return EXITO;
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Cambiar Estado">
    /**
     * toma un pedido, si es que existe y esta en pedidos, y le cambia su estado
     * @param pedidoAModificar pedido a modificar su estado
     * @return una cadena con el resultado de la operacion
     */
    @Override
    public String cambiarEstado(Pedido pedidoAModificar) {
        if(pedidoAModificar == null || !existeEstePedido(pedidoAModificar))
            return PEDIDO_INEXISTENTE;
        
        EstadoPedido estado = pedidoAModificar.verEstado();
        
        switch(estado){
            case CREADO:
                pedidoAModificar.asignarEstado(EstadoPedido.PROCESANDO);
                break;
            case PROCESANDO:
                pedidoAModificar.asignarEstado(EstadoPedido.ENTREGADO);
                break;
            default:
                return ERROR_ESTADO;
        }
        
        return VALIDACION_EXITO;
    }
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Ver Pedidos">
    
    /**
     * devuelve una List con todos los pedidos creados
     * @return una List con todos los pedidos
     */
    @Override
    public List<Pedido> verPedidos() {
        Collections.sort(pedidos);
        return pedidos;
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Hay Pedidos con este Cliente">
    /**
     * analiza si un pedido contiene un cliente activo
     * @param cliente el cliente que tendria el pedido realizado
     * @return true si hay pedidos con el cliente, false en caso contrario
     */
    @Override
    public boolean hayPedidosConEsteCliente(Cliente cliente) {
        if(cliente != null){
            for(Pedido p : pedidos){
                if(p.verCliente().equals(cliente))
                    return true;
            }
        }
        return false;
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Hay Pedidos con este Producto">
    /**
     * consulta si un pedido tiene un determinado producto
     * @param producto producto a buscar en un pedido
     * @return true si lo contiene, false en caso contrario
     */
    @Override
    public boolean hayPedidosConEsteProducto(Producto producto) {
        if(producto != null){
            for(Pedido p : pedidos){
                for(ProductoDelPedido pdp : p.verListaPedidos()){
                    if(pdp.verProducto().equals(producto)){
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Cancelar Pedido">
    
    /**
     * Dado un pedido, se encarga de cancelar si el estado del mismo no es Creado
     * @param pedido pedido a cancelar o borrar
     * @return cadena que representa el resultado
     */
    @Override
    public String cancelarPedido(Pedido pedido) {
        if(pedido == null || !existeEstePedido(pedido)){
            return PEDIDO_INEXISTENTE;
        }
        
        if(pedido.verEstado() != EstadoPedido.CREADO){
            return ERROR_ESTADO;
        }
        else
            this.pedidos.remove(pedido);
        
        if(pedido.verCliente() != null){
            pedido.verCliente().cancelarPedido(pedido);
        }
        
        return PEDIDO_BORRADO;
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Existe este Pedido">
    /**
     * pregunta a Pedidos, si existe el pedido a buscar
     * @param pedido pedido a buscar
     * @return true si existe, false si no existe
     */
    @Override
    public boolean existeEstePedido(Pedido pedido) {
        return pedidos.contains(pedido);
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Obtener Pedido">
    /**
     * Busca un pedido que contenga el numero a buscar
     * @param numero numero del pedido
     * @return El pedido a buscar con el numero
     */
    @Override
    public Pedido obtenerPedido(Integer numero) {
        for(Pedido pd : pedidos){
            if(pd.verNumero() == numero)
                return pd;
        }
        
        return null;
    }
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Validar Datos">
    /**
     * valida los datos para crear un pedido
     * @param fecha fecha del pedido
     * @param hora hora del pedido
     * @param productosDelPedido productos del pedido en cantidad
     * @param cliente cliente del pedido
     * @return cadena con el resultado de la operacion
     */
    private String validarDatos(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> productosDelPedido, Cliente cliente){
        if(fecha == null)
            return ERROR_FECHA;
        if(hora == null)
            return ERROR_HORA;
        if(productosDelPedido == null || productosDelPedido.isEmpty())
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        if(cliente == null)
            return ERROR_CLIENTE;
        
        return VALIDACION_EXITO;
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Crear Pedido de Referencia">
    /**
     * crea un pedido sin nada, pero que solo contiene su numero, que se usara como referencia para crear un pedido en la ventanaAMpedidos
     * @return un pedido que no tenga nada, excepto su numero y la hora y fecha
     */
    @Override
    public Pedido crearPedido() {
        return new Pedido(contadorPedidos, LocalDateTime.now(), new ArrayList<>(), null);
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Modificar Pedido">
    /**
     * toma un pedido, si existe, que luego lo modifica
     * @param pedidoAModificar el pedido a modificar
     * @param productosDelPedido los productos del pedido en cantidad
     * @param estado estado del pedido
     * @return una cadena con el resultado de la operacion
     */
    @Override
    public String modificarPedido(Pedido pedidoAModificar, List<ProductoDelPedido> productosDelPedido, EstadoPedido estado) {
        if(pedidoAModificar == null || !pedidos.contains(pedidoAModificar)){
            return PEDIDO_INEXISTENTE;
        }
        
        if(productosDelPedido == null || productosDelPedido.isEmpty()){
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        
        if(estado == null){
            return ERROR_ESTADO;
        }
        
        pedidoAModificar.asignarEstado(estado);
        pedidoAModificar.asignarListaProductos(productosDelPedido);
        return EXITO;
    }
//</editor-fold>
    
}
