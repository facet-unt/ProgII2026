/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorProductos;
import static interfaces.IGestorProductos.ERROR_CATEGORIA;
import static interfaces.IGestorProductos.ERROR_CODIGO;
import static interfaces.IGestorProductos.ERROR_DESCRIPCION;
import static interfaces.IGestorProductos.ERROR_ESTADO;
import static interfaces.IGestorProductos.ERROR_PRECIO;
import static interfaces.IGestorProductos.EXITO;
import static interfaces.IGestorProductos.PRODUCTOS_DUPLICADOS;
import static interfaces.IGestorProductos.PRODUCTO_INEXISTENTE;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author Usuario
 */
public class GestorProductos implements IGestorProductos {

    private List<Producto> productos = new ArrayList<>();

    private static GestorProductos gestor;

    //se movieron las constantes al gestos ya que la interfaz no se puede modificar
    public static final String ERROR_ELIMINAR = "El producto no se pudo eliminar correctamente";
    public static final String LECTURA_ERROR = "Error al leer los productos";
    public static final String CREACION_ERROR = "Error al crear el archivo de productos";
    public static final String LECTURA_OK = "Se pudieron leer los productos";
    public static final String CREACION_OK = "Se pudo crear el archivo de productos";
    public static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    public static final String ESCRITURA_ERROR = "Error al guardar los productos";

    public static final String ARCHIVO_PRODUCTOS = "productos.txt";
    public static final String SEPARADOR = ",";

    private GestorProductos() {
        productos = new ArrayList<>();
        crearArchivoSiNoExiste();
        leerProductosEnArchivo();

    }

    public static GestorProductos instanciar() {
        if (gestor == null) {
            gestor = new GestorProductos();
        }
        return gestor;
    }

    /**
     * Crea un nuevo producto
     *
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return String con el resultado si fue exitoso
     */
    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        for (Producto p : productos) {
            if (p.verCodigo() == codigo) {
                return PRODUCTOS_DUPLICADOS;
            }
        }

        if (codigoInvalido(codigo)) {
            return ERROR_CODIGO;
        }

        if (descripcionInvalida(descripcion)) {
            return ERROR_DESCRIPCION;
        }

        if (precioInvalido(precio)) {
            return ERROR_PRECIO;
        }

        if (categoriaInvalida(categoria)) {
            return ERROR_CATEGORIA;
        }

        if (estadoInvalido(estado)) {
            return ERROR_ESTADO;
        }
        Producto nuevoProducto = new Producto(codigo, descripcion, categoria, estado, precio);
        productos.add(nuevoProducto);
        
        String estadoEscritura = guardarProductosEnArchivo();
        if (!ESCRITURA_OK.equals(estadoEscritura)) {
            productos.remove(nuevoProducto);
            return estadoEscritura;
        }
        
