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

    @Override
    public List<Pedido> verPedidos() {
        Collections.sort(pedidos);
        return pedidos;
    }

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

    @Override
    public boolean existeEstePedido(Pedido pedido) {
        return pedidos.contains(pedido);
    }

    @Override
    public Pedido obtenerPedido(Integer numero) {
        for(Pedido pd : pedidos){
            if(pd.verNumero() == numero)
                return pd;
        }
        
        return null;
    }
    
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

    @Override
    public Pedido crearPedido() {
        int numeroPedido = contadorPedidos;
        return new Pedido(numeroPedido, LocalDateTime.now(), new ArrayList<>(), null);
    }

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
    
}
