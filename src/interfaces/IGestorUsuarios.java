/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import usuarios.modelos.Usuario;
import usuarios.modelos.Perfil;

/**
 *
 * @author lourdes
 */
public interface IGestorUsuarios {

    public String crearUsuario(String correo, String apellido,
            String nombre, Perfil perfil, String clave, String claveRepetida);

    public List<Usuario> verUsuarios();

    public List<Usuario> buscarUsuarios(String apellido);

    public String borrarUsuario(Usuario usuario);

    public boolean existeEsteUsuario(Usuario usuario);

    public Usuario obtenerUsuario(String correo);
    String EXITO = "Usuario creado con éxito";
    String ERROR_CORREO = "El correo del usuario es incorrecto";
    String ERROR_APELLIDO = "El apellido del usuario es incorrecto";
    String ERROR_NOMBRE = "El nombre del usuario es incorrecto";
    String ERROR_CLAVES = "Las claves del usuario son incorrectas";
    String ERROR_PERFIL = "El perfil del usuario es incorrecto";
    String USUARIOS_DUPLICADOS = "Ya existe un usuario con ese correo";
    String VALIDACION_EXITO = "Los datos del usuario son correctos";
}
