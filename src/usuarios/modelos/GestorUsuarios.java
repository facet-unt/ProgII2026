/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;
/**
 *
 * @author luciano
 */
import interfaces.IGestorPedidos;
import java.util.List;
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
public class GestorUsuarios implements IGestorUsuarios{
    
    private static GestorUsuarios gestor;
    private List<Usuario> usuarios;

    private GestorUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public static GestorUsuarios instanciar() {
        if (gestor == null) {
            gestor = new GestorUsuarios();
            gestor.abrirArchivo();
        }
        return gestor;
    }

    private String validarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        if (correo == null || !correo.contains("@")) {
            return ERROR_CORREO;
        }
        if (apellido == null || apellido.trim().isEmpty()) {
            return ERROR_APELLIDO;
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            return ERROR_NOMBRE;
        }
        if (perfil == null) {
            return ERROR_PERFIL;
        }
        if (clave == null || clave.trim().isEmpty() || claveRepetida == null || !clave.equals(claveRepetida)) {
            return ERROR_CLAVES;
        }
        return VALIDACION_EXITO;
    }
    
@Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        String resultadoValidacion = validarDatos(correo, apellido, nombre, perfil, clave, claveRepetida);
        if (!resultadoValidacion.equals(VALIDACION_EXITO)) {
            return resultadoValidacion;
        }

        Usuario nuevoUsuario = null;
        switch (perfil) {
            case CLIENTE -> nuevoUsuario = new Cliente(correo, clave, apellido, nombre);
            case EMPLEADO -> nuevoUsuario = new Empleado(correo, clave, apellido, nombre);
            case ENCARGADO -> nuevoUsuario = new Encargado(correo, clave, apellido, nombre);
        }

        if (this.usuarios.contains(nuevoUsuario)) {
            return USUARIOS_DUPLICADOS;
        }
        this.usuarios.add(nuevoUsuario);
        this.guardarArchivo();
        return EXITO;
    }
@Override
    public List<Usuario> verUsuarios() {
        Collections.sort(this.usuarios);
        return this.usuarios;
    }

@Override
    public List<Usuario> verClientes() {
        List<Usuario> clientes = new ArrayList<>();
        for (Usuario u : this.usuarios)
            if(u.verPerfil() == Perfil.CLIENTE){
                clientes.add(u);
            }
        return clientes;
    }
    
@Override
    public List<Usuario> buscarUsuarios(String apellido) {
        List<Usuario> encontrados = new ArrayList<>();
        if (apellido != null) {
            for (Usuario u : this.usuarios) {
                if (u.verApellido().toLowerCase().contains(apellido.toLowerCase())) {
                    encontrados.add(u);
                }
            }
        }
        Collections.sort(encontrados);
        return encontrados;
    }
@Override
    public boolean existeEsteUsuario(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        return this.usuarios.contains(usuario);
    }
@Override
    public Usuario obtenerUsuario(String correo) {
        if (correo != null) {
            for (Usuario u : this.usuarios) {
                if (u.verCorreo().equalsIgnoreCase(correo)) {
                    return u;
                }
            }
        }
        return null;
    }
@Override    
    public String borrarUsuario(Usuario usuario) {
 
    if (usuario instanceof Cliente cliente) {
        IGestorPedidos gp = GestorPedidos.instanciar();
        if (gp.hayPedidosConEsteCliente(cliente)) {
            return ERROR_BORRAR_USUARIO; 
        }
    }

    this.usuarios.remove(usuario);
    this.guardarArchivo();
    return USUARIO_BORRADO;
}
    
    @Override
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        String validacionDatos;
        
        if(!this.existeEsteUsuario(usuario)){
            return USUARIO_NO_EXISTE;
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
        this.guardarArchivo();
        return EXITO;
    }
    
@Override
public void abrirArchivo(){
   File f = new File(NOMBRE_ARCHIVO);
        if (f.exists()) {
            try (BufferedReader buff = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = buff.readLine()) != null) {
                    String[] atributos = linea.split(SEPARADOR);
                    Perfil perfil = Perfil.valueOf(atributos[0].toUpperCase());
                    String nombre = atributos[1];
                    String apellido = atributos[2];
                    String correo = atributos[3];
                    String clave = atributos[4];
                    this.crearUsuario(correo, apellido, nombre, perfil, clave, clave);
                }
            } catch (IOException ioe) {
                System.out.println(LECTURA_ERROR);
            }
        } else {
            try {
                if (f.getParentFile() != null && !f.getParentFile().exists()) {
                    f.getParentFile().mkdirs();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
            } catch (IOException ex) {
                System.out.println(CREACION_ERROR);
            }
        }
    }

@Override
public String aCSV(Usuario u) {
    return u.verPerfil() + SEPARADOR + u.verNombre() + SEPARADOR + u.verApellido() + SEPARADOR + u.verCorreo() + SEPARADOR + u.verClave();
}

@Override
public void guardarArchivo(){
    File f = new File(NOMBRE_ARCHIVO);
        if (f.exists()) {
            try (BufferedWriter buff = new BufferedWriter(new FileWriter(f))) {
                for (Usuario u : this.usuarios) {
                    String producto = aCSV(u);
                    buff.write(producto);
                    buff.newLine();
                }
            } catch (IOException ioe) {
                System.out.println(ESCRITURA_ERROR);
            }
        }
    }

}


    
