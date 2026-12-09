/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
       public static final String SEPARADOR = "-";
       public static final String ERROR_AL_BORRAR = "No se pudo borrar El producto, ya que tiene Pedidos";
       public static final String NOMBRE_ARCHIVO = "Productos.txt";   
       public static final String LECTURA_ERROR = "Error al leer los productos";   
       public static final String CREACION_ERROR = "Error al crear el archivo de productos"; 
       public static final String LECTURA_OK = "Se pudieron leer los productos";
       public static final String CREACION_OK = "Se pudo crear el archivo de productos";
       public static final String ESCRITURA_OK = "Se pudieron guardar los productos";
       public static final String ESCRITURA_ERROR = "Error al guardar los productos";
    

       //<editor-fold defaultstate="collapsed" desc="Patron Singleton">
//Constructor privado de la clase
       private GestorProductos(){
           this.leerArchivo();
       }
       
       public static GestorProductos instanciar(){
           if(gestor == null){
               gestor = new GestorProductos();
           }
           return gestor;
       }
//</editor-fold>
                 
       //<editor-fold defaultstate="collapsed" desc="Crear Producto">
       /**
        * Crea un producto que luego sera escrito en el archivo de texto
        * @param codigo codigo del producto
        * @param descripcion descripcion del producto
        * @param precio precio del producto
        * @param categoria categoria del producto
        * @param estado estado del producto
        * @return una cadena indicando el resultado de la creacion
        */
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
//
//</editor-fold>
       
       //<editor-fold defaultstate="collapsed" desc="Modificar Producto">
       /**
        * Modifica un producto que ya exista en la List productos, reemplazandolo en la List
        * @param productoAModificar producto que va a ser modificado
        * @param codigo codigo del producto
        * @param descripcion descripcion del producto
        * @param precio precio del producto
        * @param categoria categoria del producto
        * @param estado estado del producto
        * @return una cadena indicando el resultado de la operacion
        */
       @Override
       public String modificarProducto(Producto productoAModificar, String descripcion, float precio, Categoria categoria, Estado estado){
           String respuesta;
           
           if(!this.existeEsteProducto(productoAModificar)){
               return PRODUCTO_INEXISTENTE;
           }
           
           respuesta = this.validarDatos(productoAModificar.verCodigo(), descripcion, precio, categoria, estado);
           
           if(!respuesta.equals(VALIDACION_EXITO)){
               return respuesta;
           }
           
           Producto unProducto = new Producto(productoAModificar.verCodigo(), descripcion, categoria, estado, precio);
           
           productos.set(productos.indexOf(productoAModificar), unProducto);
           this.modificarArchivo();
           return EXITO;
       }
//</editor-fold>
             
       //<editor-fold defaultstate="collapsed" desc="Validar Datos">
       /**
        * Metodo auxiliar para controlar los datos del producto a crear
        * @param codigo codigo del producto
        * @param descripcion descripcion del producto
        * @param precio precio del producto
        * @param categoria categoria del producto
        * @param estado estado del producto
        * @return Un string indicando si los datos son correctos o no
        */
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
//</editor-fold>
                                                                                                                                                      
       //<editor-fold defaultstate="collapsed" desc="Menu">
       /**
        * Devuelve todos los productos guardados
        * @return la lista con todos los productos
        */
       @Override
       public List<Producto> menu(){
           Collections.sort(productos, new ComparadorDescYCat());
           return productos;
       }
//</editor-fold>
       
       //<editor-fold defaultstate="collapsed" desc="Existe este Producto">
       /**
        * Busca si es que el producto a buscar esta guardado en el menu
        * @param producto
        * @return true si existe el producto, false si no existe
        */
       @Override
       public boolean existeEsteProducto(Producto producto){
           return this.productos.contains(producto);
       }
//</editor-fold>
       
       //<editor-fold defaultstate="collapsed" desc="Obtener Producto">
       /**
        * Busca el producto con el codigo asignado, si no esta devuelve null
        * @param codigo
        * @return devuelve el producto con el codigo buscado, si no devuelve null
        */
       @Override
       public Producto obtenerProducto(Integer codigo){
           for(Producto pd : productos){
               if(pd.verCodigo() == codigo)
                   return pd;
           }
           return null;
       }
//</editor-fold>
       
       //<editor-fold defaultstate="collapsed" desc="Ver Productos por Categoria">
       /**
        * //Metodo que busca productos que coincidan con la categoria buscada, que luego los guarda en un arraylist que sera devuelto
        * @param categoria categoria del producto a buscar
        * @return una List con productos que contengan esa categoria
        */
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
//</editor-fold>
       
       //<editor-fold defaultstate="collapsed" desc="Buscar Productos por Descripcion">
       
       /**
        * Busca Productos guardados en el ArryaList por descripcion
        * @param descripcion descripcion a buscar en la lista por producto
        * @return una List con la descripcion buscada
        */
       @Override
       public List<Producto> buscarProductos(String descripcion){
           List<Producto> listaProductos = new ArrayList<>();
           
           for(Producto pd : productos){
               if(pd.verDescripcion().trim().toLowerCase().contains(descripcion.trim().toLowerCase()))
                   listaProductos.add(pd);
           }
           
           Collections.sort(listaProductos, new ComparadorDescYCat());
           return listaProductos;
       }
