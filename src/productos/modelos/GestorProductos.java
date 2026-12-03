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
public class GestorProductos implements IGestorProductos
{
    List<Producto> prods = new ArrayList <>();
    private static GestorProductos gestor;
    private final IGestorPedidos gdp = GestorPedidos.instanciar();
    private GestorProductos(){
    }
    public static GestorProductos instanciar()
    {
        if(gestor == null)
        {
            gestor = new GestorProductos();
            System.out.println(gestor.leerProductostxt());
        }
        return gestor;
    }
    private String verificarDatos(int codigo, String descripcion, float precio, Categoria categoria, Estado estado)
    {
        if (codigo <= 0) //verifica que el codigo sea un numero positivo
        {
            return ERROR_CODIGO;
        }
        if (descripcion == null || descripcion.isEmpty()) //verifica que el String no sea nulo o este vacio
        {
            return ERROR_DESCRIPCION;
        }
        if (precio <= 0) //verifica que el precio sea positivo
        {
            return ERROR_PRECIO;
        }
        if (categoria == null) //verifica que haya una variable de tipo categoria
        {
            return ERROR_CATEGORIA;
        }
        if (estado == null) //verifica que el producto tenga un estado
        {
            return ERROR_ESTADO;
        }
        return EXITO;
    }
    
    public String crearProducto(int codigo, String descripcion,
    float precio, Categoria categoria, Estado estado)
    {
        System.out.println(gestor.leerProductostxt()); //primero trata de leer el archivo
        String proceso = verificarDatos(codigo, descripcion, precio, categoria, estado); //verifica los datos que se buscan ingresar para crear el producto
        if (proceso.equals(EXITO)) //si el proceso sale sin errores continua
        {
            Producto p = new Producto(codigo, descripcion,categoria, estado, precio); //crea el nuevo producto
            if (prods.contains(p)) //se verifica que el producto nuevo no sea duplicado
            {
                return PRODUCTOS_DUPLICADOS;
            }
            prods.add(p); //añade el nuevo producto
            System.out.println(guardarProductos()); //reescribe el archivo para que se añada el nuevo producto
            }
        return proceso; //retorna el exito del verificador
        }
    
    public String modificarProducto(Producto productoAModificar,
    int codigo, String descripcion, float precio, Categoria
    categoria, Estado estado)
    {
        gestor.leerProductostxt();
        String proceso = verificarDatos(codigo, descripcion, precio, categoria, estado);
        if (!prods.contains(productoAModificar))
        {
            return PRODUCTO_INEXISTENTE;
        }
        if (proceso.equals(EXITO))
        {
            int posicion = prods.indexOf(productoAModificar);
            Producto p = new Producto (codigo, descripcion,categoria, estado, precio);
            prods.set(posicion, p);
            proceso = VALIDACION_EXITO;
            System.out.println(guardarProductos());
        }
        
        return proceso;
    }  
    
