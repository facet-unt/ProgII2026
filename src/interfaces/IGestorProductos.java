/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.Producto;

/**
 *
 * @author tobias150
 */
public interface IGestorProductos {
    //Metodos y atributos
    public abstract String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado);
    
    public abstract String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado);
    
    public abstract List<Producto> menu();
    
    public abstract List<Producto> buscarProductos(String descripcion);
    
    public abstract String borrarProducto(Producto producto);
    
    public abstract boolean existeEsteProducto(Producto producto);
    
    public abstract List<Producto> verProductosPorCategoria(Categoria categoria);
    
    public abstract Producto obtenerProducto(Integer codigo);
    
    public static final String EXITO = "Producto creado/modificado con éxito";
    
    public static final String NOMBRE_ARCHIVO = "Productos.txt";
    
    public static final String LECTURA_ERROR = "Error al leer los productos";
    
    public static final String CREACION_ERROR = "Error al crear el archivo de productos";
    
    public static final String LECTURA_OK = "Se pudieron leer los productos";
    
    public static final String CREACION_OK = "Se pudo crear el archivo de productos";
    
    public static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    
    public static final String ESCRITURA_ERROR = "Error al guardar los productos";
    
    public static final String ERROR_CODIGO = "El código del producto es incorrecto";
    
    public static final String ERROR_DESCRIPCION = "La descripción del producto es incorrecta";
    
    public static final String ERROR_PRECIO = "El precio del producto es incorrecto";
    
    public static final String ERROR_CATEGORIA = "La categoría del producto es incorrecta";
    
    public static final String ERROR_ESTADO = "El estado del producto es incorrecto";
    
    public static final String PRODUCTOS_DUPLICADOS = "Ya existe un producto con ese código";    
    
    public static final String VALIDACION_EXITO = "Los datos del producto son correctos";
    
    public static final String PRODUCTO_INEXISTENTE = "No existe el producto especificado";         
    
    public static final String EXITO_AL_BORRAR = "El Producto fue borrado exitosamente";
    
    public static final String SEPARADOR = "-";
    
    public static final String ERROR_AL_BORRAR = "Hay pedidos con este producto, no es posible eliminarlo";
}
