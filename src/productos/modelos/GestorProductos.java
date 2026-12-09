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
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 * Gestiona el alta, baja, modificación, consulta y persistencia en archivo de
 * texto de los {@link Producto productos} del sistema.
 * <p>
 * Implementa {@link IGestorProductos} aplicando el patrón Singleton y mantiene
 * sincronizada la lista en memoria con el archivo definido en
 * {@link #BASE_DE_DATOS}.
 *
 * @author homep
 */
public class GestorProductos implements IGestorProductos {

    private static final String BASE_DE_DATOS = "./src/media/productos.txt";
    private static final String DIR = "./src/media";
    private static final String LECTURA_OK = "Se pudieron leer los productos";
    private static final String LECTURA_ERROR = "Error al leer los productos";
    private static final String CREACION_OK = "Se pudo crear el archivo de productos";
    private static final String CREACION_ERROR = "Error al crear el archivo de productos";
    private static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    private static final String ESCRITURA_ERROR = "Error al guardar los productos";
    private static final String ERROR_PROD_EN_PED = "No se puede borrar el producto porque hay pedidos con el mismo";

    /**
     * Lista en memoria que almacena los productos registrados.
     */
    private final List<Producto> productos = new ArrayList<>();

    /**
     * Comparador que ordena productos por {@link Categoria} y luego por
     * descripción sin distinguir mayúsculas.
     */
    private final Comparator<Producto> comparadorCatyDescr = (p1, p2) -> {
        int compCategoria = p1.verCategoria().compareTo(p2.verCategoria());
        if (compCategoria != 0) {
            return compCategoria;
        }

        return p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
    };

    /**
     * Comparador que ordena productos alfabéticamente por descripción sin
     * distinguir mayúsculas.
     */
    private final Comparator<Producto> comparadorDescripcion = Comparator.comparing(Producto::verDescripcion, String.CASE_INSENSITIVE_ORDER);

    /**
     * Comparador que ordena productos de forma ascendente por código.
     */
    private final Comparator<Producto> comparadorCodigo = Comparator.comparing(Producto::verCodigo);

    /**
     * Referencia al gestor de pedidos utilizada para validar dependencias antes
     * de eliminar productos.
     */
    private final IGestorPedidos gestorPedidos = GestorPedidos.instanciar();

    //=============================
    //      Singleton
    //=============================
    /**
     * Instancia única de {@link GestorProductos} creada de forma anticipada.
     */
    private static final GestorProductos instancia = new GestorProductos();

    /**
     * Inicializa la instancia única del gestor cargando los productos
     * persistidos desde el archivo de texto en la lista en memoria.
     */
    private GestorProductos() {
        obtenerProductosdesdeTXT(productos);
    }

    ;
    /**
     * Obtiene la instancia única de {@link GestorProductos}.
     *
     * @return instancia única del gestor de productos
     */
    public static GestorProductos instanciar() {
        return instancia;
    }

    //==============================
    //          Metodos
    //==============================
    /**
     * Valida los datos requeridos para crear o modificar un {@link Producto}.
     *
     * @param codigo identificador numérico del producto, que debe ser positivo
     * @param descripcion descripción del producto, no {@code null}, no vacía y
     * sin {@link Producto#SEPARADOR}
     * @param precio precio unitario, que debe ser positivo
     * @param categoria {@link Categoria} del producto, no {@code null}
     * @param estado {@link Estado} del producto, no {@code null}
     * @return {@link #VALIDACION_EXITO} si todos los datos son válidos, o la
     * constante de error correspondiente
     */
    private String corroborarDatos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (codigo <= 0) {
            return ERROR_CODIGO;
        }
        if ((descripcion == null || (descripcion.isBlank() || descripcion.contains(Producto.SEPARADOR)))) {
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
     * {@inheritDoc}
     * <p>
     * Persiste el alta en {@link #BASE_DE_DATOS} y revierte la inserción en
     * memoria si se produce un error de escritura.
     */
    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        String escritura;
        String proceso = corroborarDatos(codigo, descripcion, precio, categoria, estado);
        if (proceso.equals(VALIDACION_EXITO)) {
            Producto p = new Producto(codigo, descripcion, categoria, estado, precio);
            if (productos.contains(p)) {
                return PRODUCTOS_DUPLICADOS;
            }
            productos.add(p);
            escritura = this.subirProductos();
            if (escritura.equals(ESCRITURA_ERROR)) {
                productos.remove(p);
                return ESCRITURA_ERROR;
            }
            return EXITO;
        }
        return proceso;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Actualiza la instancia registrada en memoria, sincroniza los cambios en
     * {@link #BASE_DE_DATOS} y restaura los valores previos si falla la
     * escritura.
     */
    @Override
    public String modificarProducto(Producto productoAModificar, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (productoAModificar == null || !productos.contains(productoAModificar)) {
            return PRODUCTO_INEXISTENTE;
        }
        String proceso = corroborarDatos(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
        if (!proceso.equals(VALIDACION_EXITO)) {
            return proceso;
        }

        Producto p = productos.get(productos.indexOf(productoAModificar));
        String descAnterior = p.verDescripcion();
        float precioAnterior = p.verPrecio();
        Categoria catAnterior = p.verCategoria();
        Estado estAnterior = p.verEstado();

        p.asignarDescripcion(descripcion);
        p.asignarPrecio(precio);
        p.asignarCategoria(categoria);
        p.asignarEstado(estado);

        if (this.subirProductos().equals(ESCRITURA_ERROR)) {
            p.asignarDescripcion(descAnterior);
            p.asignarPrecio(precioAnterior);
            p.asignarCategoria(catAnterior);
            p.asignarEstado(estAnterior);
            return ESCRITURA_ERROR;
        }
        return EXITO;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> menu() {
        List<Producto> resultado = new ArrayList<>(productos);
        Collections.sort(resultado, comparadorCatyDescr);
        return resultado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> buscarProductos(String descripcion) {
        List<Producto> productosEncontrados = new ArrayList<>();
        if (descripcion == null) {
            return productosEncontrados;
        }
        for (Producto p : productos) {
            if ((p.verDescripcion() != null && p.verDescripcion().toLowerCase().contains(descripcion.toLowerCase()))) {
                productosEncontrados.add(p);
            }
        }
        Collections.sort(productosEncontrados, comparadorCatyDescr);
        return productosEncontrados;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existeEsteProducto(Producto producto) {
        return productos.contains(producto);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Producto> verProductosPorCategoria(Categoria categoria) {
        List<Producto> productosEncontrados = new ArrayList<>();
        if (categoria == null) {
            return productosEncontrados;
        }
        for (Producto p : productos) {
            if (p.verCategoria() == categoria) {
                productosEncontrados.add(p);
            }
        }
        Collections.sort(productosEncontrados, comparadorDescripcion);
        return productosEncontrados;
    }

    /**
     * Devuelve los productos registrados cuyo estado coincide con el indicado,
     * ordenados alfabéticamente por descripción.
     *
     * @param estado {@link Estado} por el cual filtrar
     * @return lista de {@link Producto productos} con ese estado, o lista vacía
     * si {@code estado} es {@code null}
     */
    public List<Producto> verProductosPorEstado(Estado estado) {
        List<Producto> productosEncontrados = new ArrayList<>();
        if (estado == null) {
            return productosEncontrados;
        }
        for (Producto p : productos) {
            if (p.verEstado() == estado) {
                productosEncontrados.add(p);
            }
        }
        Collections.sort(productosEncontrados, comparadorDescripcion);
        return productosEncontrados;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Producto obtenerProducto(Integer codigo) {
        for (Producto p : productos) {
            if (codigo != null && p.verCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Actualiza {@link #BASE_DE_DATOS} tras eliminar el producto y revierte la
     * baja en memoria si falla la escritura.
     */
    @Override
    public String borrarProducto(Producto producto) {
        if (producto == null || !this.productos.contains(producto)) {
            return PRODUCTO_INEXISTENTE;

        }
        if (this.gestorPedidos.hayPedidosConEsteProducto(producto)) {
            return ERROR_PROD_EN_PED;
        }

        this.productos.remove(producto);
        if (this.subirProductos().equals(ESCRITURA_ERROR)) {
            this.productos.add(producto);
            return ESCRITURA_ERROR;
        }
        return EXITO_BORRAR;
    }

    /**
     * Lee los productos almacenados en {@link #BASE_DE_DATOS} utilizando un
     * buffer y los carga en la lista indicada.
     * <p>
     * Si el archivo no existe, crea el directorio {@link #DIR} (en caso
     * necesario) y genera un archivo vacío.
     *
     * @param prods lista donde se cargarán los productos leídos desde el
     * archivo
     * @return la lista recibida, cargada con los productos válidos encontrados
     */
    public List<Producto> obtenerProductosdesdeTXT(List<Producto> prods) {
        File f = new File(BASE_DE_DATOS);
        if (f.exists()) {
            prods.clear();
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.isBlank()) {
                        Producto p = Producto.desconcatenar(linea);
                        if (p != null) {
                            prods.add(p);
                        }
                    }
                }
                System.out.println(LECTURA_OK);
            } catch (IOException ex) {
                System.out.println(LECTURA_ERROR);
            }
        } else {
            try {
                File dir = new File(DIR);
                if (!dir.exists()) {
                    dir.mkdir();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
            } catch (IOException ex) {
                System.out.println(CREACION_ERROR);
            }
        }
        return prods;

    }

    /**
     * Ordena la lista de productos por código y sobrescribe
     * {@link #BASE_DE_DATOS} utilizando un buffer de escritura.
     *
     * @return {@link #ESCRITURA_OK} si el archivo se guardó correctamente;
     * {@link #ESCRITURA_ERROR} si ocurrió un error de entrada/salida
     */
    public String subirProductos() {
        File f = new File(BASE_DE_DATOS);
        Collections.sort(productos, comparadorCodigo);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            for (Producto p : productos) {
                bw.write(p.concatenar());
                bw.newLine();
            }
            return ESCRITURA_OK;
        } catch (IOException ex) {
            return ESCRITURA_ERROR;
        }
    }

    /**
     * Devuelve la lista interna de productos registrados en memoria.
     *
     * @return lista de {@link Producto productos} registrados
     */
    public List<Producto> verProductos() {
        return this.productos;
    }
}