    public List<Producto> menu()
    { //primero toma los pedidos que se hayan leido del archivo, los ordena por descripcion en una lista y la retona
        gestor.leerProductostxt();
        List<Producto> ordenado = new ArrayList <>();
        System.out.println("Ordenados por desc.");
        Comparator<Producto> CatYDescComp = new Comparator<Producto>()
        {
        @Override
            public int compare(Producto p1, Producto p2) 
            {
                int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
                if (comparacion == 0) 
                {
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
    
    public List<Producto> buscarProductos(String descripcion) 
    {  
        List<Producto> encontrados = new ArrayList<>(); //crea una lista que se pondran los productos encontrados
        gestor.leerProductostxt();
        for (Producto p : prods) 
        {
            if (p.verDescripcion().contains(descripcion)) 
            { 
                encontrados.add(p); //en caso que la descripcion coincida los elemtos se añadiran a la lista
            }
        }
        Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> 
        {
        int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
        if (comparacion == 0) 
        {
            return p1.verDescripcion().compareTo(p2.verDescripcion());
        }
        return comparacion;
        };

    encontrados.sort(CatYDescComp); 

    return encontrados; //una vez ordena los productos retorna el ArrayList de productos enocntrados
}
    
    public boolean existeEsteProducto(Producto producto)
    {
        gestor.leerProductostxt();
        return prods.contains(producto); //Hace la verificacion si un producto coincide y con el contains retorna ese valor 
    }
    
    public List<Producto> verProductosPorCategoria(Categoria categoria)
    {
        gestor.leerProductostxt(); //lee los productos del archivo
        List<Producto> encontrados = new ArrayList<>();
        for(Producto p: prods)
        {
            if(p.verCategoria().equals(categoria.toString()))
            {
                encontrados.add(p); //los añade en un ArrayList a los elementos que tengan la misma categoria
            }
        }
        
        Comparator<Producto> CatYDescComp = (Producto p1, Producto p2) -> 
        {
            int comparacion = p1.verCategoria().compareTo(p2.verCategoria());
            if (comparacion == 0) 
            {
                return p1.verDescripcion().compareTo(p2.verDescripcion());
            }
        
        return comparacion;
        };
        encontrados.sort(CatYDescComp);
        return encontrados; //retorna un ArrayList con los productos que coincidan su categoria 
    }
    
    public Producto obtenerProducto(Integer codigo)
    {
        gestor.leerProductostxt(); //lee el archivo de texto
        for(Producto p: prods) //Hace un for que recorre toda la lista de productos 
        {
            if(p.verCodigo() == codigo) //si por lo menos un elemento coincide con el codigo que se busca
            {
                System.out.println(guardarProductos());
                return p; //lo retorna
            }
        }
        return null; // en caso que no se encuentre retorna null 
    }
    
    public String borrarProducto(Producto producto)
    {
        if(producto == null || !(prods.contains(producto)))
        {
            return PRODUCTO_INEXISTENTE; //primero verifica que el producto que se busca borrar exista
        }
        if(GestorPedidos.instanciar().hayPedidosConEsteProducto(producto))
        {
            return ERROR_PRODUCTO_EN_PEDIDO; //si el producto exite pero esta en un pedido no permite borrarlo
        }
        prods.remove(producto); //en caso que si este el producto y no este en un pedido lo borra 
        System.out.println(guardarProductos()); //Reescribe el archivo de texto con el cambio que se hizo al borrar el producto
        return EXITO; //retorna EXITO si se logra borrar sin problemas el producto buscado
    }
    
    public String guardarProductos()
    {
        File f = new File(ARCHIVO); //Crea un file con el nombre de la constante ARCHIVO
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(f))) //usamos el buffered para que escriba linea por linea
        {
            for (Producto p : prods) //este for recorre la arraylist de productos 
            {
                String cadena = p.verCodigo() + SEPARADOR + p.verDescripcion() + SEPARADOR + p.verPrecio() + SEPARADOR + p.verCategoria() + SEPARADOR + p.verEstado();
                bw.write(cadena); //escrbe la linea de cadena en el archivo de texto 
                bw.newLine(); //hace un salto de linea para el siguiente producto que este 
            }
            return ESCRITURA_OK; //se logro hacer la escritura del archivo con exito
        }
        catch(IOException e)
        {
            System.out.println(e);
            return ESCRITURA_ERROR; //en caso que haya un error ente medio de la escritura del archivo el catch atrapara la excepcion
        }
    }
    
    public String leerProductostxt()
    {
        File f = new File(ARCHIVO);
        
        if (f.exists()) //si el archivo existe lo tratara de leer
        {
            try(BufferedReader br = new BufferedReader(new FileReader(f)))
            {
                String linea;
                while((linea = br.readLine()) != null) //leera linea por linea al archivo hasta que no haya caracter
                {
                    String Prod[] = linea.split(SEPARADOR);
                    int codigo = Integer.parseInt(Prod[0]);
                    String descripcion = Prod[1];
                    float precio = Float.parseFloat(Prod[2]);
                    Categoria categoria = Categoria.valueOf(Prod[3]);
                    Estado estado = Estado.valueOf(Prod[4]);
                    Producto pAux = new Producto(codigo, descripcion, categoria, estado, precio); //crea un producto auxiliar
                    if(!(prods.contains(pAux))) //si este producto auxiliar no esta en el arrayList de producto lo añade
                    {
                        prods.add(pAux);
                    }
                }
                return LECTURA_OK; //se logro hacer la lectura del archivo con exito
            }
            catch(IOException e)
            {
                System.out.println(e);
                return LECTURA_ERROR; //si tiene algun error el catch atrapara la excepcion
            }
        }
        else
        {
            try
            {
                File dir = new File("./src/media"); //en caso que no haya un archivo tratara de crearlo
                if (!dir.exists()) 
                {
                    dir.mkdir();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
                return CREACION_OK;
            } 
            catch (IOException ex) 
            {
                System.out.println(CREACION_ERROR);
                return CREACION_ERROR;
            }
        }
        
    }
}
