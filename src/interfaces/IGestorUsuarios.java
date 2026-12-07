/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

/**
 *
 * @author luciano
 */

import java.util.List;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;

public interface IGestorUsuarios {
    public static final String EXITO = "Usuario creado/modificado con éxito";
    public static final String ERROR_CORREO = "El correo del usuario es incorrecto";
    public static final String ERROR_APELLIDO = "El apellido del usuario es incorrecto";
    public static final String ERROR_NOMBRE = "El nombre del usuario es incorrecto";
    public static final String ERROR_CLAVES = "Las claves especificadas no coinciden o son incorrectas";
    public static final String ERROR_PERFIL = "El perfil del usuario es incorrecto";
    public static final String USUARIOS_DUPLICADOS = "Ya existe un usuario con ese correo";
    public static final String VALIDACION_EXITO = "Los datos del usuario son correctos";
    public static final String USUARIO_BORRADO = "Usuario borrado con éxito";
    public static final String ERROR_BORRAR_USUARIO = "No se puede borrar el usuario porque tiene pedidos asociados";
    public static final String USUARIO_NO_EXISTE = "El usuario no existe";
    public static final String NOMBRE_ARCHIVO = "./src/media/usuarios.txt";
    public static final String SEPARADOR = ";";
    public static final String LECTURA_ERROR = "Error al leer los usuarios";
    public static final String CREACION_ERROR = "Error al crear el archivo de usuarios";
    public static final String LECTURA_OK = "Se pudieron leer los usuarios";
    public static final String CREACION_OK = "Se pudo crear el archivo de usuarios";
    public static final String ESCRITURA_OK = "Se pudieron guardar los usuarios";
    public static final String ESCRITURA_ERROR = "Error al guardar los usuarios";

    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida);
    public List<Usuario> verUsuarios();
    public List<Usuario> buscarUsuarios(String apellido);
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida);
    public String borrarUsuario(Usuario usuario);
    public boolean existeEsteUsuario(Usuario usuario);
    public Usuario obtenerUsuario(String correo);
    public List<Usuario> verClientes();
    public void abrirArchivo();
    public String aCSV(Usuario u);
    public void guardarArchivo();
}