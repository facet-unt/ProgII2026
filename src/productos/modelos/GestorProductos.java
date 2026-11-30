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

    List<Producto> productos = new ArrayList<>();
    //Variable de clase privada
    private static GestorProductos gestor;
    //Constantes
    private static final String ARCHIVO_PRODUCTOS = "productos.txt";
    private final static String SEPARADOR = ",";

    //Contructor privado
    private GestorProductos() {
        productos = new ArrayList<>();
        crearArchivoSiNoExiste();
        leerProductosEnArchivo();
    }

    //Metodo de clase publico
    public static GestorProductos instanciar() {
        if (gestor == null) {
            gestor = new GestorProductos();
        }
        return gestor;
    }

    /**
     * Crea un nuevo producto, devolviendo una cadena con el resultado
     *
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return
     */
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        for (Producto p : productos) {
            if (p.verCodigo() == codigo) {
                return PRODUCTOS_DUPLICADOS;
            }
        }

        if (codigoInvalido(codigo)) {
            return ERROR_CODIGO;
        }

        if (desripcionInvalida(descripcion)) {
            return ERROR_DESCRIPCION;
        }

        if (precioInvalido(precio)) {
            return ERROR_PRECIO;
        }

        if (categoriaInvalida(categoria)) {
            return ERROR_CATEGORIA;
        }

        if (estadoInavlido(estado)) {
            return ERROR_ESTADO;
        }
        Producto nuevoProducto = new Producto(codigo, descripcion, categoria, estado, precio);
        productos.add(nuevoProducto);
        guardarProductosEnArchivo();
        return EXITO;
    }

    /**
     * Modifica un producto, devolviendo una cadena con el resultado de la
     * operacion.
     *
     * @param productoAModificar
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return
     */
    @Override
    public String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (!productos.contains(productoAModificar)) {
            return PRODUCTO_INEXISTENTE;
        }

        if (codigoInvalido(codigo)) {
            return ERROR_CODIGO;
        }

        if (desripcionInvalida(descripcion)) {
            return ERROR_DESCRIPCION;
        }
        if (precioInvalido(precio)) {
            return ERROR_PRECIO;
        }
        if (categoriaInvalida(categoria)) {
            return ERROR_CATEGORIA;
        }
        if (estadoInavlido(estado)) {
            return ERROR_ESTADO;
        }

        productoAModificar.asignarDescripcion(descripcion);
        productoAModificar.asignarPrecio(precio);
        productoAModificar.asignarCategoria(categoria);
        productoAModificar.asignarEstado(estado);

        guardarProductosEnArchivo();
        return EXITO;
    }

    /**
     * Devuelve todos los productos ordenados por categoría y luego
     * alfabeticamente por la descripción.
     *
     * @return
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
     * @return
     */
    @Override
    public List<Producto> buscarProductos(String descripcion) {
        List<Producto> productosPorDescripcion = new ArrayList<>();
        for (Producto p : productos) {
            if (p.verDescripcion().contains(descripcion)) {
                productosPorDescripcion.add(p);
            }
        }
        Collections.sort(productosPorDescripcion, ordenarProductos);
        return productosPorDescripcion;
    }

    /**
     * Borra un producto siempre y cuando no haya pedidos con el mismo. Devuelve
     * una cadena con el resultado de la operación.
     *
     * @param producto
     * @return
     */
    @Override
    public String borrarProducto(Producto producto) {
        if (producto == null || !productos.contains(producto)) {
            return PRODUCTO_INEXISTENTE;
        }
        if (GestorPedidos.instanciar().hayPedidosConEsteProducto(producto)) {
            return ERROR_ELIMINAR;
        }
        productos.remove(producto);
        guardarProductosEnArchivo();
        return EXITO;
    }

    /**
     * Devuelve true si existe el producto especificado, false en caso contrario
     *
     * @param producto
     * @return
     */
    @Override
    public boolean existeEsteProducto(Producto producto) {
        return productos.contains(producto);
    }

    /**
     * Devuelve los productos con la categoria especificada
     *
     * @param categoria
     * @return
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

    //Métodos p/persistencia 
    /**
     * Lee cada linea de un archivo, convierte los datos correspondientes y crea
     * un objeto de tipo Producto y lo agrega a la coleccion. Método para
     * mantener sincronizado el archivo y la lista al arrancar el programa.
     */
    private void leerProductosEnArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PRODUCTOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(SEPARADOR);
               
                int codigo = Integer.parseInt(datos[0]);
                String descripcion = datos[1];
                Categoria categoria = Categoria.valueOf(datos[2]);
                Estado estado = Estado.valueOf(datos[3]);
                float precio = Float.parseFloat(datos[4]);

                Producto p = new Producto(codigo, descripcion, categoria, estado, precio);
                productos.add(p);
            }
        } catch (IOException e) {
            //CAMBIAR
            System.out.println("Error");
        }
    }

    /**
     * Guarda todos los productos de la lista en el archivo. Sobrescribe el
     * contenido existente cada vez que se llama al metodo.
     */
    private void guardarProductosEnArchivo() {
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
        } catch (IOException e) {
            //CAMBIAR
            System.out.println("Error");
        }
    }

    //Metodos auxiliares.
    /**
     * Obtiene el producto con el codigo especificado. Si no hay un producto con
     * ese codigo, devuelve null
     *
     * @param codigo
     * @return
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
     * Valida que el codigo sea un entero positivo. Si el codigo no cumple con
     * la validacion devuelve true, caso contrario false.
     *
     * @param codigo
     * @return
     */
    private boolean codigoInvalido(int codigo) {
        if (codigo <= 0) {
            return true;
        }
        return false;
    }

    /**
     * Valida que la descripción no sea una cadena vacia o null. Si el String no
     * cumple con la validacion devuelve true, caso contrario false.
     *
     * @param descripcion
     * @return
     */
    private boolean desripcionInvalida(String descripcion) {
        if (descripcion == null || descripcion.isEmpty()) {
            return true;
        }
        return false;
    }

    /**
     * Valida que el precio sea mayor que 0. Si el precio no cumple con la
     * validacion devuelve true, caso contrario false.
     *
     * @param precio
     * @return
     */
    private boolean precioInvalido(float precio) {
        if (precio <= 0) {
            return true;
        }
        return false;
    }

    /**
     * Valida que categoria no es null. Si la categoria no cumple con la
     * validacion devuelve true, caso contrario false.
     *
     * @param categoria
     * @return
     */
    private boolean categoriaInvalida(Categoria categoria) {
        if (categoria == null) {
            return true;
        }
        return false;
    }

    /**
     * Valida que estado no es null. Si el estado no cumple con la validacion
     * devuelve true, caso contrario false.
     *
     * @param estado
     * @return
     */
    private boolean estadoInavlido(Estado estado) {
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
     * Comprobar si un archivo existe, si no existe lo crea.
     */
    private void crearArchivoSiNoExiste() {
        File archivo = new File(ARCHIVO_PRODUCTOS);
        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            //CAMBIAR
            System.out.println("Error al crear archivp");
        }
    }
}
