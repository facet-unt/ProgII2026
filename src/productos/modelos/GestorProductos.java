/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorPedidos;
import interfaces.IGestorProductos;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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
    private static final String NOMBRE_ARCHIVO = "Lista de productos.txt";
    private static final String SEPARADOR = ";";

    //Como no podemos tocar el paquete interfaces, definimos las constantes de archivo y borrrado como private static final
    private static final String ERROR_BORRADO = "No se puede borrar el producto porque hay pedidos con el mismo";
    private static final String LECTURA_ERROR = "Error al leer los productos";
    private static final String CREACION_ERROR = "Error al crear el archivo de productos";
    private static final String LECTURA_OK = "Se pudieron leer los productos";
    private static final String CREACION_OK = "Se pudo crear el archivo de productos";
    private static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    private static final String ESCRITURA_ERROR = "Error al guardar los productos";

    private final File archivo = new File(NOMBRE_ARCHIVO);
    private List<Producto> lista = new ArrayList<>();
    private String validacion;
    private String respuestaArchivo;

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
     * solo se encarga de que al inicializarse se copie el contenido del archivo con los productos
     */
    private GestorProductos() {
        // Carga los productos del archivo en memoria una única vez al instanciar el gestor
        this.respuestaArchivo = leerArchivo();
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
     * Crea un producto luego de recibir que los datos entregados sean validos y luego lo sube al archivo.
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
                respuestaArchivo = modificarArchivo();
                if (respuestaArchivo.equals(ESCRITURA_OK)) {
                    return EXITO;
                } else {
                    // Si falla la escritura en disco, revierte el alta en memoria para mantener sincronización
                    lista.remove(p);
                    return respuestaArchivo;
                }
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
                Producto anterior = lista.get(indice);
                Producto p = new Producto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
                lista.set(indice, p);
                respuestaArchivo = modificarArchivo();
                if (respuestaArchivo.equals(ESCRITURA_OK)) {
                    return EXITO;
                } else {
                    // Si falla el guardado en archivo, restaura el producto original en la lista
                    lista.set(indice, anterior);
                    return respuestaArchivo;
                }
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
                respuestaArchivo = modificarArchivo();
                if (respuestaArchivo.equals(ESCRITURA_OK)) {
                    return EXITO_BORRAR;
                } else {
                    lista.add(producto);
                    return respuestaArchivo;
                }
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

    /**
     * Crea el archivo físico en disco si todavía no existe
     * @return String con mensaje de error o exito de la operación.
     */
    private String crearArchivo() {
        try {
            if (!(archivo.exists())) {
                if (!(archivo.createNewFile())) {
                    return CREACION_ERROR;
                } else {
                    return CREACION_OK;
                }
            } else {
                return CREACION_OK;
            }
        } catch (IOException crearArchivo) {
            return CREACION_ERROR;
        }
    }

    /**
     * Sobrescribe el archivo con toda la lista actual de productos.
     * @return String con mensaje de error o exito de la operación.
     */
    private String modificarArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                for (Producto p : lista) {
                    // Se usa .name() en los enums para guardar el identificador exacto (ej. PLATO_PRINCIPAL)
                    bw.write(p.verCodigo() + SEPARADOR
                            + p.verDescripcion() + SEPARADOR
                            + p.verCategoria().name() + SEPARADOR
                            + p.verEstado().name() + SEPARADOR
                            + p.verPrecio());
                    bw.newLine();
                }
                return ESCRITURA_OK;
            } catch (IOException modificarArchivo) {
                return ESCRITURA_ERROR;
            }
        } else {
            return CREACION_ERROR;
        }
    }

    /**
     * Lee el archivo línea por línea con buffer y reconstruye los Productos en memoria, mediante un ArrayList.
     * @return String con mensaje de error o exito de la operación.
     */
    private String leerArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            List<Producto> listaLeidos = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.trim().isEmpty()) {
                        // Separa los campos de la línea usando el delimitador definido
                        String[] dato = linea.split(SEPARADOR);
                        int codigo = Integer.valueOf(dato[0]);
                        String descripcion = dato[1];
                        Categoria categoria = Categoria.valueOf(dato[2]);
                        Estado estado = Estado.valueOf(dato[3]);
                        float precio = Float.valueOf(dato[4]);

                        Producto p = new Producto(codigo, descripcion, precio, categoria, estado);
                        listaLeidos.add(p);
                    }
                }
                lista.clear();
                lista.addAll(listaLeidos);
                return LECTURA_OK;
            } catch (IOException | IllegalArgumentException leerArchivo) {
                // Captura tanto errores de lectura de disco como líneas con formato inválido
                return LECTURA_ERROR;
            }
        } else {
            return CREACION_ERROR;
        }
    }
}