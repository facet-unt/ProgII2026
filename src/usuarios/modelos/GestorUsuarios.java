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
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author leand
 */
public class GestorUsuarios implements IGestorUsuarios 
{
    private static final String NOMBRE_ARCHIVO = "usuarios.txt";
    private static final String SEPARADOR = ";";
    private final IGestorPedidos gp = GestorPedidos.instanciar();
    List<Usuario> usuarios = new ArrayList<>();
    private static GestorUsuarios gestorU;
    
    
    private GestorUsuarios(){   
         if (new File(NOMBRE_ARCHIVO).exists()) {
        leerArchivo();
    } else {
        guardarArchivo();
    }
    }
    
    public static GestorUsuarios instanciar()
    {
        if(gestorU == null)
        {
            gestorU = new GestorUsuarios();
        }
        return gestorU;
    }
    
    private String verificarDatosGeneral(String apellido,String nombre, String clave, String claveRepetida){
        if (apellido == null || apellido.trim().isEmpty() ||  apellido.contains(SEPARADOR)) 
        {
            return ERROR_APELLIDO;   
        }
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(SEPARADOR)) 
        {
            return ERROR_NOMBRE;   
        }
        if (clave == null || clave.trim().isEmpty() || clave.contains(SEPARADOR)) 
        {
            return ERROR_CLAVES;   
        }
        if (claveRepetida == null || !claveRepetida.equals(clave) || claveRepetida.contains(SEPARADOR)) 
        {
            return ERROR_CLAVES;
        }
        return VALIDACION_EXITO;
    }
    
    private String verificarDatosUsuario(String correo, String apellido,String nombre,Perfil perfil, String clave, String claveRepetida){
        if (correo == null || correo.trim().isEmpty() || !correo.contains("@")|| correo.contains(SEPARADOR)) {
            return ERROR_CORREO;
        }
        if (perfil == null){
            return ERROR_PERFIL;
        }
        return verificarDatosGeneral(apellido, nombre, clave, claveRepetida);
    }
    
    private Usuario instanciarUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave) {
        return switch (perfil) {
            case CLIENTE -> new Cliente(correo, clave, apellido, nombre);
            case EMPLEADO -> new Empleado(correo, clave, apellido, nombre);
            case ENCARGADO -> new Encargado(correo, clave, apellido, nombre);
        };
    }
    
    public String crearUsuario(String correo, String apellido,String nombre, Perfil perfil, String clave, String claveRepetida)
    {
        String verificacion = verificarDatosUsuario (correo, apellido, nombre, perfil ,clave, claveRepetida);
        if(verificacion.equals(VALIDACION_EXITO))
        {
            Usuario u = null;
            switch(perfil)
            {
                case CLIENTE -> u = new Cliente (correo, clave, apellido, nombre);
                case EMPLEADO -> u = new Empleado (correo, clave, apellido, nombre);
                case ENCARGADO -> u = new Encargado (correo, clave, apellido, nombre);
                default -> { 
                    return ERROR_PERFIL;
                }
            }
            if (usuarios.contains(u)) 
            {
                return USUARIOS_DUPLICADOS;
            }
            else{
                usuarios.add(u);
                guardarArchivo();
                return EXITO;
            }
        }
        return verificacion;
    }
    
    private void ordenar(List<Usuario> ordenados){
        ordenados.sort((u1, u2) -> {
         int resultado = u1.verApellido().compareToIgnoreCase(u2.verApellido());
            if(resultado == 0){
            return u1.verNombre().compareToIgnoreCase(u2.verNombre());
            }
            return resultado;
            });
    }
    
    public List<Usuario> verUsuarios()
    {
        ordenar(usuarios);
        return usuarios;
    }
    
    public List<Usuario> buscarUsuarios(String apellido)
    {
        if (apellido == null || apellido.trim().isEmpty()) {
            return verUsuarios();
        }
        String filtro = apellido.trim().toLowerCase();
        List<Usuario> encontrados = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.verApellido().toLowerCase().contains(filtro)) {
                encontrados.add(u);
            }
        }
        ordenar(encontrados);
        return encontrados;
    }
    
    public boolean existeEsteUsuario(Usuario usuario){
        return usuarios.contains(usuario);
    }
    
    public Usuario obtenerUsuario(String correo){
        if(correo == null){
            return null;
        }
        for (Usuario u : usuarios) 
        {
            if (u.verCorreo().equals(correo)){
                return u;
            }
        }
        return null;
    }
    
    public String borrarUsuario(Usuario usuario)
    {
        if (usuario == null || !usuarios.contains(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        if (usuario instanceof Cliente && gp.hayPedidosConEsteCliente((Cliente) usuario)) {
            return PEDIDO_CON_CLIENTE;
        }

        usuarios.remove(usuario);
        guardarArchivo();
        return EXITO;
    }
    
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida){
        if (usuario == null || !usuarios.contains(usuario)){
            return USUARIO_INEXISTENTE;
        }
        String verificacion = verificarDatosGeneral(apellido, nombre, clave, claveRepetida);
        if (!verificacion.equals(VALIDACION_EXITO)){
            return verificacion;
        }
        usuario.asignarApellido(apellido.trim());
        usuario.asignarNombre(nombre.trim());
        usuario.asignarClave(clave);
        guardarArchivo();
        return EXITO;  
        }
    
    private void leerArchivo() {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] datos = linea.split(SEPARADOR);
                if (datos.length == 5) {
                    Usuario u = instanciarUsuario(
                            datos[0],
                            datos[1],
                            datos[2],
                            Perfil.valueOf(datos[3]),
                            datos[4]);
                    if (!usuarios.contains(u)) {
                        usuarios.add(u);
                    }
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error al leer el archivo de usuarios: " + e.getMessage());
        }
    }

    private void guardarArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            for (Usuario u : usuarios) {
                String linea = String.join(SEPARADOR,
                        u.verCorreo(),
                        u.verApellido(),
                        u.verNombre(),
                        u.verPerfil().name(),
                        u.verClave());
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo de usuarios: " + e.getMessage());
        }
    }
}
