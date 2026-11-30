package productos.modelos;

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
import java.util.Objects;
import pedidos.modelos.GestorPedidos;

public class GestorProductos implements IGestorProductos {
  private GestorProductos() {
    productos = new ArrayList<>();
    leerArchivo();
  };

  private void leerArchivo() {
    File archivo = new File(ARCHIVO_PRODUCTOS);
    if (!archivo.exists()) {
      try {
        archivo.createNewFile();
      } catch (IOException e) {
        System.out.println("ERROR: " + e.getLocalizedMessage());
      }
    } else {
      try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
        String linea;
        // Leer una linea por vez y crear un producto con cada una
        while ((linea = br.readLine()) != null) {
          if (!linea.trim().isEmpty()) {
            String[] datos = linea.split(SEPARADOR);
            int codigo = Integer.parseInt(datos[0]);
            String descripcion = datos[1];
            float precio = Float.parseFloat(datos[2]);
            Categoria categoria = Categoria.valueOf(datos[3]);
            Estado estado = Estado.valueOf(datos[4]);
            this.productos.add(new Producto(codigo, descripcion, categoria, estado, precio));
          }
        }
      } catch (IOException | IllegalArgumentException e) {
        System.out.println("ERROR: " + e.getLocalizedMessage());
      }
    }
  }

  private String guardarArchivo() {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PRODUCTOS))) {
      for (Producto p : this.productos) {
        bw.write(p.verCodigo() + SEPARADOR + p.verDescripcion() + SEPARADOR + p.verPrecio()
            + SEPARADOR + p.verCategoria().name() + SEPARADOR + p.verEstado().name());
        bw.newLine();
      }
      return ESCRITURA_OK;
    } catch (IOException e) {
      return ESCRITURA_ERROR;
    }
  }

  public static GestorProductos instanciar() {
    if (gestor == null) {
      gestor = new GestorProductos();
    }
    return gestor;
  }

  public String crearProducto(
      int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
    String validacion = validarProducto(codigo, descripcion, precio, categoria, estado);
    if (!validacion.equals(VALIDACION_EXITO)) {
      return validacion;
    }

    productos.add(new Producto(codigo, descripcion, categoria, estado, precio));
    System.out.println(guardarArchivo());

    return EXITO;
  }

  public String modificarProducto(Producto productoAModificar, int codigo, String descripcion,
      float precio, Categoria categoria, Estado estado) {
    if (productoAModificar == null) {
      return PRODUCTO_INEXISTENTE;
    }
    String validacion = validarProducto(codigo, descripcion, precio, categoria, estado);
    if (!validacion.equals(VALIDACION_EXITO)) {
      return validacion;
    }

    int indice = this.productos.indexOf(productoAModificar);
    // indexOf devuelve -1 si no encuentra lo solicitado
    if (indice == -1) {
      return PRODUCTO_INEXISTENTE;
    }

    this.productos.get(indice).asignarCategoria(categoria);
    this.productos.get(indice).asignarCodigo(codigo);
    this.productos.get(indice).asignarDescripcion(descripcion);
    this.productos.get(indice).asignarEstado(estado);
    this.productos.get(indice).asignarPrecio(precio);

    System.out.println(guardarArchivo());

    return EXITO;
  }

  public List<Producto> menu() {
    List<Producto> resultado = new ArrayList<>();
    resultado.addAll(this.productos);

    Comparator<Producto> catComp = (p1, p2) -> p1.verCategoria().compareTo(p2.verCategoria());
    Comparator<Producto> descComp =
        (p1, p2) -> p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
    Collections.sort(resultado, catComp.thenComparing(descComp));

    return resultado;
  }

  // Devuelve un arrayList con los productos que encajen con la descripcion dada.
  // Devuelve un arrayList vacio si no encuentra nada
  public List<Producto> buscarProductos(String descripcion) {
    List<Producto> resultado = new ArrayList<>();

    for (Producto p : this.productos) {
      if (p.verDescripcion().toLowerCase().contains(descripcion.toLowerCase())) {
        resultado.add(p);
      }
    }

    Comparator<Producto> catComp = (p1, p2) -> p1.verCategoria().compareTo(p2.verCategoria());
    Comparator<Producto> descComp =
        (p1, p2) -> p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
    Collections.sort(resultado, catComp.thenComparing(descComp));

    return resultado;
  }

  public boolean existeEsteProducto(Producto producto) {
    boolean resultado = false;

    if (this.productos.contains(producto)) {
      resultado = true;
    }

    return resultado;
  }

  public List<Producto> verProductosPorCategoria(Categoria categoria) {
    List<Producto> resultado = new ArrayList<>();

    for (Producto p : productos) {
      if (p.verCategoria().equals(categoria)) {
        resultado.add(p);
      }
    }

    Comparator<Producto> descComp =
        (p1, p2) -> p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
    Collections.sort(resultado, descComp);

    return resultado;
  }

  public Producto obtenerProducto(Integer codigo) {
    if (codigo == null) {
      return null;
    }

    Producto resultado = null;

    for (Producto p : productos) {
      if (Objects.equals(codigo, p.verCodigo())) {
        resultado = p;
      }
    }

    return resultado;
  }

  public String borrarProducto(Producto producto) {
    // Revisar primero que el producto no es nulo
    // y que se encuentre en el gestor
    if (producto == null) {
      return PRODUCTO_INEXISTENTE;
    }
    int indice = this.productos.indexOf(producto);
    if (indice == -1) {
      return PRODUCTO_INEXISTENTE;
    }

    // Si no es nulo y esta en el gestor, revisar
    // que no este en ningun pedido
    if (GestorPedidos.instanciar().hayPedidosConEsteProducto(producto)) {
      return ERROR_EN_PEDIDO;
    }

    // A esta altura se cumplen todos los requisitos de
    // validez para borrar, entonces borro
    this.productos.remove(producto);

    System.out.println(guardarArchivo());

    return BORRAR_EXITO;
  }

  // Revisa que:
  // -El codigo sea positivo
  // -La descripcion no sea nula o cadena vacia
  // -El precio es positivo
  // -El estado no sea nulo
  // -La categoria no sea nula
  private String validarProducto(
      int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
    if (codigo <= 0) {
      return ERROR_CODIGO;
    }
    if (descripcion == null || descripcion.isBlank()) {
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

    for (Producto p : productos) {
      if (p.verCodigo() == codigo) {
        return PRODUCTOS_DUPLICADOS;
      }
    }

    return VALIDACION_EXITO;
  }

  private List<Producto> productos;
  private static GestorProductos gestor;
  private static final String CREADO_CON_EXITO = "EL ARCHIVO FUE CREADO CON EXITO";
  private static final String ARCHIVO_PRODUCTOS = "productos.txt";
  private static final String SEPARADOR = ";";
}
