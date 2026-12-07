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
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author LUCRECIA
 */
public class GestorProductos implements IGestorProductos {
        
    public static final String LECTURA_ERROR = "Error al leer los productos";
    public static final String CREACION_ERROR = "Error al crear el archivo de productos";
    public static final String LECTURA_OK = "Se pudieron leer los productos";
    public static final String CREACION_OK = "Se pudo crear el archivo de productos"; 
    public static final String ESCRITURA_OK = "Se pudieron guardar los productos";
    public static final String ESCRITURA_ERROR = "Error al guardar los productos";
   
    private static final String NOMBRE_ARCHIVO = "Productos.txt";
    private static final String SEPARADOR = ";";
    private File archivo = new File (NOMBRE_ARCHIVO);
    private List<Producto> productos =new ArrayList<>();
    private static GestorProductos gestor;
 
    private GestorProductos(){
        this.leerArchivo();
    }
    
    /**
     * Patrón Singleton.
     * @return El gestor.
     */
    
    public static GestorProductos instanciar(){
        if (gestor == null)
            gestor = new GestorProductos();
        return gestor;
    }
    
    /**
     * Crea un nuevo producto, devolviendo una cadena con el resultado de la operación.
     * @param codigo El código del producto.
     * @param descripcion La descripción del producto.
     * @param categoria La categoría del producto.
     * @param estado El estado del producto.
     * @param precio El precio del producto.
     * @return Una cadena de EXITO si se creó correctamente el producto.
     */
    @Override
    public String crearProducto(int codigo, String descripcion, float precio, Categoria categoria,Estado estado){
        String resultadoValidacion = validarDatos(codigo, descripcion, categoria, estado, precio, null);
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        Producto p = new Producto(codigo, descripcion, categoria, estado, precio);
        productos.add(p);
        this.escribirArchivo();
        return EXITO;
    }
    
    /**
     * Modifica el producto, devolviendo una cadena con el resultado de la operación.
     * @param productoAModificar Producto que se quiere modificar.
     * @param descripcion La descripción del producto.
     * @param precio El precio del producto.
     * @param categoria La categoría del producto.
     * @param estado El estado del producto.
     * @return Una cadena de VALIDACION_EXITO si se modificó correctamente el producto.
     */
    @Override
    public String modificarProducto (Producto productoAModificar, String descripcion, float precio, Categoria categoria, Estado estado){
        if(!productos.contains(productoAModificar)){
            return PRODUCTO_INEXISTENTE;
        }
        
        String resultadoValidacion = validarDatos(productoAModificar.verCodigo(), descripcion, categoria, estado, precio, productoAModificar);
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        Producto p = new Producto(productoAModificar.verCodigo(), descripcion, categoria, estado, precio);
        productos.set(productos.indexOf(productoAModificar), p);
        this.escribirArchivo();
        return EXITO;
    }
    
    /**
     * Devuelve todos los productos.
     * @return 
     */
    @Override
    public List<Producto> menu(){
        Collections.sort(productos);
        return productos;
    }
    
    /**
     * Busca los productos cuya descripción coincida, total o parcialmente, con la especificada.
     * @param descripcion La descripción del producto.
     * @return Un List de productos coincidentes.
     */
    @Override
    public List<Producto> buscarProductos(String descripcion){
        List<Producto> productosCoincidentes= new ArrayList<>();
        String filtro = (descripcion !=null) ? descripcion.trim().toLowerCase() : "";
        for(Producto p: productos){
            if(p.verDescripcion() != null && p.verDescripcion().toLowerCase().contains(filtro))
                productosCoincidentes.add(p);
        }
        Collections.sort(productosCoincidentes);
        return productosCoincidentes;
    }
    
    /**
     * Devuelve true si existe el producto especificado, false en caso contrario.
     * @param producto Un producto.
     * @return Un boolean.
     */
    @Override
    public boolean existeEsteProducto(Producto producto){
        return productos.contains(producto);
    }
    
    /**
     * Devuelve los productos con la categoría especifiacada.
     * @param categoria La categoría del producto.
     * @return Un List de productos.
     */
    @Override
    public List<Producto> verProductosPorCategoria(Categoria categoria){
        List<Producto> productosCoincidentes = new ArrayList<>();
        for(Producto p: productos){
            if(p.verCategoria().equals(categoria))
                productosCoincidentes.add(p);
        }
        Collections.sort(productosCoincidentes);
        return productosCoincidentes;
    }
    
    /**
     * Obtiene el producto con el código especificado. Si no hay un producto con ese código, devuelve null.
     * @param codigo El código del producto.
     * @return Null.
     */
    @Override
    public Producto obtenerProducto(Integer codigo){
        if(codigo==null)
            return null;
        for(Producto p: productos){
            if(p.verCodigo()==codigo)
                return p;
        }
        return null;
    }
    
    /**
     * Borra un producto siempre y cuando no haya pedidos con el mismo.
     * @param producto Un producto.
     * @return Cadena con el resultado de la operación.
     */
    @Override
    public String borrarProducto(Producto producto){
        if (producto == null || !productos.contains(producto)) {
        return PRODUCTO_INEXISTENTE; 
        }
        
        IGestorPedidos gp = GestorPedidos.instanciar();
        if(gp.hayPedidosConEsteProducto(producto))
            return "No se pudo borrar el producto";
        productos.remove(producto);
        this.escribirArchivo();
        return EXITO_BORRAR;
    }
    