//</editor-fold>

       //<editor-fold defaultstate="collapsed" desc="Borrar Producto">
       /**
        * Borra el producto seleccionado de productos, devolviendo una cadena
        * @param producto producto a borrar
        * @return cadena indicando el resultado de la operacion
        */
       @Override
       public String borrarProducto(Producto producto) {
           if(producto == null || !productos.contains(producto)){
               return PRODUCTO_INEXISTENTE;
           }
           
           GestorPedidos gestor = GestorPedidos.instanciar();
           
           if(!gestor.hayPedidosConEsteProducto(producto)){
               this.productos.remove(producto);
               this.modificarArchivo();
               return EXITO_BORRAR;
           }
           
           return ERROR_AL_BORRAR;
       }
//</editor-fold>
        
       //<editor-fold defaultstate="collapsed" desc="Escribir Producto">
       /**
        * Escribe el producto creado dentro del archivo, devolviendo una cadena con el resultado
        * @param p producto a escribir dentro del archivo
        * @return una cadena que muestra el resultado de la operacion
        */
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
//</editor-fold>
    
       //<editor-fold defaultstate="collapsed" desc="Convertir Producto en Linea">
       
       /**
        * Convierte un producto que sera escrito en el archivo en forma de String
        * @param p producto a escribir en una linea del archivo
        * @return El producto en forma de String
        */
       private String convertirProductoEnLinea(Producto p){
           StringBuilder sb = new StringBuilder();
           sb.append(Integer.toString(p.verCodigo())).append(SEPARADOR);
           sb.append(p.verDescripcion()).append(SEPARADOR);
           sb.append(p.verCategoria()).append(SEPARADOR);
           sb.append(p.verEstado()).append(SEPARADOR);
           sb.append(Float.toString(p.verPrecio()));
           return sb.toString();
       }
//</editor-fold>
    
       //<editor-fold defaultstate="collapsed" desc="Modificacion de Archivo">
       /**
        * Modifica el archivo cada vez que se modifica y/o borra un archivo de productos
        * @return una cadena indicando el resultado de la operacion
        */
       private String modificarArchivo(){
           File f = new File(NOMBRE_ARCHIVO);
           if(f.exists()){
               try(BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))){
                   String linea;
                   for (Producto p : productos){
                       linea = this.convertirProductoEnLinea(p);
                       bw.write(linea);
                       bw.newLine();
                   }
               }
               catch(IOException e){
                   System.out.println(ESCRITURA_ERROR);
               }
           }
           
           return ESCRITURA_OK;
       }
//</editor-fold>
    
       //<editor-fold defaultstate="collapsed" desc="Lectura de Archivo">
    /**
     * Lee el archivo de productos, creandolo si no existe, que luego guarda todo su contenido dentro de productos
     * @return una cadena indicando el resultado de la operacion
     */
    private String leerArchivo(){
        File archivoProductos = new File(NOMBRE_ARCHIVO);
        
        if(!archivoProductos.exists()){
            try{
                archivoProductos.createNewFile();
                System.out.println(CREACION_OK);
            }
            catch(IOException e){
                System.out.println(CREACION_ERROR);
            }
        }
        
        try(BufferedReader br = new BufferedReader(new FileReader(archivoProductos))){
            String linea;
            
            if (productos != null || !productos.isEmpty()){
                productos.clear();
            }
            
            while((linea = br.readLine()) != null){
                
                if(linea.isBlank()){
                    continue;
                }
                
                String cadenaProducto[] = linea.split(SEPARADOR);
                int codigo = Integer.parseInt(cadenaProducto[0]);
                String descripcion = cadenaProducto[1];
                Categoria categoria = convertirCategoria(cadenaProducto[2]);
                Estado estado = convertirEstado(cadenaProducto[3]);
                float precio = Float.parseFloat(cadenaProducto[4]);
                
                Producto nuevoProducto = new Producto(codigo, descripcion, categoria, estado, precio);
                productos.add(nuevoProducto);
            }
        }
        catch(IOException e){
            return LECTURA_ERROR;
        }
        
        return LECTURA_OK;
    }
//</editor-fold>
    
       //<editor-fold defaultstate="collapsed" desc="Convertir Categoria">
    /**
     * Convierte a una categoria de producto un vector de String
     * @param cadena vector de String que contiene un atributo tipo categoria
     * @return categoria del vector
     */
    private Categoria convertirCategoria(String cadena){
        if(cadena.equals("Entrada")){
            return Categoria.ENTRADA;
        }
        
        if(cadena.equals("Plato Principal")){
            return Categoria.PLATO_PRINCIPAL;
        }
        
        return Categoria.POSTRE;
    }
//</editor-fold>
    
       //<editor-fold defaultstate="collapsed" desc="Convertir Estado">
    private Estado convertirEstado(String cadena){
        if(cadena.equals("Disponible")){
            return Estado.DISPONIBLE;
        }
        
        return Estado.NO_DISPONIBLE;
    }
//</editor-fold>
}

