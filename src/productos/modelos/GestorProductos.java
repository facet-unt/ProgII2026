/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorPedidos;
import java.util.List;
import interfaces.IGestorProductos;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import pedidos.modelos.GestorPedidos;
/**
 *
 * @author Home
 */
public class GestorProductos implements IGestorProductos {
    
    private static GestorProductos gestor;
    private List<Producto> productos = new ArrayList<>();
    
    public static GestorProductos instanciar() {
        if (gestor == null){
         gestor = new GestorProductos(); 
         gestor.abrirArchivo();
        }
        return gestor;
    }

  private String verificarCampos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        if (codigo <= 0)
            return ERROR_CODIGO;
        if (descripcion == null || (descripcion.isEmpty()))
            return ERROR_DESCRIPCION;
        if (precio <= 0)
            return ERROR_PRECIO;
        if (categoria == null)
            return ERROR_CATEGORIA;
        if (estado == null)
            return ERROR_ESTADO;
        
        return VALIDACION_EXITO;
    }
@Override
    public String crearProducto(int codigo, String descripcion,float precio, Categoria categoria, Estado estado){
        String validacion = verificarCampos(codigo, descripcion, precio, categoria, estado);
        if (!validacion.equals(VALIDACION_EXITO)) {
            return validacion;
        }
        Producto producto = new Producto(codigo, descripcion.trim(), categoria, estado, precio);
        if (existeEsteProducto(producto)) {
            return PRODUCTOS_DUPLICADOS;
        }
        this.productos.add(producto);
        this.guardarArchivo();
        return EXITO;
    }

@Override
    public String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado) {
        if (productoAModificar == null || !existeEsteProducto(productoAModificar)) {
            return PRODUCTO_INEXISTENTE;
        }
        String validacion = verificarCampos(codigo, descripcion, precio, categoria, estado);
        if (!validacion.equals(VALIDACION_EXITO)) {
            return validacion;
        }
        if (productoAModificar.verCodigo() != codigo && obtenerProducto(codigo) != null) {
            return PRODUCTOS_DUPLICADOS;
        }
        productoAModificar.asignarCodigo(codigo);
        productoAModificar.asignarDescripcion(descripcion.trim());
        productoAModificar.asignarPrecio(precio);
        productoAModificar.asignarCategoria(categoria.toString());
        productoAModificar.asignarEstado(estado.toString());
        this.guardarArchivo();
        return EXITO;
    }
    
@Override  
    public List<Producto> menu(){
        CompCategoriaDesc c = new CompCategoriaDesc();
        Collections.sort(productos, c);
        return productos;
        
    }
 @Override   
    public List<Producto> buscarProductos(String descripcion){
        List<Producto> productosBuscados = new ArrayList<>();
        if (descripcion != null && !descripcion.trim().isEmpty()) {
            for (Producto p : this.productos) {
                if (p.verDescripcion().toLowerCase().contains(descripcion.trim().toLowerCase())) {
                    productosBuscados.add(p);
                }
            }
        }
        Collections.sort(productosBuscados, new CompCategoriaDesc());
        return productosBuscados;
    }
    
 @Override   
    public boolean existeEsteProducto(Producto producto){
        for(Producto p : productos){
            if(p.equals(producto)){
                return true;
            }
        }
        return false;
    }
 @Override   
    public List<Producto> verProductosPorCategoria(Categoria categoria){
        List<Producto> productosBuscados = new ArrayList<>();
        for(Producto p : productos){
            if(p.verCategoria().equals(categoria.toString())){
                productosBuscados.add(p);
            }
        }
        Collections.sort(productosBuscados);
        return productosBuscados;
    }
@Override    
    public Producto obtenerProducto(int codigo){
        for(Producto p : productos){
            if(p.verCodigo() == codigo){
                return p;
            }
        }
        return null;        
    }
@Override
public String borrarProducto(Producto producto) {
        if (producto == null || !this.productos.contains(producto)) {
            return PRODUCTO_INEXISTENTE;
        }
        IGestorPedidos gp = GestorPedidos.instanciar();
        if (gp.hayPedidosConEsteProducto(producto)) {
            return ERROR_BORRAR_PRODUCTO;
        }
        this.productos.remove(producto);
        this.guardarArchivo();
        return PRODUCTO_BORRADO;
    }

@Override
public void abrirArchivo(){
   File f = new File(NOMBRE_ARCHIVO);
        if (f.exists()) {
            try (BufferedReader buff = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = buff.readLine()) != null) {
                    String[] atributos = linea.split(SEPARADOR);
                    int codigo = Integer.parseInt(atributos[0].trim());
                    float precio = Float.parseFloat(atributos[2].trim());
                    this.productos.add(new Producto(codigo, atributos[1].trim(), Categoria.valueOf(atributos[3].trim()), Estado.valueOf(atributos[4].trim()), precio));
                }
            } catch (IOException ioe) {
                System.out.println(LECTURA_ERROR);
            }
        } else {
            try {
                if (f.getParentFile() != null && !f.getParentFile().exists()) {
                    f.getParentFile().mkdirs();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
            } catch (IOException ex) {
                System.out.println(CREACION_ERROR);
            }
        }
    }

@Override
public String aCSV(Producto p) {
    return p.verCodigo() + SEPARADOR + p.verDescripcion() + SEPARADOR + p.verPrecio() + SEPARADOR + p.verCategoria() + SEPARADOR + p.verEstado();
}

@Override
public void guardarArchivo(){
    File f = new File(NOMBRE_ARCHIVO);
        if (f.exists()) {
            try (BufferedWriter buff = new BufferedWriter(new FileWriter(f))) {
                for (Producto p : this.productos) {
                    String producto = aCSV(p);
                    buff.write(producto);
                    buff.newLine();
                }
            } catch (IOException ioe) {
                System.out.println(ESCRITURA_ERROR);
            }
        }
    }


}
        