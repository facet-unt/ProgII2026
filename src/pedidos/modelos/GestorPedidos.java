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
import java.util.List;
import productos.modelos.Producto;
import usuarios.modelos.Cliente;

/**
 *
 * @author leand
 */
public class GestorPedidos implements IGestorPedidos 
{
    List<Pedido> pedidos = new ArrayList<>();
    private static GestorPedidos gestorP;
    private static int numero = 1;
    
    public static GestorPedidos instanciar()
    {
        if (gestorP == null) 
        {
           gestorP = new GestorPedidos(); 
        }
        return gestorP;
    }
    
    private String verificarDatosPedidos(LocalDate fecha, LocalTime hora, Cliente cliente, List<ProductoDelPedido> pdp)
    {
        if ( fecha == null) 
        {
            return ERROR_FECHA;   
        }
        if (hora == null ) 
        {
            return ERROR_HORA;   
        }
        if (cliente == null) 
        {
            return ERROR_CLIENTE;   
        }
        if (pdp == null || pdp.isEmpty()) 
        {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        return VALIDACION_EXITO;
    }
    
    public int verProximoNumero() {
        return numero;
    }
    
    @Override
    public String crearPedido(LocalDate fecha, LocalTime hora, List<ProductoDelPedido> pdp, Cliente cliente)
    {
        String verificacion = verificarDatosPedidos(fecha, hora, cliente, pdp);
        if (verificacion.equals(VALIDACION_EXITO)) 
        {
            Pedido p = new Pedido(numero, LocalDateTime.of(fecha, hora), pdp, cliente);
            if (pedidos.contains(p)) 
            {
                return PEDIDOS_DUPLICADOS;
            }
            else
            {
                pedidos.add(p);
                numero+=1;
                cliente.agregarPedido(p);
                return EXITO;
            }
        }
        
        return verificacion;
    }
    
    @Override
    public Pedido crearPedido(){
        return null;
    }
    
    @Override
    public String cambiarEstado(Pedido pedidoAModificar)
    {
        if (pedidoAModificar == null) 
        {
            return ERROR_ESTADO;
        }
        if (pedidoAModificar.verEstado().equals(Estado.CREADO)) {
            pedidoAModificar.asignarEstado(Estado.PROCESANDO);
        } 
        else if (pedidoAModificar.verEstado().equals(Estado.PROCESANDO)) {
            pedidoAModificar.asignarEstado(Estado.ENTREGADO);
        }
        return EXITO;
    }

    @Override
    public String modificarPedido(Pedido pedidoAModificar, List<ProductoDelPedido> productosDelPedido, Estado estado)
    {
        if (pedidoAModificar == null || !pedidos.contains(pedidoAModificar)) {
            return PEDIDO_INEXISTENTE;
        }
        if (productosDelPedido == null || productosDelPedido.isEmpty()) {
            return ERROR_PRODUCTOS_DEL_PEDIDO;
        }
        if (estado == null) {
            return ERROR_ESTADO;
        }
        pedidoAModificar.asignarProductosDelPedido(productosDelPedido);
        pedidoAModificar.asignarEstado(estado);
        return EXITO;
    }
    @Override
    public List<Pedido> verPedidos()
    {
        List<Pedido> orden = new ArrayList<>(pedidos);
        
        orden.sort((p1,p2)->
        Integer.compare(p1.verNumero(), p2.verNumero())
        );
        return orden;
    }
    
    @Override
    public boolean hayPedidosConEsteCliente(Cliente cliente)
    {
        for(Pedido p: pedidos){
           if(p.verCliente().equals(cliente))
           {
               return true;
           } 
    }
        return false;
    }
    
    @Override
    public boolean hayPedidosConEsteProducto(Producto producto)
    {
        if (producto == null) 
        {
            return false;
        }
        for (Pedido p : pedidos) 
        {
            for (ProductoDelPedido pdp : p.verProductoDelPedido()) 
            {
                if (pdp.verProducto()!= null && pdp.verProducto().equals(producto)) 
                {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean existeEstePedido(Pedido pedido)
    {
        return pedidos.contains(pedido);
    }
    
    @Override
    public Pedido obtenerPedido(Integer numero)
    {
        if(numero == null){
            return null;
        }
        for (Pedido p : pedidos) 
        {
            if (p.verNumero() == numero) 
            {
                return p;
            }
        }
        return null;
    }
    
    @Override
    public String cancelarPedido(Pedido pedido)
    {
        if (pedido == null || !pedidos.contains(pedido)){
            return PEDIDO_INEXISTENTE;
        }
        if (pedido.verEstado() != Estado.CREADO){
            return ERROR_CANCELAR;
        }
        pedido.verCliente().cancelarPedido(pedido);
        pedidos.remove(pedido);
        return EXITO;
    }
}
