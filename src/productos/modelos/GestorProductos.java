/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorProductos;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author estudiante
 */
public class GestorProductos implements IGestorProductos{
       //Declaracion de variables o atributos
       private List<Producto> productos = new ArrayList<>();
       private static GestorProductos gestor;

       //Constructor privado de la clase
       private GestorProductos(){
           this.crearArchivo();
       }
       
       //Metodo estatico para crear una sola instancia de la clase
       public static GestorProductos instanciar(){
           if(gestor == null){
               gestor = new GestorProductos();
           }
           return gestor;
       }
       
       @Override
       public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
           String validacionDatos = this.validarDatos(codigo, descripcion, precio, categoria, estado);
           
           if(!validacionDatos.equals(VALIDACION_EXITO)){
               return validacionDatos;
           }
           
           Producto unProducto = new Producto(codigo, descripcion, categoria, estado, precio);
           
           if(this.existeEsteProducto(unProducto)){
               return "El Producto ya existe";
           }
           this.productos.add(unProducto);
           System.out.println(this.escribirProducto(unProducto));
           return EXITO;
       }
       
       @Override
       public String modificarProducto(Producto productoAModificar, int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
           String respuesta;
           
           if(this.existeEsteProducto(productoAModificar)){
               return PRODUCTO_INEXISTENTE;
           }
           
           respuesta = this.validarDatos(codigo, descripcion, precio, categoria, estado);
                      
           if(!respuesta.equals(VALIDACION_EXITO)){
               return respuesta;
           }
           
           Producto unProducto = productos.get(productos.indexOf(productoAModificar));

           unProducto.asignarDescripcion(descripcion);
           unProducto.asignarCategoria(categoria);
           unProducto.asignarEstado(estado);
           unProducto.asignarPrecio(precio);
           
           productos.set(productos.indexOf(productoAModificar), unProducto);
           this.modificarArchivo();
           return EXITO;
       }
       
       
       
       private String validarDatos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
           if(codigo <= 0)
               return ERROR_CODIGO;
           if(descripcion == null || descripcion.isEmpty())
               return ERROR_DESCRIPCION;
           if(precio <= 0.0)
               return ERROR_PRECIO;
           if(categoria == null)
               return ERROR_CATEGORIA;
           if(estado == null)
               return ERROR_ESTADO;
           
           return VALIDACION_EXITO;
       }
                                                                                                                                                      
       //Devuelve todos los productos guardados
       @Override
       public List<Producto> menu(){
           Collections.sort(productos, new ComparadorDescYCat());
           return productos;          
       }
       
       //Busca si es que el producto a buscar esta guardado en el menu
       @Override
       public boolean existeEsteProducto(Producto producto){
           if(this.productos.contains(producto)){
               return true;
           }
           else{
               return false;
           }
       }
       
       //Busca el producto con el codigo asignado, si no esta devuelve null
       @Override
       public Producto obtenerProducto(Integer codigo){
           for(Producto pd : productos){
               if(pd.verCodigo() == codigo)
                   return pd;              
           }
           return null;
       }
       
       //Metodo que busca productos que coincidan con la categoria buscada, que luego 
       //los guarda en un arraylist que sera devuelto
       @Override
       public List<Producto> verProductosPorCategoria(Categoria categoria){
           List<Producto> lista = new ArrayList<>();
           
           for(int i = 0; i < productos.size(); i++){
               
               Producto p = productos.get(i);
               
               if(p.verCategoria().equals(categoria)){
                   lista.add(p);
               }
           }
           
           Collections.sort(lista);
           return lista;
       }
       
       
       //Busca Productos guardados en el ArryaList por descripcion
       //Devuelve un
       @Override
       public List<Producto> buscarProductos(String descripcion){
           List<Producto> listaProductos = new ArrayList<>();
           
           for(Producto pd : productos){
               if(pd.verDescripcion().trim().toLowerCase().equals(descripcion.trim().toLowerCase()))
                   listaProductos.add(pd);
           }
           
           Collections.sort(listaProductos, new ComparadorDescYCat());
           return listaProductos;
       }

    @Override
    public String borrarProducto(Producto producto) {
        if(producto == null){
            return PRODUCTO_INEXISTENTE;            
        }
        
        GestorPedidos gestor = GestorPedidos.instanciar();
        
        if(!gestor.hayPedidosConEsteProducto(producto)){
            this.productos.remove(producto);
            return EXITO_AL_BORRAR;
        }
        
        return ERROR_AL_BORRAR;
    }
       
    private void crearArchivo(){
        try{
            File f = new File(NOMBRE_ARCHIVO);
            if(!f.exists()){
                f.createNewFile();
                System.out.println(CREACION_OK);
            }
        }
        catch(IOException e){
            System.out.println(CREACION_ERROR);
        }
    }   
    
    private String escribirProducto(Producto p){
        String linea;
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO, true))){
            linea = this.convertirProductoEnLinea(p);
            bw.write(linea);
            bw.newLine();
        }
        catch(IOException e){
            System.out.println(ESCRITURA_ERROR);
        }
        
        return ESCRITURA_OK;
    }
    
    private String convertirProductoEnLinea(Producto p){
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(p.verCodigo())).append(SEPARADOR);
        sb.append(p.verDescripcion()).append(SEPARADOR);
        sb.append(p.verCategoria()).append(SEPARADOR);
        sb.append(p.verEstado()).append(SEPARADOR);
        sb.append(Float.toString(p.verPrecio()));
        return sb.toString();
    }
    
    private void modificarArchivo(){
        File f = new File(NOMBRE_ARCHIVO);
        if(f.exists()){
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO, false))){
                for (Producto p : productos){
                    String linea;
                    linea = this.convertirProductoEnLinea(p);
                    bw.write(linea);
                    bw.newLine();
                    System.out.println(ESCRITURA_OK);
                }
            }
            catch(IOException e){
                System.out.println(ESCRITURA_ERROR);
            }
        }
    }
}

