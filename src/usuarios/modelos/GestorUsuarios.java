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
 * @author Arebalo
 */
public class GestorUsuarios implements IGestorUsuarios{
    private static final String NOMBRE_ARCHIVO = "usuarios.txt";
    private static final String SEPARADOR = ";";   
    private static final String ESCRITURA_ERROR ="Error al guardar el usuario";
    private static GestorUsuarios gestor;
    
    private List<Usuario> usuarios = new ArrayList<>();
    
          
            
 //Singleton
    
    private GestorUsuarios(){
        this.leerArchivo();
    }
    public static GestorUsuarios instanciar(){
        if(gestor == null){
            gestor = new GestorUsuarios();
        }
        return gestor;
    }
    
    //===========================================================
    //     Metodos auxiliares para la persistencia de datos
    //===========================================================
    private void leerArchivo(){
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                return;
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    String[] datos = linea.split(SEPARADOR);
                    if (datos.length == 5) {
                        String correo = datos[0].trim();
                        String apellido = datos[1].trim();
                        String nombre = datos[2].trim();
                        Perfil perfil = Perfil.valueOf(datos[3].trim());
                        String clave = datos[4].trim();

                        Usuario u = null;
                        switch (perfil) {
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
                        if (u != null && !this.usuarios.contains(u)) {
                            this.usuarios.add(u);
                        }
                    }
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            }
        
    }
    
    private boolean escribirArchivo(){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            for (Usuario u : this.usuarios) {
                Perfil perfil = obtenerPerfilDeUsuario(u);
                if (perfil != null) {
                    String linea = u.verCorreo() + SEPARADOR
                            + u.verApellido() + SEPARADOR
                            + u.verNombre() + SEPARADOR
                            + perfil.name() + SEPARADOR
                            + u.verClave();
                    bw.write(linea);
                    bw.newLine();
                }
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    
    private Perfil obtenerPerfilDeUsuario(Usuario u) {
        if (u instanceof Cliente) {
            return Perfil.CLIENTE;
        } else if (u instanceof Empleado) {
            return Perfil.EMPLEADO;
        } else if (u instanceof Encargado) {
            return Perfil.ENCARGADO;
        }
        return null;
    }
    //========================================================
    //                Validador de datos
    //========================================================        
    private String validarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
    if (correo == null || correo.trim().isEmpty() || !correo.contains("@") || correo.contains(SEPARADOR)) {
        return ERROR_CORREO;
    }
    if (apellido == null || apellido.trim().isEmpty() || apellido.contains(SEPARADOR)) {
        return ERROR_APELLIDO;
    }
    if (nombre == null || nombre.trim().isEmpty() || nombre.contains(SEPARADOR)) {
        return ERROR_NOMBRE;
    }
    if (perfil == null) {
        return ERROR_PERFIL;
    }
    if (clave == null || clave.trim().isEmpty() || claveRepetida == null || claveRepetida.trim().isEmpty() || !clave.equals(claveRepetida) || clave.contains(SEPARADOR)) {
        return ERROR_CLAVES;
    }
    return VALIDACION_EXITO;
}
    //================================================
    //              Creador de usuarios
    //================================================
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        String validacion = validarDatos(correo, apellido, nombre, perfil, clave, claveRepetida);
        if (!validacion.equals(VALIDACION_EXITO)) {
            return validacion;
        }
        Usuario nuevoUsuario = null;
        switch (perfil) {
            case CLIENTE:
                nuevoUsuario = new Cliente(correo, clave, apellido, nombre);
            break;
            case EMPLEADO:
                nuevoUsuario = new Empleado(correo, clave, apellido, nombre);
            break;
            case ENCARGADO:
                nuevoUsuario = new Encargado(correo, clave, apellido, nombre);
            break;
        }
        if (this.usuarios.contains(nuevoUsuario)) {
            return USUARIOS_DUPLICADOS;
        }
        this.usuarios.add(nuevoUsuario);
        if (!this.escribirArchivo()) {
            this.usuarios.remove(nuevoUsuario);
            return ESCRITURA_ERROR;
        }
    return EXITO;
    }
    //======================================================================================
    //              Metodo para modificar usuarios
    //======================================================================================
    @Override
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        if (usuario == null || !this.usuarios.contains(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        Perfil perfilActual = obtenerPerfilDeUsuario(usuario);
        String validacion = validarDatos(usuario.verCorreo(), apellido, nombre, perfilActual, clave, claveRepetida);
        if (!validacion.equals(VALIDACION_EXITO)) {
            return validacion;
        }

        String apellidoAnterior = usuario.verApellido();
        String nombreAnterior = usuario.verNombre();
        String claveAnterior = usuario.verClave();

        usuario.asignarApellido(apellido.trim());
        usuario.asignarNombre(nombre.trim());
        usuario.asignarClave(clave);

        if (!this.escribirArchivo()) {
            usuario.asignarApellido(apellidoAnterior);
            usuario.asignarNombre(nombreAnterior);
            usuario.asignarClave(claveAnterior);
        }
        return EXITO;
    }
    //==============================================
    //      Devolver todos los usuarios
    //==============================================
    @Override
    public List<Usuario> verUsuarios(){
        this.usuarios.sort(new CompararApellido().thenComparing(new CompararNombre()));
        return this.usuarios;
    }
    //===============================================
    //  Buscar usuarios por apellido
    //===============================================
    @Override
    public List<Usuario> buscarUsuarios(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            return this.verUsuarios();
        }
        List<Usuario> resultado = new ArrayList<>();
        String buscado = apellido.trim().toLowerCase();
        for (Usuario u : this.usuarios) {
            if (u.verApellido() != null && u.verApellido().toLowerCase().contains(buscado)) {
                resultado.add(u);
            }
    }
    resultado.sort(new CompararApellido().thenComparing(new CompararNombre()));
    return resultado;
    }
    //================================================================
    //          Comprobar si un usuario existe o no
    //================================================================
    @Override
    public boolean existeEsteUsuario(Usuario usuario){
        if (usuario == null){
            return false;
        }
        return this.usuarios.contains(usuario);
    }
    //================================================================
    //          Obtener un usuario por su correo
    //================================================================
    @Override
    public Usuario obtenerUsuario(String correo){
        if(correo == null || correo.trim().isEmpty()){
            return null;
        }
        for (Usuario u : this.usuarios){
            if (u.verCorreo() != null && u.verCorreo().equalsIgnoreCase(correo.trim())){
                return u;
            }
        }
        return null;
    }
    //===============================================================
    //                  Borrar un usuario
    //===============================================================
    
    @Override
public String borrarUsuario(Usuario usuario) {
    if (usuario == null || !this.usuarios.contains(usuario)) {
            return USUARIO_INEXISTENTE;
        }

        if (usuario instanceof Cliente) {
            IGestorPedidos gp = GestorPedidos.instanciar();
            if (gp.hayPedidosConEsteCliente((Cliente) usuario)) {
                return PEDIDO_CON_CLIENTE;
            }
        }

        int indice = this.usuarios.indexOf(usuario);
        this.usuarios.remove(usuario);
        if (!this.escribirArchivo()) {
            this.usuarios.add(indice, usuario);
        }
        return EXITO;
}
}