    /**
     * Realiza los controles necesarios para validar o no los datos recibidos
     * @param codigo
     * @param descripcion
     * @param categoria
     * @param estado
     * @param precio
     * @param productoAExcluir
     * @return Resultado de la validacion
     */
    private String validarDatos(int codigo, String descripcion, Categoria categoria, Estado estado, float precio, Producto productoAExcluir){
        if(codigo<1)
            return ERROR_CODIGO;
        
        if(codigoEsRepetido(codigo, productoAExcluir))
            return PRODUCTOS_DUPLICADOS;
        if(descripcion == null || descripcion.isBlank())
            return ERROR_DESCRIPCION;
        
        if(categoria == null)
            return ERROR_CATEGORIA;
        
        if(estado == null)
            return ERROR_ESTADO;
        
        if(precio <= 0)
            return ERROR_PRECIO;
        
        return VALIDACION_EXITO;
    }
    
    private boolean codigoEsRepetido (int codigo, Producto productoAExcluir){
        for(Producto p: productos){
            //Si el código coincide y no es el producto que estamos editando, está duplicado
            if(p.verCodigo() == codigo && !p.equals(productoAExcluir))
                return true;
        }
        return false;
    }
    
    /**
     * Método que pasa todo lo que hay en la lista productos (memoria RAM) hacia el archivo Productos.txt(disco),
     * pisando el contenido anterior para que ambos queden sincronizados.
     */
    private void escribirArchivo(){
        try(BufferedWriter bw =new BufferedWriter (new FileWriter(archivo))){ //Apertura con buffer y cierre automático.
            for(Producto pro : productos){ //Recorre uno por uno cada objeto Producto que está guardado en el List productos.
                bw.write(pro.verCodigo() + SEPARADOR + pro.verDescripcion() + SEPARADOR + pro.verCategoria() + SEPARADOR + pro.verEstado() + SEPARADOR + pro.verPrecio());
                //Concatena los 5 atributos del producto separados por ";" (SEPARADOR), formando una cadena de texto.
                bw.newLine(); //Salto de linea.
            }
            }
            catch(IOException ex){
                System.out.println(ESCRITURA_ERROR +": "+ ex.getMessage()); //Atrapa la excepción e imprime un mensaje de error.
            }
    }
    /**
     * Método que lee los renglones de Productos.txt, reconstruye cada objeto Producto y los carga en la lista
     * productos.
     */
    private void leerArchivo(){
        if(!archivo.exists()){ //Verificación de la existencia del archivo.
            try{
                archivo.createNewFile();
                System.out.println(CREACION_OK);
            }catch(IOException ex){
                System.out.println(CREACION_ERROR + ": " + ex.getMessage());
            }
        }
        
        try (BufferedReader br=new BufferedReader(new FileReader(archivo))) { //Apertura para la lectura.
            String linea; 
            while((linea = br.readLine()) != null) { //Lee el archivo línea por línea.
                if(linea.isBlank()) continue; //Saltea cualquier renglón vacío para evitar errores.
                String[] datos=linea.split(SEPARADOR); //Corta el texto de la linea cada vez que encuentra un ;
                //y guarda los 5 pedazos en un arreglo de String.
                //Se transforma cada dato al tipo que espera el constructor de Producto.
                int codigo = Integer.parseInt(datos[0]);
                String descripcion = datos[1];
                Categoria categoria = convertirCategoria (datos[2]);
                Estado estado = convertirEstado(datos [3]);
                float precio = Float.parseFloat(datos[4]);
                productos.add(new Producto(codigo,descripcion,categoria,estado,precio)); //Se instancia y se guarda en la lista de memoria.
            }
            }
            catch(IOException | NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                System.out.println(LECTURA_ERROR + ": " + ex.getMessage()); //Atrapa la excepción e imprime un mensaje de error.
            }
    }
    
    /**
     * Método auxiliar para convertir un String a enum de tipo Categoria.
     * @param texto
     * @return El texto convertido en el valor adecuado de Categoría
     */
    private Categoria convertirCategoria(String texto){
        switch(texto.trim()){
            case "Entrada":
            case "ENTRADA":
                return Categoria.ENTRADA;
            case "Plato principal":
            case "PLATO_PRINCIPAL":
                return Categoria.PLATO_PRINCIPAL;
            case "Postre":
            case "POSTRE":
                return Categoria.POSTRE;
            default:
                return null;
        }         
    }
    
    /**
     * Método auxiliar para convertir un String a enum de tipo Estado.
     * @param texto
     * @return El texto convertido en el valor adecuado de Estado
     */
    private Estado convertirEstado(String texto){
        switch (texto.trim()){
            case "Disponible":
            case "DISPONIBLE":
                return Estado.DISPONIBLE;
            case "No disponible":
            case "NO_DISPONIBLE":
                return Estado.NO_DISPONIBLE;
            default:
                return null;
        } 
    }
}

    

