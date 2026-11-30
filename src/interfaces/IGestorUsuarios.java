/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;

/**
 * Define el contrato de operaciones para la gestión de los {@link Usuario usuarios}
 * del sistema y centraliza las constantes de mensajes de validación y resultado.
 *
 * @author foxeen
 */
public interface IGestorUsuarios {
    
    /** Mensaje devuelto al crear o modificar un usuario correctamente. */
    public static final String EXITO = "Usuario creado/modificado con exito";
    
    /** Mensaje devuelto al eliminar un usuario correctamente. */
    public static final String EXITO_BORRAR = "Usuario borrado con exito";
    
    /** Mensaje de error cuando el correo electrónico del usuario es inválido. */
    public static final String ERROR_CORREO = "El correo del usuario es incorrecto";
    
    /** Mensaje de error cuando el usuario indicado no se encuentra registrado. */
    public static final String ERROR_NO_EXISTE = "El Usuario no existe ";
    
    /** Mensaje de error cuando el apellido del usuario es {@code null} o está vacío. */
    public static final String ERROR_APELLIDO = "El apellido del usuario es incorrecto";
    
    /** Mensaje de error cuando el nombre del usuario es {@code null} o está vacío. */
    public static final String ERROR_NOMBRE = "El nombre del usuario es incorrecto";
    
    /** Mensaje de error cuando las claves son inválidas o no coinciden entre sí. */
    public static final String ERROR_CLAVES = "Las claves especificadas no coinciden o son incorrectas";
    
    /** Mensaje de error cuando el {@link Perfil} del usuario es {@code null}. */
    public static final String ERROR_PERFIL = "El perfil del usuario es incorrecto";
    
    /** Mensaje de error cuando ya existe un usuario registrado con el mismo correo. */
    public static final String USUARIOS_DUPLICADOS = "Ya existe un usuario con ese correo";
    
    /** Mensaje interno que indica que todos los datos del usuario superaron la validación. */
    public static final String VALIDACION_EXITO = "Los datos del usuario son correctos";
    
    /** Mensaje de error cuando se intenta borrar un usuario que posee pedidos asociados. */
    public static final String ERROR_USUARIO_CON_PEDIDOS = "No se puede borrar el usuario porque tiene pedidos asociados";
    
    /**
     * Crea y registra un nuevo {@link Usuario} según el {@link Perfil} indicado,
     * previa validación de sus datos.
     *
     * @param correo dirección de correo electrónico única del usuario
     * @param apellido apellido del usuario
     * @param nombre nombre del usuario
     * @param perfil {@link Perfil} que determina el tipo de usuario a instanciar
     * @param clave contraseña de acceso
     * @param claveRepetida confirmación de la contraseña de acceso
     * @return mensaje con el resultado de la operación
     */
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida);
    
    /**
     * Devuelve todos los usuarios registrados ordenados alfabéticamente por apellido
     * y luego por nombre.
     *
     * @return listado completo y ordenado de usuarios
     */
    public List<Usuario> verUsuarios();
    
    /**
     * Busca los usuarios cuyo apellido coincida total o parcialmente con el texto indicado,
     * ordenados alfabéticamente por apellido y luego por nombre.
     *
     * @param apellido texto total o parcial a buscar en el apellido
     * @return listado ordenado con los usuarios coincidentes, o vacío si no hay resultados
     */
    public List<Usuario> buscarUsuarios(String apellido);
    
    /**
     * Elimina un {@link Usuario} registrado siempre que no tenga pedidos asociados.
     *
     * @param usuario usuario que se desea eliminar
     * @return mensaje con el resultado de la operación
     */
    public String borrarUsuario(Usuario usuario);
    
    /**
     * Verifica si el {@link Usuario} especificado se encuentra registrado.
     *
     * @param usuario usuario cuya existencia se desea comprobar
     * @return {@code true} si el usuario existe; {@code false} en caso contrario
     */
    public boolean existeEsteUsuario(Usuario usuario);
    
    /**
     * Obtiene el {@link Usuario} correspondiente al correo electrónico especificado.
     *
     * @param correo dirección de correo electrónico del usuario buscado
     * @return usuario encontrado, o {@code null} si no existe ninguno con ese correo
     */
    public Usuario obtenerUsuario(String correo);
}
