/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorPedidos;
import interfaces.IGestorProductos;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import pedidos.modelos.GestorPedidos;
import java.util.Comparator;

/**
 *
 * @author ramayo
 */
public class GestorProductos implements IGestorProductos {
    private static final String ERROR_BORRADO = "No se puede borrar el producto porque hay pedidos con el mismo";

    private List<Producto> lista = new ArrayList<>();
    private String validacion;

    // Comparator para ordenar el menú por categoría y luego alfabéticamente por descripción
    private final Comparator<Producto> compCategoriaDescripcion = new Comparator<Producto>() {
        @Override
        public int compare(Producto p1, Producto p2) {
            int res = p1.verCategoria().compareTo(p2.verCategoria());
            if (res == 0) {
                return p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
            }
            return res;
        }
    };

    //<editor-fold defaultstate="collapsed" desc="Patrón Singleton">
    private static GestorProductos gestor;

    /**
     * Costructor de clase GestorProductos
     */
    private GestorProductos() {
    }

    /**
     * Patron Singletone
     * @return Un Gestor.
     */
    public static GestorProductos instanciar() {
        if (gestor == null) {
            gestor = new GestorProductos();
        }
        return gestor;
    }
    //</editor-fold>

    /**
     * Crea un producto luego de recibir que los datos entregados sean validos.
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        validacion = validarProducto(codigo, descripcion, precio, categoria, estado);
        if (validacion.equals(VALIDACION_EXITO)) {
            if (existeDescripcion(descripcion, null)) {
                return ERROR_DESCRIPCION;
            }
            Producto p = new Producto(codigo, descripcion, precio, categoria, estado);
            if (lista.contains(p)) {
                return PRODUCTOS_DUPLICADOS;
            } else {
                lista.add(p);
                return EXITO;
            }
        } else {
            return validacion;
        }
    }

    /**
     * Modifica un producto con las nuevas características dadas.
     * No modifica el código, utiliza el que usaba el anterior producto.
     * @param productoAModificar
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String modificarProducto(Producto productoAModificar, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (existeEsteProducto(productoAModificar)) {
            validacion = validarProducto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
            if (validacion.equals(VALIDACION_EXITO)) {
                if (existeDescripcion(descripcion, productoAModificar)) {
                    return ERROR_DESCRIPCION;
                }
                int indice = lista.indexOf(productoAModificar);
                Producto p = new Producto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
                lista.set(indice, p);
                return EXITO;
            } else {
                return validacion;
            }
        } else {
            return PRODUCTO_INEXISTENTE;
        }
    }

    /**
     * Muestra la lista de productos ordenada por categoría y descripción
     * @return un ArrayList con los productos.
     */
    @Override
    public List<Producto> menu() {
        Collections.sort(lista, compCategoriaDescripcion);
        return lista;
    }

    /**
     * Busca productos según la descripción (nombre). Si está vacío devuelve todos ordenados.
     * @param descripcion
     * @return devuelve una lista de aquellos que conciden parcial o totalmente con la busqueda.
     */
    @Override
    public List<Producto> buscarProductos(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return menu();
        }
        List<Producto> productosPorDescripcion = new ArrayList<>();
        String desc = descripcion.toLowerCase();
        for (Producto p : lista) {
            String descripcionMinuscula = p.verDescripcion().toLowerCase();
            if (descripcionMinuscula.contains(desc)) {
                productosPorDescripcion.add(p);
            }
        }
        if (productosPorDescripcion.isEmpty()) {
            System.out.println(PRODUCTO_INEXISTENTE);
        }
        Collections.sort(productosPorDescripcion, compCategoriaDescripcion);
        return productosPorDescripcion;
    }

    /**
     * Verifica si existe en la lista de productos el producto buscado.
     * @param producto
     * @return Boolean con respuesta a la pregunta: ¿Está este producto en su inventario?
     */
    @Override
    public boolean existeEsteProducto(Producto producto) {
        if (producto == null) {
            return false;
        }
        return lista.contains(producto);
    }

    /**
     * Filtro para la lista de productos, para buscar según la categoría de los productos.
     * @param categoria
     * @return ArrayList con los productos filtrados por la categoria buscada
     */
    @Override
    public List<Producto> verProductosPorCategoria(Categoria categoria) {
        List<Producto> productosPorCategoria = new ArrayList<>();
        if (categoria != null) {
            for (Producto p : lista) {
                if (p.verCategoria() == categoria) {
                    productosPorCategoria.add(p);
                }
            }
            if (productosPorCategoria.isEmpty()) {
                System.out.println(PRODUCTO_INEXISTENTE);
            }
            // Ordena alfabéticamente por descripción usando el compareTo de Producto
            Collections.sort(productosPorCategoria);
        } else {
            System.out.println(ERROR_CATEGORIA);
        }
        return productosPorCategoria;
    }

    /**
     * Verifica en la lista de productos si se encuentra el que corresponda con el codigo brindado.
     * @param codigo del producto.
     * @return Producto que coincida con código brindado.
     */
    @Override
    public Producto obtenerProducto(Integer codigo) {
        if (codigo != null && codigo > 0) {
            for (Producto p : lista) {
                if (p.verCodigo() == codigo) {
                    return p;
                }
            }
        } else {
            System.out.println(ERROR_CODIGO);
        }
        return null;
    }

    /**
     * Borra un producto de la lista verificando que no pertenezca a ningún pedido.
     * @param producto a borrar.
     * @return String con mensaje de error o exito de la operación.
     */
    @Override
    public String borrarProducto(Producto producto) {
        if (existeEsteProducto(producto)) {
            IGestorPedidos gp = GestorPedidos.instanciar();
            if (!(gp.hayPedidosConEsteProducto(producto))) {
                lista.remove(producto);
                return EXITO_BORRAR;
            } else {
                return ERROR_BORRADO;
            }
        } else {
            return PRODUCTO_INEXISTENTE;
        }
    }

    /**
     * Controla que no existan dos productos con la misma descripción (excluyendo el que se está modificando)
     */
    private boolean existeDescripcion(String descripcion, Producto productoExcluido) {
        if (descripcion == null) {
            return false;
        }
        String descNormalizada = descripcion.trim();
        for (Producto p : lista) {
            if (productoExcluido == null || !p.equals(productoExcluido)) {
                if (p.verDescripcion() != null && p.verDescripcion().equalsIgnoreCase(descNormalizada)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifica que los datos brindados cumplan las reglas antes de crear o modificar un producto
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado
     * @return String con mensaje de error o exito de la operación.
     */
    private String validarProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (codigo <= 0) {
            return ERROR_CODIGO;
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return ERROR_DESCRIPCION;
        }
        if (precio <= 0) {
            return ERROR_PRECIO;
        }
        if (categoria == null) {
            return ERROR_CATEGORIA;
        }
        if (estado == null) {
            return ERROR_ESTADO;
        }
        return VALIDACION_EXITO;
    }
    
    /*
    *Busca en todo el ArrayList de productos, productos en estado 'DISPONIBLE'
    *y regresa una lista con ellos.
    */
    public List<Producto> verProductosDisponibles() {
        List<Producto> disponibles = new ArrayList<>();

        for (Producto p : lista) {
            if (p.verEstado() == Estado.DISPONIBLE) {
                disponibles.add(p);
            }
        }

        return disponibles;
    }
}