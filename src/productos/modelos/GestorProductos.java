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

    private GestorProductos(){    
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
        
        Producto producto = new Producto(codigo, descripcion, categoria, estado, precio);
        if(existeEsteProducto(producto)) return PRODUCTOS_DUPLICADOS;
        this.productos.add(producto);
        guardarArchivo();
        return EXITO;
    }

@Override
    public String modificarProducto(Producto productoAModificar,int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        if(codigo < 0){
            return ERROR_CODIGO;
        }
        if(descripcion == null || descripcion.isEmpty()){
            return ERROR_DESCRIPCION;
        }
        if(precio < 0){
            return ERROR_PRECIO;
        }
        if(categoria == null){
            return ERROR_CATEGORIA;
        }
        if(estado == null){
            return ERROR_ESTADO;
        }
        productoAModificar.asignarCodigo(codigo);
        productoAModificar.asignarDescripcion(descripcion);
        productoAModificar.asignarPrecio(precio);
        productoAModificar.asignarCategoria(categoria.toString());
        productoAModificar.asignarEstado(estado.toString());
        guardarArchivo();
        return EXITO;
    }
    
@Override  
    public List<Producto> menu(){
        CompCategoriaDesc c = new CompCategoriaDesc();
        Collections.sort(productos, c);
        return productos;
        // se puede hacer en una linea?
    }
 @Override   
    public List<Producto> buscarProductos(String descripcion){
        List<Producto> productosBuscados = new ArrayList<>();
        for(Producto p : productos){
            if(p.verDescripcion().equals(descripcion)){
                productosBuscados.add(p);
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
    public Producto obtenerProducto(Integer codigo){
        for(Producto p : productos){
            if(p.verCodigo() == codigo){
                return p;
            }
        }
        return null;        
    }
    
    
public void abrirArchivo(){
   File f = new File(NOMBRE_ARCHIVO);
   if(f.exists()){
       try (BufferedReader buff = new BufferedReader(new FileReader(f));){
           String linea;
           while((linea = buff.readLine()) != null){
               String[] atributos = linea.split(";");
               System.out.println("Línea: [" + linea + "] -> " + Arrays.toString(atributos));
               int codigo = Integer.parseInt(atributos[0].trim());
               int precio = Integer.parseInt(atributos[2].trim());
               this.crearProducto(codigo, atributos[1].trim(), precio , Categoria.valueOf(atributos[3].trim()), Estado.valueOf(atributos[4].trim()));
           }
       }
       catch (IOException ioe) {
           System.out.println(LECTURA_ERROR);
       }
   } else{
            try{
                File dir = new File("./src/media");
                if (!dir.exists()) {
                    dir.mkdir();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
            } catch (IOException ex) {
                System.out.println(CREACION_ERROR);
            }
        }
}

public String aCSV(Producto p) {
    return p.verCodigo() + ";" + p.verDescripcion() + ";" + p.verPrecio() + ";" + p.verCategoria() + ";" + p.verEstado();
}

public void guardarArchivo(){
    File f = new File(NOMBRE_ARCHIVO);
    if(f.exists()){
       try (BufferedWriter buff = new BufferedWriter(new FileWriter(f, true));){
           for(Producto p : this.productos){
                String producto = aCSV(p);
                buff.write(producto);
           }

       }
       catch (IOException ioe) {
           System.out.println(ESCRITURA_ERROR);
       }
   }
}


public String borrarProducto(Producto producto) {
    if (producto == null || !this.productos.contains(producto)) {
        return PRODUCTO_INEXISTENTE;
    }

    IGestorPedidos gp = GestorPedidos.instanciar();
    if (gp.hayPedidosConEsteProducto(producto)) {
        return ERROR_BORRAR_PRODUCTO;
    }

    this.productos.remove(producto);
    return PRODUCTO_BORRADO;
}
}
        