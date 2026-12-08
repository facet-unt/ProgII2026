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
    private List<Usuario> usuarios = new ArrayList<>();
    private static GestorUsuarios gestor;
    
    private static final String NOMBRE_ARCHIVO = "Usuarios.txt";
    private static final String SEPARADOR = ";";
    private File archivo = new File (NOMBRE_ARCHIVO);
  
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
    /**
     * Crea un usuario utilizando los datos recibidos
     */
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
        if(esCorreoRepetido(correo))
            return USUARIOS_DUPLICADOS;
        String resultadoValidacion = validarDatos(correo, apellido, nombre, perfil, clave, claveRepetida );
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        Usuario usuario = crearUsuarioPorPerfil(perfil, correo.trim(), clave, apellido.trim(), nombre.trim()); 
        if(usuario == null){
            return ERROR_PERFIL;
        }
        usuarios.add(usuario);
        if(!this.escribirArchivo()){
            usuarios.remove(usuario);
            return "Error al guardar el usuario en el archivo.";
        }
        return EXITO;
    }
    
    /**
     * Crea una instancia de una subclase de Usuario
     * @param perfil
     * @param correo
     * @param clave
     * @param apellido
     * @param nombre
     * @return 
     */
    private Usuario crearUsuarioPorPerfil(Perfil perfil, String correo, String clave, String apellido, String nombre){
        if(perfil == null)
            return null;
        switch(perfil){
            case CLIENTE:
                return new Cliente(correo, clave, apellido, nombre);
            case Perfil.ENCARGADO:
                return new Encargado(correo, clave, apellido, nombre);
            case Perfil.EMPLEADO:
                return new Empleado(correo, clave, apellido, nombre);
            default: return null;
        }
    }
    
    /**
     * Devuelve todos los usuarios.
     * @return 
     */
    @Override
    public List<Usuario> verUsuarios(){
        Collections.sort(usuarios);
        return new ArrayList<>(usuarios);
    }
    
    /**
     * Busca los usuarios cuyo apellido coincida, total o parcialmente, con el especificado.
     * @param apellido El apellido del usuario.
     * @return Un ArrayList de usuarios coincidentes.
     */
    @Override
    public List<Usuario> buscarUsuarios(String apellido){
        List<Usuario> usuariosCoincidentes= new ArrayList<>();
        String filtro = (apellido != null)? apellido.trim().toLowerCase() : "";
        for(Usuario u: usuarios){
            if(u.verApellido() != null && u.verApellido().toLowerCase().contains(filtro)){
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
        if(correo == null)
            return null;
        for(Usuario u: usuarios){
            if(u.verCorreo()!= null && u.verCorreo().equalsIgnoreCase(correo.trim()))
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
        int indice = usuarios.indexOf(usuario);
        usuarios.remove(usuario);
        if(!this.escribirArchivo()){
            usuarios.add(indice,usuario);
            return "Error al actualizar el archivo de usuarios.";
        }
        return EXITO;
    }
    
    /**
     *  Realiza los controles necesarios para validar o no los datos recibidos
     * @param correo
     * @param apellido
     * @param nombre
     * @param perfil
     * @param clave
     * @param claveRepetida
     * @return El resultado de la validacion
     */
    private String validarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
        if(correo == null ||!correo.contains("@")|| correo.contains(SEPARADOR) )
            return ERROR_CORREO;
        
        if(apellido == null || apellido.isBlank()||apellido.contains(SEPARADOR))
            return ERROR_APELLIDO;
        
        if(nombre == null||nombre.isBlank()||nombre.contains(SEPARADOR))
            return ERROR_NOMBRE;
        
        if(clave == null || clave.isBlank()||clave.contains(SEPARADOR))
            return ERROR_CLAVES;
        
        if(claveRepetida == null || claveRepetida.isBlank() || !clave.equals(claveRepetida))
            return ERROR_CLAVES;
        
        if(perfil == null)
            return ERROR_PERFIL;
        
        return VALIDACION_EXITO;
    }  
    
    /**
     * Verifica si existe otro usuario con el mismo correo
     * @param correo
     * @return true si el correo es repetido y false si no lo es
     */
      private boolean esCorreoRepetido(String correo){
        if(correo == null || usuarios.isEmpty())
            return false;
        for(Usuario u: usuarios){
            if(u.verCorreo() !=null && u.verCorreo().equalsIgnoreCase(correo.trim()))
                return true;
            }
        return false;
    }
      
      /**
       * Método que pasa todo lo que hay en la lista usuarios (memoria RAM) hacia el archivo Usuarios.txt(disco),
       * pisando el contenido anterior para que ambos queden sincronizados.
       */
      private boolean escribirArchivo(){
        try(BufferedWriter bw =new BufferedWriter (new FileWriter(archivo))){ 
            String perfil;
            Collections.sort(usuarios);
            for(Usuario usuario : usuarios){ 
                if (usuario instanceof Cliente) perfil = "Cliente";
                else if (usuario instanceof Encargado) perfil = "Encargado";
                else perfil = "Empleado";
                bw.write(usuario.verApellido() + SEPARADOR + usuario.verNombre()+ SEPARADOR + usuario.verCorreo() + SEPARADOR + usuario.verClave() + SEPARADOR + perfil);
                bw.newLine(); 
            }
            return true;
            }
            catch(IOException ex){
                System.out.println(ex.getMessage()); 
                return false;
            }
    }
      
      /**
       * Método que lee los renglones de Usuarios.txt, reconstruye cada objeto Usuario y los carga en la lista
       * usuarios.
       */
      private void leerArchivo(){
        if(!archivo.exists()){ 
            try{
                archivo.createNewFile();
            }catch(IOException ex){
                System.out.println(ex.getMessage());
                return;
            }
        }
        usuarios.clear();
        try (BufferedReader br=new BufferedReader(new FileReader(archivo))) { 
            String linea; 
            while((linea = br.readLine()) != null) { 
                if(linea.isBlank()) continue; 
                try{
                    String[] datos=linea.split(SEPARADOR);
                    if(datos.length<5){
                        continue;
                    }
                    String apellido = datos[0].trim();
                String nombre = datos[1].trim();
                String correo = datos[2].trim();
                String clave = datos [3].trim();
                Perfil perfil =this.convertirPerfil(datos [4]);
                
                Usuario u = this.crearUsuarioPorPerfil(perfil, correo, clave, apellido, nombre);
                if (u!=null && !esCorreoRepetido(correo))
                    usuarios.add(u);
            }catch(Exception ex){
                    System.out.println("Linea invalidada omitida en Usuarios.txt: "+ ex.getMessage());
                    }
        }
        } catch(IOException | NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                System.out.println(ex.getMessage()); 
            }
      }
      /**
       * Método auxiliar para convertir un String a enum de tipo Perfil.
       * @param texto
       * @return El texto convertido en el valor adecuado de Perfil
       */
      private Perfil convertirPerfil(String texto){ 
        if(texto == null)
            return null;
        switch (texto.trim()){
            case "Cliente":
            case "CLIENTE":
                return Perfil.CLIENTE;
            case "Encargado":
            case "ENCARGADO":
                return Perfil.ENCARGADO;
            case "Empleado":
            case "EMPLEADO":
                return Perfil.EMPLEADO;
            default:
                return null;
        } 
    }

    @Override
    /**
     * Verifica si los datos son validos y, si lo son, actualiza la lista de usuarios 
     * para modificar el usuario con estos datos
     */
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        if(usuario == null || !usuarios.contains(usuario)){
            return USUARIO_INEXISTENTE;
        }
        Perfil perfilActual = this.verPerfil(usuario);
        String resultadoValidacion = validarDatos(usuario.verCorreo(), apellido, nombre, perfilActual , clave, claveRepetida);
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }
        String apellidoAnterior=usuario.verApellido();
        String nombreAnterior=usuario.verNombre();
        String claveAnterior=usuario.verClave();
        
        usuario.asignarApellido(apellido.trim());
        usuario.asignarNombre(nombre.trim());
        usuario.asignarClave(clave);
        
        if(!this.escribirArchivo()){
            usuario.asignarApellido(apellidoAnterior);
            usuario.asignarNombre(nombreAnterior);
            usuario.asignarClave(claveAnterior);
            return "Error al guardar los cambios en el archivo.";
        }
        return EXITO;
    } 
    
    private Perfil verPerfil(Usuario usuario){
        if(usuario instanceof Cliente) 
            return Perfil.CLIENTE;
        if(usuario instanceof Encargado) 
            return Perfil.ENCARGADO;
        return Perfil.EMPLEADO;
    }
}
