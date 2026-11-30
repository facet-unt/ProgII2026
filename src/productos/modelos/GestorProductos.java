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
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author Usuario
 */
public class GestorProductos implements IGestorProductos{
    List<Producto> prods = new ArrayList <>();
    private static GestorProductos gestor;
    private final IGestorPedidos gdp = GestorPedidos.instanciar();
    private GestorProductos(){
    }
    public static GestorProductos instanciar(){
        if(gestor == null){
            gestor = new GestorProductos();
            System.out.println(gestor.leerProductostxt());
        }
        return gestor;
    }
    private String verificarDatos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado){
        if (codigo <= 0){
            return ERROR_CODIGO;
        }
        if (descripcion == null || descripcion.isEmpty()){
            return ERROR_DESCRIPCION;
        }
        if (precio <= 0){
            return ERROR_PRECIO;
        }
        if (categoria == null){
            return ERROR_CATEGORIA;
        }
        if (estado == null){
            return ERROR_ESTADO;
        }
        return EXITO;
    }
    
    public String crearProducto(int codigo, String descripcion,
    float precio, Categoria categoria, Estado estado){
        System.out.println(gestor.leerProductostxt());
        String proceso = verificarDatos(codigo, descripcion, precio, categoria, estado);
        if (proceso.equals(EXITO)){
            Producto p = new Producto(codigo, descripcion,categoria, estado, precio);
            if (prods.contains(p)){
                return PRODUCTOS_DUPLICADOS;
            }
            prods.add(p);
            System.out.println(guardarProductos());
            }
        return proceso;
        }
    
    public String modificarProducto(Producto productoAModificar,
    int codigo, String descripcion, float precio, Categoria
    categoria, Estado estado){
        gestor.leerProductostxt();
        String proceso = verificarDatos(codigo, descripcion, precio, categoria, estado);
        if (!prods.contains(productoAModificar)){
            return PRODUCTO_INEXISTENTE;
        }
        if (proceso.equals(EXITO)){
        int posicion = prods.indexOf(productoAModificar);
        Producto p = new Producto (codigo, descripcion,categoria, estado, precio);
        prods.set(posicion, p);
        proceso = VALIDACION_EXITO;
        System.out.println(guardarProductos());
    }
        
        return proceso;
    }  
    
    public List<Producto> menu()
    {
        gestor.leerProductostxt();
        List<Producto> ordenado = new ArrayList <>();
        System.out.println("Ordenados por desc.");
        Comparator<Producto> CatYDescComp = new Comparator<Producto>(){
        @Override
        public int compare(Producto p1, Producto p2) 
        {
            int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
            if (comparacion == 0) {
                return p1.verDescripcion().compareTo(p2.verDescripcion());
            }
            return comparacion;
        }
        };
        ordenado.addAll(prods);
        ordenado.sort(CatYDescComp);
        
        System.out.println(guardarProductos());
        return ordenado;
    }
    
    public List<Producto> buscarProductos(String descripcion) {
    List<Producto> encontrados = new ArrayList<>();
    gestor.leerProductostxt();
    for (Producto p : prods) {
        if (p.verDescripcion().contains(descripcion)) {
            encontrados.add(p);
        }
    }
    Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> {
        int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
        
        if (comparacion == 0) {
            return p1.verDescripcion().compareTo(p2.verDescripcion());
        }
        return comparacion;
    };

    encontrados.sort(CatYDescComp);

    return encontrados;
}
    
    public boolean existeEsteProducto(Producto producto){
        gestor.leerProductostxt();
        return prods.contains(producto);
}
    
    public List<Producto> verProductosPorCategoria(Categoria categoria){
        gestor.leerProductostxt();
        List<Producto> encontrados = new ArrayList<>();
        for(Producto p: prods){
            if(p.verCategoria().equals(categoria.toString()) ){
                encontrados.add(p);
            }
        }
        
            Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> {
        int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
        
        if (comparacion == 0) {
            return p1.verDescripcion().compareTo(p2.verDescripcion());
        }
        
        return comparacion;
    };
        encontrados.sort(CatYDescComp);
        return encontrados;
    }
    
    public Producto obtenerProducto(Integer codigo){
        gestor.leerProductostxt(); 
        for(Producto p: prods){
            if(p.verCodigo() == codigo){
                System.out.println(guardarProductos());
                return p;
            }
        }
        return null;
    }
    
    public String borrarProducto(Producto producto)
    {
        if(producto == null || !(prods.contains(producto)))
        {
            return PRODUCTO_INEXISTENTE;
        }
        if(GestorPedidos.instanciar().hayPedidosConEsteProducto(producto))
        {
            return "No se puede borrar porque este producto esta en un pedido";
        }
        prods.remove(producto);
        System.out.println(guardarProductos());
        return EXITO;
    }
    
    public String guardarProductos()
    {
        File f = new File(ARCHIVO);
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(f))){
            for (Producto p : prods) 
            {
                String cadena = p.verCodigo() + SEPARADOR + p.verDescripcion() + SEPARADOR + p.verPrecio() + SEPARADOR + p.verCategoria() + SEPARADOR + p.verEstado();
                bw.write(cadena);
                bw.newLine();
            }
            return ESCRITURA_OK;
        }
        catch(IOException e)
        {
            System.out.println(e);
            return ESCRITURA_ERROR;
        }
    }
    
    public String leerProductostxt()
    {
        File f = new File(ARCHIVO);
        
        if (f.exists()) 
        {
            try(BufferedReader br = new BufferedReader(new FileReader(f)))
            {
                String linea;
                while((linea = br.readLine()) != null)
                {
                    String Prod[] = linea.split(SEPARADOR);
                    int codigo = Integer.parseInt(Prod[0]);
                    String descripcion = Prod[1];
                    float precio = Float.parseFloat(Prod[2]);
                    Categoria categoria = Categoria.valueOf(Prod[3]);
                    Estado estado = Estado.valueOf(Prod[4]);
                    Producto pAux = new Producto(codigo, descripcion, categoria, estado, precio);
                    if(!(prods.contains(pAux)))
                    {
                        prods.add(pAux);
                    }
                }
                return LECTURA_OK;
            }
            catch(IOException e)
            {
                System.out.println(e);
                return LECTURA_ERROR;
            }
        }
        else
        {
            try{
                File dir = new File("./src/media");
                if (!dir.exists()) 
                {
                    dir.mkdir();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
                return CREACION_OK;
            } 
            catch (IOException ex) {
                System.out.println(CREACION_ERROR);
                return CREACION_ERROR;
            }
        }
        
    }
}
