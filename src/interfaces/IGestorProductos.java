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
 * Define el contrato de operaciones para la gestión y persistencia de los
 * {@link Producto productos} del sistema.
 * <p>
 * Centraliza las constantes de mensajes de resultado, validación y
 * rutas utilizadas para almacenar los productos en archivo de texto.
 *
 * @author foxeen
 */
public interface IGestorProductos {
    
    /** Mensaje devuelto al crear o modificar un producto correctamente. */
    public static final String EXITO = "Producto creado/modificado con éxito";
    
    /** Mensaje devuelto al eliminar un producto correctamente. */
    public static final String EXITO_BORRAR = "Producto Borrado con éxito";
    
    /** Mensaje de error cuando el código del producto no es válido. */
    public static final String ERROR_CODIGO = "El código del producto es incorrecto";
    
    /** Mensaje de error cuando la descripción del producto es inválida o está vacía. */
    public static final String ERROR_DESCRIPCION = "La descripcion del producto es incorrecta";
    
    /** Mensaje de error cuando el precio del producto es Incorrecto */
    public static final String ERROR_PRECIO = "El precio del producto es incorrecto";
    
    /** Mensaje de error cuando la categoría del producto es {@code null}. */
    public static final String ERROR_CATEGORIA = "La categoría del producto es incorrecta";
    
    /** Mensaje de error cuando el estado del producto es {@code null}. */
    public static final String ERROR_ESTADO = "El estado del producto es incorrecto";
    
    /** Mensaje de error cuando se intenta borrar un producto incluido en algún pedido. */
    public static final String ERROR_PROD_EN_PED = "No se puede borrar este producto ya que se encuentra en un pedido";
    
    /** Mensaje de error al Leer los productos desde el archivo. */
    public static final String LECTURA_ERROR = "Error al leer los productos";
    
    /** Mensaje de error al fallar la creación del archivo de productos. */
    public static final String CREACION_ERROR = "Error al crear el archivo de productos";
    
    /** Mensaje informativo al leer correctamente los productos desde el archivo. */
    public static final String LECTURA_OK = "Se pudieron leer los productos";
    
    /** Mensaje informativo al crear correctamente el archivo de productos. */
    public static final String CREACION_OK = "Se pudo crear el archivo de productos";
    
    /** Mensaje devuelto al guardar correctamente los productos en el archivo. */
    public static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    
    /** Mensaje de error al fallar el guardado de los productos en el archivo. */
    public static final String ESCRITURA_ERROR = "Error al guardar los productos";
    
    /** Mensaje de error cuando ya existe un producto registrado con el mismo código. */
    public static final String PRODUCTOS_DUPLICADOS = "Ya existe un producto con ese código";
    
    /** Mensaje interno que indica que todos los datos del producto superaron la validación. */
    public static final String VALIDACION_EXITO = "Los datos del producto son correctos";
    
    /** Mensaje de error cuando el producto indicado no se encuentra registrado. */
    public static final String PRODUCTO_INEXISTENTE = "No existe el producto especificado";
    
    /** Ruta del archivo de texto donde se guardan los productos los productos. */
    public static final String BASE_DE_DATOS = "./src/media/productos.txt";
    
    /** Ruta del directorio que contiene el archivo de persistencia de productos. */
    public static final String DIR = "./src/media";
    
    /**
     * Crea y registra un nuevo {@link Producto} tras validar sus datos.
     *
     * @param codigo identificador numérico único del producto
     * @param descripcion nombre o detalle del producto
     * @param precio importe unitario de venta
     * @param categoria {@link Categoria} a la que pertenece el producto
     * @param estado {@link Estado} de disponibilidad del producto
     * @return mensaje con el resultado de la operación
     */
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria,Estado estado);
    
    /**
     * Modifica los datos de un {@link Producto} existente sin alterar su código.
     *
     * @param productoAModificar producto registrado cuyos datos se actualizarán
     * @param codigo código asociado al producto para su validación
     * @param descripcion nueva descripción del producto
     * @param precio nuevo precio unitario del producto
     * @param categoria nueva {@link Categoria} del producto
     * @param estado nuevo {@link Estado} de disponibilidad del producto
     * @return mensaje con el resultado de la operación
     */
    public String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado);
    
    /**
     * Devuelve todos los productos registrados ordenados por {@link Categoria}
     * y luego alfabéticamente por descripción.
     *
     * @return listado completo y ordenado de productos
     */
    public List<Producto> menu();
    
    /**
     * Busca los productos cuya descripción coincida total o parcialmente con el texto indicado,
     * ordenados por {@link Categoria} y luego alfabéticamente por descripción.
     *
     * @param descripcion texto total o parcial a buscar en la descripción
     * @return listado ordenado con los productos coincidentes, o vacío si no hay resultados
     */
    public List<Producto> buscarProductos(String descripcion);
    
    /**
     * Elimina un {@link Producto} registrado siempre que no forme parte de ningún pedido.
     *
     * @param producto producto que se desea eliminar
     * @return mensaje con el resultado de la operación
     */
    public String borrarProducto(Producto producto);
    
    /**
     * Verifica si el {@link Producto} especificado se encuentra registrado.
     *
     * @param producto producto cuya existencia se desea comprobar
     * @return {@code true} si el producto existe; {@code false} en caso
     * contrario
     */
    public boolean existeEsteProducto(Producto producto);
    
    /**
     * Devuelve los productos pertenecientes a una {@link Categoria} específica,
     * ordenados alfabéticamente por descripción.
     *
     * @param categoria categoría por la cual filtrar los productos
     * @return listado ordenado de productos de la categoría indicada, o vacío si no hay coincidencias
     */
    public List<Producto > verProductosPorCategoria(Categoria categoria);
    
    /**
     * Obtiene el {@link Producto} correspondiente al código especificado.
     *
     * @param codigo código identificador del producto buscado
     * @return producto encontrado, o {@code null} si no existe ninguno con ese código
     */
    public Producto obtenerProducto(Integer codigo);
}
