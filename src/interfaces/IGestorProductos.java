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
 * @author lourdes
 */
public interface IGestorProductos {

    String EXITO = "Producto creado/modificado con éxito";

    String ERROR_CODIGO = "El código del producto es incorrecto";

    String ERROR_DESCRIPCION = "La descripción del producto es incorrecta";

    String ERROR_PRECIO = "El precio del producto es incorrecto";

    String ERROR_CATEGORIA = "La categoría del producto es incorrecta";

    String ERROR_ESTADO = "El estado del producto es incorrecto";

    String PRODUCTOS_DUPLICADOS = "Ya existe un producto con ese código";

    String VALIDACION_EXITO = "Los datos del producto son correctos";

    String PRODUCTO_INEXISTENTE = "No existe el producto especificado";

    String LECTURA_ERROR = "Error al leer los productos";

    String CREACION_ERROR = "Error al crear el archivo de productos";

    String LECTURA_OK = "Se pudieron leer los productos";

    String CREACION_OK = "Se pudo crear el archivo de productos";

    String ESCRITURA_OK = "Se pudieron guardar los productos";

    String ESCRITURA_ERROR = "Error al guardar los productos";

    public String crearProducto(int codigo, String descripcion,
            float precio, Categoria categoria, Estado estado);

    public String modificarProducto(Producto productoAModificar, int codigo,
            String descripcion, float precio, Categoria categoria, Estado estado);

    public List<Producto> menu();

    public List<Producto> buscarProductos(String descripcion);

    public String borrarProducto(Producto producto);

    public boolean existeEsteProducto(Producto producto);

    public List<Producto> verProductosPorCategoria(Categoria categoria);

    public Producto obtenerProducto(Integer codigo);
}
