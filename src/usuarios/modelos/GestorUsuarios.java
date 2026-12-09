/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import interfaces.IGestorUsuarios;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author tobias150
 */
public class GestorUsuarios implements IGestorUsuarios{
    //Atributos de la clase
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private static GestorUsuarios gestor;
    private static final String SEPARADOR = "-";
    private static final String NOMBRE_ARCHIVO = "Usuarios.txt";
    private static final String ESCRITURA_OK = "Se pudo guardar el usuario";
    private static final String USUARIO_BORRADO = "Usuario borrado exitosamente";
    private static final String ERROR_BORRADO = "No se puede borrar el usuario, porque tiene Pedidos";
    private static final String ESCRITURA_ERROR = "No se pudo escribir el usuario";
    private static final String LECTURA_OK = "Se pudo leer el archivo de Usuarios";
    private static final String LECTURA_ERROR = "No se pudo leer el archivo de Usuarios";
    private static final String CREACION_OK = "Se ha creado el archivo de Usuarios";
    private static final String CREACION_ERROR = "No se pudo crear el archivo de Usuarios";
    
    
    //Constructor privado de la clase
    private GestorUsuarios(){        
        this.leerArchivo();
    }
    
    //Metodo para poder crear una unica instancia de la clase
    public static GestorUsuarios instanciar(){
        if(gestor == null){
            gestor = new GestorUsuarios();
        }
        return gestor;
    }
    
    //<editor-fold defaultstate="collapsed" desc="Ver Usuarios">
    /**
     * Metodo que devuelve todos los usuarios creados
     * @return usuarios guardados
     */
    public ArrayList<Usuario> verUsuarios(){
        Collections.sort(usuarios);
        return usuarios;
    }
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Existe este Usuario">
    /**
     * Metodo que busca si existe el usuario creado
     * @param usuario usuario a buscar
     * @return true si existe, false si no existe
     */
    public boolean existeEsteUsuario(Usuario usuario){
        if(this.usuarios.contains(usuario)){
            return true;
        }
        return false;
    }
    
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Obtener Usuario">
    /**
     * Devuelve un usuario con el correo especificado, si no existe, devuelve null
     * @param correo correo del usuario
     * @return el usuario a buscar
     */
    public Usuario obtenerUsuario(String correo){
        for(Usuario u : usuarios){
            if(u.verCorreo().equals(correo))
                return u;
        }
        
        return null;
    }
//</editor-fold>

    /**
     * Crea un usario con correo, apellido, nombre, apellido, perfil y clave
     * @param correo correo del usuario
     * @param apellido apellido del usuario
     * @param nombre nombre del usuario
     * @param perfil perfil del usuario
     * @param clave clave del usuario
     * @param claveRepetida clave del usuario para verificar
     * @return una cadena con el resultado
     */
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        String resultado = this.validarDatos(correo, apellido, nombre, perfil, clave, claveRepetida);
        
        if(!resultado.equals(VALIDACION_EXITO)){
            return resultado;
        }
        
        Usuario u = null;
        switch(perfil){
            case CLIENTE:
                u = new Cliente(correo, clave, apellido, nombre);               
                break;
            case EMPLEADO:
                u = new Empleado(correo, clave, apellido, nombre);
                break;
            case ENCARGADO:
                u = new Encargado(correo, clave, apellido, nombre);              
                break;
        }
        
        if(!this.existeEsteUsuario(u)){
            usuarios.add(u);
            this.escribirUsuario(u);
            return EXITO;
        }
        return USUARIOS_DUPLICADOS;
    }

    //<editor-fold defaultstate="collapsed" desc="Buscar Usuarios">
    /**
     * busca un usuario por apellido seleccionado
     * @param apellido apellido a buscar
     * @return arrayList con usuarios del mismo apellido
     */
    @Override
    public ArrayList<Usuario> buscarUsuarios(String apellido) {
        ArrayList<Usuario> buscados = new ArrayList<>();
        
        for(int i = 0; i < usuarios.size(); i++){
            Usuario us = usuarios.get(i);
            if(us.verApellido().equals(apellido)){
                buscados.add(us);
            }
        }
        
        Collections.sort(buscados);
        return buscados;
    }
//</editor-fold>
    
    //<editor-fold defaultstate="collapsed" desc="Borrar Usuario">
    /**
     * borra un usuario seleccionado de la lista si fuera posible
     * @param usuario usuario a borrar
     * @return una cadena con el resultado
     */
    @Override
    public String borrarUsuario(Usuario usuario) {
        if(usuario == null || !usuarios.contains(usuario)){
            return USUARIO_INEXISTENTE;
        }
        
        if(usuario instanceof Cliente){
            GestorPedidos gp = GestorPedidos.instanciar();
            if(!gp.hayPedidosConEsteCliente((Cliente)usuario)){
                this.usuarios.remove(usuario);
                String resultado = this.modificarArchivo();
                System.out.println(resultado);
                return USUARIO_BORRADO;
            }
        }
        
        return ERROR_BORRADO;
    }
