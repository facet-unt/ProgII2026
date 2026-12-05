/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import interfaces.IGestorPedidos;
import interfaces.IGestorUsuarios;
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
public class GestorUsuarios implements IGestorUsuarios {
    ArrayList<Usuario> usuarios = new ArrayList<>();
    public static GestorUsuarios gestor;
    
    private static final String NOMBRE_ARCHIVO = "Usuarios.txt";
    private static final String SEPARADOR = ";";
    File archivo = new File (NOMBRE_ARCHIVO);
  
    private GestorUsuarios(){
        this.leerArchivo();
    }
    
    /**
     * Patrón Singleton.
     * @return El gestor.
     */
    
    public static GestorUsuarios instanciar(){
        if (gestor == null)
            gestor = new GestorUsuarios();
        return gestor;
    }
    
    /**
     * Crea un nuevo usuario, devolviendo una cadena con el resultado de la operación.
     * @param correo El correo del usuario.
     * @param apellido El apellido del usuario.
     * @param nombre El nombre del usuario.
     * @param perfil El perfil del usuario.
     * @param clave La clave del usuario.
     * @param claveRepetida Clave repetida.
     * @return Una cadena de EXITO si se creó correctamente el usuario.
     */
    
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
         
        if(esCorreoRepetido(correo))
            return USUARIOS_DUPLICADOS;
        String resultadoValidacion = validarDatos(correo, apellido, nombre, perfil, clave, claveRepetida );
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        Usuario usuario = crearUsuarioPorPerfil(perfil, correo, clave, apellido, nombre); 
        if(usuario == null){
            return ERROR_PERFIL;
        }else usuarios.add(usuario);
        return EXITO;
    }
    
    private Usuario crearUsuarioPorPerfil(Perfil perfil, String correo, String clave, String apellido, String nombre){
        Usuario usuario;
        switch(perfil){
            case Perfil.CLIENTE:
                usuario = new Cliente(correo, clave, apellido, nombre);
                break;
            case Perfil.ENCARGADO:
                usuario = new Encargado(correo, clave, apellido, nombre);
                break;
            case Perfil.EMPLEADO:
                usuario = new Empleado(correo, clave, apellido, nombre);
                break;
            default: return null;
        }
        this.escribirArchivo();
        return usuario;
    }
    
    /**
     * Devuelve todos los usuarios.
     * @return 
     */
    @Override
    public ArrayList<Usuario> verUsuarios(){
        Collections.sort(usuarios);
        return usuarios;
    }
    
    /**
     * Busca los usuarios cuyo apellido coincida, total o parcialmente, con el especificado.
     * @param apellido El apellido del usuario.
     * @return Un ArrayList de usuarios coincidentes.
     */
    @Override
    public List<Usuario> buscarUsuarios(String apellido){
        ArrayList<Usuario> usuariosCoincidentes= new ArrayList<>();
        for(Usuario u: usuarios){
            if(u.verApellido() != null && u.verApellido().contains(apellido)){
                usuariosCoincidentes.add(u);
            }
        }
        Collections.sort(usuariosCoincidentes);
        return usuariosCoincidentes;
    }
    
    /**
     * Devuelve true si existe el usuario especificado, false en caso contrario.
     * @param usuario Un usuario.
     * @return Un boolean.
     */
    @Override
    public boolean existeEsteUsuario(Usuario usuario){
        return usuarios.contains(usuario);
    }
    
    /**
     * Obtiene el usuario con el correo especificado. Si no hay un usuario con ese correo, devuelve null.
     * @param correo El correo del usuario.
     * @return Null.
     */
    @Override
    public Usuario obtenerUsuario(String correo){
        for(Usuario u: usuarios){
            if(u.verCorreo().equals(correo))
                return u;
        }
        return null;
    }
    
    /** 
     * Borra un usuario siempre y cuando no haya pedidos con el mismo.
     * @param usuario Un usuario.
     * @return Cadena con el resultado de la operación.
     */
    @Override
    public String borrarUsuario(Usuario usuario){
        if (usuario == null || !usuarios.contains(usuario)) {
        return USUARIO_INEXISTENTE; 
        }
        if (usuario instanceof Cliente) {
        IGestorPedidos gp = GestorPedidos.instanciar();
        if (gp.hayPedidosConEsteCliente((Cliente) usuario)) {
            return PEDIDO_CON_CLIENTE; 
        }
        }
        usuarios.remove(usuario);
        this.escribirArchivo();
        return EXITO;
    }
    
    //Métodos para hacer los distintos controles
    private String validarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
        if(correo == null ||!correo.contains("@") )
            return ERROR_CORREO;
        
        if(apellido == null || apellido.isBlank())
            return ERROR_APELLIDO;
        
        if(nombre == null||nombre.isBlank())
            return ERROR_NOMBRE;
        
        if(clave == null || clave.isBlank())
            return ERROR_CLAVES;
        
        if(claveRepetida == null)
            return ERROR_CLAVES;
        if (claveRepetida.isBlank() || !clave.equals(claveRepetida))
            return ERROR_CLAVES;
        
        if(perfil == null)
            return ERROR_PERFIL;
        
        return VALIDACION_EXITO;
    }    
      private boolean esCorreoRepetido(String correo){
        if(usuarios.isEmpty())
            return false;
        for(Usuario u: usuarios){
            if(u.verCorreo().equals(correo))
        return true;
        }
        return false;
    }
      
      public void escribirArchivo(){
        try(BufferedWriter bw =new BufferedWriter (new FileWriter(archivo))){ //Apertura con buffer y cierre automático.
            String perfil;
            Collections.sort(usuarios);
            for(Usuario usuario : usuarios){ //Recorre uno por uno cada objeto Producto que está guardado en el ArrayList productos.
                if (usuario instanceof Cliente) perfil = "Cliente";
                else if (usuario instanceof Encargado) perfil = "Encargado";
                else perfil = "Empleado";
                bw.write(usuario.verApellido() + SEPARADOR + usuario.verNombre()+ SEPARADOR + usuario.verCorreo() + SEPARADOR + usuario.verClave() + SEPARADOR + perfil);
                //Concatena los 5 atributos del producto separados por ";" (SEPARADOR), formando una cadena de texto.
                bw.newLine(); //Salto de linea.
            }
            }
            catch(IOException ex){
                System.out.println(ex.getMessage()); //Atrapa la excepción e imprime un mensaje de error.
            }
    }
      
      public void leerArchivo(){
        if(!archivo.exists()){ //Verificación de la existencia del archivo.
            try{
                archivo.createNewFile();
            }catch(IOException ex){
                System.out.println(ex.getMessage());
            }
        }
        
        try (BufferedReader br=new BufferedReader(new FileReader(archivo))) { //Apertura para la lectura.
            String linea; 
            Perfil perfil;
            while((linea = br.readLine()) != null) { //Lee el archivo línea por línea.
                if(linea.isBlank()) continue; //Saltea cualquier renglón vacío para evitar errores.
                String[] datos=linea.split(SEPARADOR); //Corta el texto de la linea cada vez que encuentra un ;
                //y guarda los 5 pedazos en un arreglo de String.
                //Se transforma cada dato al tipo que espera el constructor de Producto.
                String apellido = (datos[0]);
                String nombre = datos[1];
                String correo = (datos[2]);
                String clave = (datos [3]);
                String stringPerfil = (datos[4]);
                perfil = this.convertirPerfil(stringPerfil);
                this.crearUsuario(correo, apellido, nombre, perfil, clave, clave); //Se instancia y se guarda en la lista de memoria.
            }
            }
            catch(IOException | NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                System.out.println(ex.getMessage()); //Atrapa la excepción e imprime un mensaje de error.
            }
    }
      private Perfil convertirPerfil(String texto){ //Método auxiliar para convertir un String a enum de tipo Perfil.
        switch (texto.trim()){
            case "Cliente":
                return Perfil.CLIENTE;
            case "Encargado":
                return Perfil.ENCARGADO;
            default:
                return Perfil.EMPLEADO;
        } 
    }

    @Override
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        if(!usuarios.contains(usuario)){
            return USUARIO_INEXISTENTE;
        }
        String resultadoValidacion = validarDatos(correo, apellido, nombre, this.verPerfil(usuario), clave, claveRepetida);
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        Usuario usuarioModificado = this.crearUsuarioPorPerfil(this.verPerfil(usuario), usuario.verCorreo(), clave, apellido, nombre);
        if(usuarioModificado != null){
            usuarios.set(usuarios.indexOf(usuario), usuarioModificado);
            this.escribirArchivo();
            return EXITO;
        }else return ERROR_PERFIL;
    } 
    
    private Perfil verPerfil(Usuario usuario){
        if(usuario instanceof Cliente) return Perfil.CLIENTE;
        if(usuario instanceof Encargado) return Perfil.ENCARGADO;
        else return Perfil.ENCARGADO;
    }
}