        return EXITO;
    }

    /**
     * Modifica un producto
     *
     * @param productoAModificar
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return String,segun si fue existosa la operacion o no
     */
    @Override
    public String modificarProducto(Producto productoAModificar, String descripcion, float precio, Categoria categoria, Estado estado) {
        
        //verificaciones por si hay datos mal ingresados
        if (!productos.contains(productoAModificar)) {
            return PRODUCTO_INEXISTENTE;
        }

        if (descripcionInvalida(descripcion)) {
            return ERROR_DESCRIPCION;
        }
        if (precioInvalido(precio)) {
            return ERROR_PRECIO;
        }
        if (categoriaInvalida(categoria)) {
            return ERROR_CATEGORIA;
        }
        if (estadoInvalido(estado)) {
            return ERROR_ESTADO;
        }

         //guarda un respaldo de los datos viejos
        String descripcionAnterior = productoAModificar.verDescripcion();
        float precioAnterior = productoAModificar.verPrecio();
        Categoria categoriaAnterior = productoAModificar.verCategoria();
        Estado estadoAnterior = productoAModificar.verEstado();
        
        //aplica los cambios al objeto
        productoAModificar.asignarDescripcion(descripcion);
        productoAModificar.asignarPrecio(precio);
        productoAModificar.asignarCategoria(categoria);
        productoAModificar.asignarEstado(estado);

        //si no es posible guardarlo,se regresa a los valores originales y muestra el respectivo mensaje de error
        String estadoEscritura = guardarProductosEnArchivo();
        if (!ESCRITURA_OK.equals(estadoEscritura)) {
            productoAModificar.asignarDescripcion(descripcionAnterior);
            productoAModificar.asignarPrecio(precioAnterior);
            productoAModificar.asignarCategoria(categoriaAnterior);
            productoAModificar.asignarEstado(estadoAnterior);
            
            return estadoEscritura;
        }
        
        return EXITO;
    }

    /**
     * Menu,ordena alfabeticamente por la descripción
     *
     * @return lista con todos los productos
     */
    @Override
    public List<Producto> menu() {
        Collections.sort(productos, ordenarProductos);
        return productos;
    }

    /**
     * Busca los productos cuya descripcion coincida, total o parcialmente, con
     * la especificada
     *
     * @param descripcion
     * @return lista de productos especificados
     */
    @Override
    public List<Producto> buscarProductos(String descripcion) {
        List<Producto> productosPorDescripcion = new ArrayList<>();
        for (Producto p : productos) {
            if (p.verDescripcion().toLowerCase().contains(descripcion)) {
                productosPorDescripcion.add(p);
            }
        }
        Collections.sort(productosPorDescripcion, ordenarProductos);
        return productosPorDescripcion;
    }

    /**
     * Borra un producto siempre y cuando no haya pedidos con el mismo
     *
     * @param producto
     * @return una cadena con el resultado de la operación
     */
    @Override
    public String borrarProducto(Producto producto) {
        if (producto == null || !productos.contains(producto)) {
            return PRODUCTO_INEXISTENTE;
        }
        if (GestorPedidos.instanciar().hayPedidosConEsteProducto(producto)) {
            return ERROR_ELIMINAR;
        }
        
        //guarda el indice de la lista por si falla al guardar
        int indice = productos.indexOf(producto);
        if (indice == -1) {
            return PRODUCTO_INEXISTENTE;
        }
        
        productos.remove(producto);
        
        String estadoEscritura = guardarProductosEnArchivo();
        if (!ESCRITURA_OK.equals(estadoEscritura)) {
            productos.add(indice, producto);
            return estadoEscritura;
        }
        
        return EXITO;
    }

    /**
     * Verifica la existencvia de un producto
     *
     * @param producto
     * @return true si existe el producto especificado, false en caso contrario
     */
    @Override
    public boolean existeEsteProducto(Producto producto) {
        return productos.contains(producto);
    }

    /**
     * Muestra los productos de una categoria especifica
     *
     * @param categoria
     * @return Devuelve los productos con la categoria especificada
     */
    @Override
    public List<Producto> verProductosPorCategoria(Categoria categoria) {
        List<Producto> productosPorCategoria = new ArrayList<>();
        for (Producto p : productos) {
            if (p.verCategoria() == categoria) {
                productosPorCategoria.add(p);
            }
        }
        Collections.sort(productosPorCategoria);
        return productosPorCategoria;
    }

    /**
     * Lee cada linea de un archivo, convierte los datos correspondientes y crea
     * un objeto de tipo Producto y lo agrega a la coleccion. Método para
     * mantener sincronizado el archivo y la lista al arrancar el programa.
     */
    private void leerProductosEnArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PRODUCTOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }
                
                //
                try {
                String[] datos = linea.split(SEPARADOR);
                
                //verifica que haya 5 caqmpos despues de usar el separador
                if (datos.length != 5) {
                    continue;
                }
                
                int codigo = Integer.parseInt(datos[0].trim());
                String descripcion = datos[1].trim();
                Categoria categoria = Categoria.valueOf(datos[2].trim());
                Estado estado = Estado.valueOf(datos[3].trim());
                float precio = Float.parseFloat(datos[4].trim());

                Producto p = new Producto(codigo, descripcion, categoria, estado, precio);
                productos.add(p);
                } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                    // saltea la linea pero no frena la carga del resto
                }
            }
        } catch (IOException e) {

            System.out.println(LECTURA_ERROR);
        }
    }

    /**
     * Guarda todos los productos de la lista en el archivo. Sobrescribe el
     * contenido existente cada vez que se llama al metodo.
     */
    private String guardarProductosEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PRODUCTOS))) {
            for (Producto p : productos) {
                String cadenaProducto = p.verCodigo()
                        + SEPARADOR + p.verDescripcion()
                        + SEPARADOR + p.verCategoria().name()
                        + SEPARADOR + p.verEstado().name()
                        + SEPARADOR + p.verPrecio();
                bw.write(cadenaProducto);
                bw.newLine();
            }
            return ESCRITURA_OK;
        } catch (IOException e) {
            return ESCRITURA_ERROR;
        }
    }

    /**
     *
     * @param codigo
     * @return el producto con el codigo,en caso contrario null si no hay
     * pedidos con el codigo solicitado,
     */
    @Override
    public Producto obtenerProducto(Integer codigo) {
        for (Producto p : productos) {
            if (p.verCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    /**
     * Valida que el codigo sea un entero positivo.
     *
     * @param codigo
     * @return true si el codigo es valido,false en caso contrario
     */
    private boolean codigoInvalido(int codigo) {
        return codigo <= 0;
    }

    /**
     * Valida que la descripción no sea una cadena vacia o null.
     *
     * @param descripcion
     * @return true si la descripcion pedida cumple con la validacion,false en
     * caso contrario
     */
    private boolean descripcionInvalida(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
        return true;
        }
        
        if (SEPARADOR != null && descripcion.contains(SEPARADOR)) {
        return true;
        }
        
        return false;
    }

    /**
     * Valida que el precio sea mayor que 0.
     *
     * @param precio
     * @returntrue en caso de que el precio cumpla con la validacion,false en
     * caso contrario
     */
    private boolean precioInvalido(float precio) {
        return precio <= 0;
    }

    /**
     * Valida que categoria no es null.
     *
     * @param categoria
     * @return true en caso de que la categoria sea valida,false en caso
     * contrario
     */
    private boolean categoriaInvalida(Categoria categoria) {
        if (categoria == null) {
            return true;
        }
        return false;
    }

    /**
     * Valida que estado no es null.
     *
     * @param estado
     * @return true si el estado es valido,false en caso contrario
     */
    private boolean estadoInvalido(Estado estado) {
        if (estado == null) {
            return true;
        }
        return false;
    }

    /**
     * Ordena los productos por categoria y luego alfabéticamente por
     * descripción.
     */
    Comparator<Producto> ordenarProductos = (p1, p2) -> {
        int ordenarPorCategoria = p1.verCategoria().compareTo(p2.verCategoria());
        if (ordenarPorCategoria != 0) {
            return ordenarPorCategoria;
        }
        return p1.verDescripcion().compareTo(p2.verDescripcion());
    };

    /**
     * Comprueba si un archivo existe, si no existe lo crea.
     */
    private void crearArchivoSiNoExiste() {
        File archivo = new File(ARCHIVO_PRODUCTOS);
        try {
            if (!archivo.exists()) {
                if (archivo.createNewFile()) {
                    System.out.println(CREACION_OK);
                }

            }
        } catch (IOException e) {

            System.out.println(CREACION_ERROR);
        }
    }
}