//</editor-fold>
    
    private String validarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
           if(correo == null || correo.isEmpty() || !correo.contains("@"))
               return ERROR_CORREO;
           if(nombre == null || nombre.isEmpty())
               return ERROR_NOMBRE;
           if(apellido == null || apellido.isEmpty())
               return ERROR_APELLIDO;          
           if(clave == null || claveRepetida == null || clave.isEmpty() || claveRepetida.isEmpty() || !clave.equals(claveRepetida))
               return ERROR_CLAVES;
           if(perfil == null)
               return ERROR_PERFIL;
           
           return VALIDACION_EXITO;
       }
    
    
        private String escribirUsuario(Usuario u){
           String linea;
           try(BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO, true))){
               linea = this.convertirUsuarioEnLinea(u);
               bw.write(linea);
               bw.newLine();
           }
           catch(IOException e){
               System.out.println(ESCRITURA_ERROR);
           }
           
           return ESCRITURA_OK;
       }
        
        private String modificarArchivo(){
           File f = new File(NOMBRE_ARCHIVO);
           if(f.exists()){
               try(BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))){
                   String linea;
                   for (Usuario u : usuarios){
                       linea = this.convertirUsuarioEnLinea(u);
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
        
        private String convertirUsuarioEnLinea(Usuario u){
           StringBuilder sb = new StringBuilder();
           sb.append(u.verCorreo()).append(SEPARADOR);
           sb.append(u.verApellido()).append(SEPARADOR);
           sb.append(u.verNombre()).append(SEPARADOR);
           sb.append(u.verClave()).append(SEPARADOR);
           sb.append(u.verPerfil());
           return sb.toString();
       }
        
        private String leerArchivo(){
        File archivoUsuarios = new File(NOMBRE_ARCHIVO);
        
        if(!archivoUsuarios.exists()){
            try{
                archivoUsuarios.createNewFile();
                System.out.println(CREACION_OK);
            }
            catch(IOException e){
                System.out.println(CREACION_ERROR);
            }
        }
        
        try(BufferedReader br = new BufferedReader(new FileReader(archivoUsuarios))){
            String linea;
            
            if (usuarios != null || !usuarios.isEmpty()){
                usuarios.clear();
            }
            
            while((linea = br.readLine()) != null){
                
                if(linea.isBlank()){
                    continue;
                }
                
                String cadenaUsuario[] = linea.split(SEPARADOR);
                String correo = cadenaUsuario[0];
                String apellido = cadenaUsuario[1];
                String nombre = cadenaUsuario[2];
                String clave = cadenaUsuario[3];
                Perfil perfil = Perfil.devolverPerfil(cadenaUsuario[4]);
                
                
                Usuario unUsuario;
                
                switch(perfil){
                    case CLIENTE :
                        unUsuario = new Cliente(correo, clave, apellido, nombre);
                        usuarios.add(unUsuario);
                        break;
                    case EMPLEADO :
                        unUsuario = new Empleado(correo, clave, apellido, nombre);
                        usuarios.add(unUsuario);
                        break;
                    case ENCARGADO :
                        unUsuario = new Encargado(correo, clave, apellido, nombre); 
                        usuarios.add(unUsuario);
                        break;
                    }                
                }
            }
            catch(IOException e){
                return LECTURA_ERROR;
            }
        
            return LECTURA_OK;
        }

        //<editor-fold defaultstate="collapsed" desc="Modificar Usuario">
        /**
         * modifica un usuario que ya existe en Usuarios
         * @param usuario usuario a modificar
         * @param correo correo del usuario
         * @param apellido apellido del usuario
         * @param nombre nombre del usuario
         * @param clave clave del usuario
         * @param claveRepetida clave repetida del usuario
         * @return una cadena con el resultado
         */
        @Override
        public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
            String validacionDatos;
            
            if(!this.existeEsteUsuario(usuario)){
                return USUARIO_INEXISTENTE;
            }
            
            validacionDatos = this.validarDatos(correo, apellido, nombre, usuario.verPerfil(), clave, claveRepetida);
            
            if(!validacionDatos.equals(VALIDACION_EXITO)){
                return validacionDatos;
            }
            
            Usuario usuarioModificado = usuario;
            
            usuarioModificado.asignarApellido(apellido);
            usuarioModificado.asignarNombre(nombre);
            usuarioModificado.asignarClave(clave);
            
            usuarios.set(usuarios.indexOf(usuario), usuarioModificado);
            this.modificarArchivo();
            return EXITO;
        }
//</editor-fold>
}
