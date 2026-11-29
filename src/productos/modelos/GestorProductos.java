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

    //<editor-fold defaultstate="collapsed" desc="Patrón Singleton">
    private static GestorProductos gestor;

    private GestorProductos() {
        this.respuestaArchivo = leerArchivo();
    }

    public static GestorProductos instanciar() {
        if (gestor == null) {
            gestor = new GestorProductos();
        }
        return gestor;
    }
    //</editor-fold>
    
    //Verifica que los datos ingresados sean válidos según enunciado
    private String validarProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        if(codigo <= 0){
            return ERROR_CODIGO;
        }
        if(descripcion == null || descripcion.trim().isEmpty()){
            return ERROR_DESCRIPCION;
        }
        if(precio <= 0){
            return ERROR_PRECIO;
        }
        if(categoria == null){
            return ERROR_CATEGORIA;
        }
        if(estado == null){
            return ERROR_ESTADO;
        }
        return VALIDACION_EXITO;
    }
    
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

    private String modificarArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                for (Producto p : lista) {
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

    private String leerArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            List<Producto> listaLeidos = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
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
                return LECTURA_ERROR;
            }
        } else {
            return CREACION_ERROR;
        }
    }
    
    private final Comparator<Producto> compCategoriaDescripcion = new Comparator<Producto>(){
        @Override
        public int compare(Producto p1, Producto p2) {
            int res = p1.verCategoria().compareTo(p2.verCategoria());
            if (res == 0) {
                return p1.verDescripcion().compareToIgnoreCase(p2.verDescripcion());
            }
            return res;
        }
    };
    
//Crea un nuevo producto, devolviendo una cadena con el resultado de la operación 
    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        validacion=validarProducto(codigo, descripcion, precio, categoria, estado);
        if (validacion.equals(VALIDACION_EXITO)){
            respuestaArchivo=leerArchivo();
            if(respuestaArchivo.equals(LECTURA_OK)){
                Producto p = new Producto(codigo, descripcion, precio, categoria, estado);
                if(lista.contains(p)){  
                    return PRODUCTOS_DUPLICADOS;
                }
                else{
                    lista.add(p);
                    respuestaArchivo=modificarArchivo();
                    if(respuestaArchivo.equals(ESCRITURA_OK))
                        return EXITO;
                    else return respuestaArchivo;
                }
            }
            else return respuestaArchivo; 
            }
        else return validacion;
    }

    //Modifica un producto, devolviendo una cadena con el resultado de la operación
    @Override
    public String modificarProducto(Producto productoAModificar,int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        if(existeEsteProducto(productoAModificar)){
            validacion = validarProducto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
            if(validacion.equals(VALIDACION_EXITO)){
                respuestaArchivo=leerArchivo();
                if(respuestaArchivo.equals(LECTURA_OK)){
                    int indice = lista.indexOf(productoAModificar);
                    Producto p = new Producto(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
                    lista.set(indice, p);
                    respuestaArchivo=modificarArchivo();
                    if(respuestaArchivo.equals(ESCRITURA_OK))
                        return EXITO;
                    else return respuestaArchivo;
                }
                else return respuestaArchivo; 
            }
            else return validacion;
        }
        else return PRODUCTO_INEXISTENTE;
    }
    
    // Devuelve todos los productos.
    @Override
    public List<Producto> menu(){
        respuestaArchivo=leerArchivo();
        if(respuestaArchivo.equals(LECTURA_OK)){
            Collections.sort(lista, compCategoriaDescripcion);
            return lista;
        }
        else{
            System.out.println(respuestaArchivo);
            return null;
        }
    }
    
    //Busca los productos cuya descripción coincida, total o parcialmente, con la especificada
    @Override
    public List<Producto> buscarProductos(String descripcion) {
        List<Producto> productosPorDescripcion = new ArrayList<>();
            if (descripcion != null && !descripcion.trim().isEmpty()) {
                respuestaArchivo=leerArchivo();
                if(respuestaArchivo.equals(LECTURA_OK)){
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
                }
                else System.out.println(respuestaArchivo);
            } else 
                System.out.println(ERROR_DESCRIPCION);
        return productosPorDescripcion;
    }
    
    //Devuelve true si existe el producto especificado, false en caso contrario
    @Override
    public boolean existeEsteProducto(Producto producto){
        respuestaArchivo=leerArchivo();
        if(respuestaArchivo.equals(LECTURA_OK))
            return lista.contains(producto);
        else{
            System.out.println(respuestaArchivo);
            return false;
        }
        
    }
    
    //Devuelve los productos con la categoría especificada
    @Override
    public List<Producto> verProductosPorCategoria(Categoria categoria) {
    List<Producto> productosPorCategoria = new ArrayList<>();
    if (categoria != null) {
        respuestaArchivo=leerArchivo();
        if(respuestaArchivo.equals(LECTURA_OK)){
            System.out.println(respuestaArchivo);
            for (Producto p : lista) {
                if (p.verCategoria() == categoria) {
                    productosPorCategoria.add(p);
                }
            }
            if (productosPorCategoria.isEmpty()) {
                System.out.println(PRODUCTO_INEXISTENTE);
            }
            Collections.sort(productosPorCategoria); // usa el compareTo de Producto
        }
        else
            System.out.println(respuestaArchivo);
    }
    else 
        System.out.println(ERROR_CATEGORIA);
    return productosPorCategoria;
}
    
    //Obtiene el producto con el código especificado. Si no hay un producto con ese código, devuelve null
    @Override
    public Producto obtenerProducto(Integer codigo){
        if(codigo!=null&&codigo>0){
            respuestaArchivo=leerArchivo();
            if(respuestaArchivo.equals(LECTURA_OK)){
                for(Producto p: lista){
                    if(p.verCodigo() == codigo){
                        return p;
                    }
                }
            }
            else System.out.println(respuestaArchivo);
        }
        else System.out.println(ERROR_CODIGO);
        return null;
    }

    @Override
    public String borrarProducto(Producto producto) {
        if(lista.contains(producto)){
            respuestaArchivo=leerArchivo();
            if(respuestaArchivo.equals(LECTURA_OK)){
                IGestorPedidos gp=GestorPedidos.instanciar(); //Busca donde está el pedido al que pertenece el producto
                if(!(gp.hayPedidosConEsteProducto(producto))){
                    respuestaArchivo=modificarArchivo();
                    if(respuestaArchivo.equals(ESCRITURA_OK)){
                        lista.remove(producto);
                        return EXITO;
                    }
                    else return respuestaArchivo; 
                }
                else return ERROR_BORRADO;
            }
            return respuestaArchivo;
        }
        else return PRODUCTO_INEXISTENTE;
    }
    
    
}
//Revisar mejor en qué partes recibe, o modifica la lista del archivo. Se pede seguir utilizando el arrraylist?
//