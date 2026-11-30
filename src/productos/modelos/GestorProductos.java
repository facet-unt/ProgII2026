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

    private GestorProductos() {
        // Carga los productos del archivo en memoria una única vez al instanciar el gestor
        this.respuestaArchivo = leerArchivo();
    }

    public static GestorProductos instanciar() {
        if (gestor == null) {
            gestor = new GestorProductos();
        }
        return gestor;
    }
    //</editor-fold>

    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        validacion = validarProducto(codigo, descripcion, precio, categoria, estado);
        if (validacion.equals(VALIDACION_EXITO)) {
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

    @Override
    public String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (existeEsteProducto(productoAModificar)) {
            validacion = validarProducto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
            if (validacion.equals(VALIDACION_EXITO)) {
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

    @Override
    public List<Producto> menu() {
        // Resuelve la consulta directamente desde la lista en memoria ordenada por categoría y descripción
        Collections.sort(lista, compCategoriaDescripcion);
        return lista;
    }

    @Override
    public List<Producto> buscarProductos(String descripcion) {
        List<Producto> productosPorDescripcion = new ArrayList<>();
        if (descripcion != null && !descripcion.trim().isEmpty()) {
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
        } else {
            System.out.println(ERROR_DESCRIPCION);
        }
        return productosPorDescripcion;
    }

    @Override
    public boolean existeEsteProducto(Producto producto) {
        if (producto == null) {
            return false;
        }
        return lista.contains(producto);
    }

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

    @Override
    public String borrarProducto(Producto producto) {
        if (existeEsteProducto(producto)) {
            IGestorPedidos gp = GestorPedidos.instanciar();
            // Verifica que el producto no esté en ningún pedido antes de eliminar
            if (!(gp.hayPedidosConEsteProducto(producto))) {
                lista.remove(producto);
                respuestaArchivo = modificarArchivo();
                if (respuestaArchivo.equals(ESCRITURA_OK)) {
                    return EXITO;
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

    // Verifica que los atributos cumplan las reglas del negocio antes de crear o modificar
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

    // Crea el archivo físico en disco si todavía no existe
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

    // Sobrescribe el archivo con toda la lista actual usando buffer y cierre automático de stream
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

    // Lee el archivo línea por línea con buffer y reconstruye los objetos Producto en memoria
    private String leerArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            List<Producto> listaLeidos = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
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