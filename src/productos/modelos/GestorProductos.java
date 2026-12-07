/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorPedidos;
import interfaces.IGestorProductos;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author Usuario
 */
public class GestorProductos implements IGestorProductos
{
    List<Producto> prods = new ArrayList <>();
    private static GestorProductos gestor;
    private final IGestorPedidos gdp = GestorPedidos.instanciar();
    private GestorProductos(){
    }
    public static GestorProductos instanciar()
    {
        if(gestor == null)
        {
            gestor = new GestorProductos();
        }
        return gestor;
    }
    private String verificarDatos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado)
    {
        if (codigo <= 0) //verifica que el codigo sea un numero positivo
        {
            return ERROR_CODIGO;
        }
        if (descripcion == null || descripcion.isEmpty()) //verifica que el String no sea nulo o este vacio
        {
            return ERROR_DESCRIPCION;
        }
        if (precio <= 0) //verifica que el precio sea positivo
        {
            return ERROR_PRECIO;
        }
        if (categoria == null) //verifica que haya una variable de tipo categoria
        {
            return ERROR_CATEGORIA;
        }
        if (estado == null) //verifica que el producto tenga un estado
        {
            return ERROR_ESTADO;
        }
        return EXITO;
    }
    
    public String crearProducto(int codigo, String descripcion,
    float precio, Categoria categoria, Estado estado)
    {
        String proceso = verificarDatos(codigo, descripcion, precio, categoria, estado); //verifica los datos que se buscan ingresar para crear el producto
        if (proceso.equals(EXITO)) //si el proceso sale sin errores continua
        {
            Producto p = new Producto(codigo, descripcion,categoria, estado, precio); //crea el nuevo producto
            if (prods.contains(p)) //se verifica que el producto nuevo no sea duplicado
            {
                return PRODUCTOS_DUPLICADOS;
            }
            prods.add(p); //añade el nuevo producto
            }
        return proceso; //retorna el exito del verificador
        }
    
    @Override
    public String modificarProducto(Producto productoAModificar, String descripcion, float precio, Categoria
    categoria, Estado estado)
    {
        if (productoAModificar == null || !prods.contains(productoAModificar))
        {
            return PRODUCTO_INEXISTENTE;
        }
        String proceso = verificarDatos(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
        if (proceso.equals(EXITO))
        {
            productoAModificar.asignarDescripcion(descripcion);
            productoAModificar.asignarPrecio(precio);
            productoAModificar.asignarCategoria(categoria);
            productoAModificar.asignarEstado(estado);
            proceso = VALIDACION_EXITO;
        }
        return proceso;
    }  
    
    public List<Producto> menu()
    { //primero toma los pedidos que se hayan leido del archivo, los ordena por descripcion en una lista y la retona
        List<Producto> ordenado = new ArrayList <>();
        Comparator<Producto> CatYDescComp = new Comparator<Producto>()
        {
        @Override
            public int compare(Producto p1, Producto p2) 
            {
                int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
                if (comparacion == 0) 
                {
                    return p1.verDescripcion().compareTo(p2.verDescripcion());
                }
            return comparacion;
            }
            };
        ordenado.addAll(prods);
        ordenado.sort(CatYDescComp);
        
        return ordenado;
    }
    
    public List<Producto> buscarProductos(String descripcion) 
    {  
        List<Producto> encontrados = new ArrayList<>(); //crea una lista que se pondran los productos encontrados
        if (descripcion == null || descripcion.trim().isEmpty()){
            return menu();
        }
        for (Producto p : prods) 
        {
            if (p.verDescripcion().toLowerCase().contains(descripcion)) 
            { 
                encontrados.add(p); //en caso que la descripcion coincida los elemtos se añadiran a la lista
            }
        }
        Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> 
        {
        int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
        if (comparacion == 0) 
        {
            return p1.verDescripcion().compareTo(p2.verDescripcion());
        }
        return comparacion;
        };

    encontrados.sort(CatYDescComp); 

    return encontrados; //una vez ordena los productos retorna el ArrayList de productos enocntrados
}
    
    public boolean existeEsteProducto(Producto producto)
    {
        return prods.contains(producto); //Hace la verificacion si un producto coincide y con el contains retorna ese valor 
    }
    
    public List<Producto> verProductosPorCategoria(Categoria categoria)
    {
        List<Producto> encontrados = new ArrayList<>();
        for(Producto p: prods)
        {
            if(p.verCategoria().equals(categoria.toString()))
            {
                encontrados.add(p); //los añade en un ArrayList a los elementos que tengan la misma categoria
            }
        }
        
        Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> 
        {
            int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
            if (comparacion == 0) 
            {
                return p1.verDescripcion().compareTo(p2.verDescripcion());
            }
        
        return comparacion;
        };
        encontrados.sort(CatYDescComp);
        return encontrados; //retorna un ArrayList con los productos que coincidan su categoria 
    }
    
    public Producto obtenerProducto(Integer codigo)
    {
        for(Producto p: prods) //Hace un for que recorre toda la lista de productos 
        {
            if(p.verCodigo() == codigo) //si por lo menos un elemento coincide con el codigo que se busca
            {
                return p; //lo retorna
            }
        }
        return null; // en caso que no se encuentre retorna null 
    }
    
    public String borrarProducto(Producto producto)
    {
        if(producto == null || !(prods.contains(producto)))
        {
            return PRODUCTO_INEXISTENTE; //primero verifica que el producto que se busca borrar exista
        }
        if(GestorPedidos.instanciar().hayPedidosConEsteProducto(producto))
        {
            return "No se puede borrar el producto porque esta en un pedido"; //si el producto exite pero esta en un pedido no permite borrarlo
        }
        prods.remove(producto); //en caso que si este el producto y no este en un pedido lo borra 
        return EXITO_BORRAR; //retorna EXITO si se logra borrar sin problemas el producto buscado
    }
    
}
