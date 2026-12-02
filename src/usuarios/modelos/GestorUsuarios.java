/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import principal.controladores.interfaces.IGestorUsuarios;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 * Gestiona el alta, baja y consulta de los {@link Usuario usuarios} del sistema
 * ({@link Cliente}, {@link Empleado} y {@link Encargado}).
 * <p>
 * Implementa {@link IGestorUsuarios} aplicando el patrón Singleton y garantiza
 * la unicidad de los usuarios según su dirección de correo electrónico.
 *
 * @author homep
 */
public class GestorUsuarios implements IGestorUsuarios{
     /** Lista en memoria que almacena los usuarios registrados. */
    private static final List<Usuario> usuarios = new ArrayList<>();
    /** Comparador que ordena usuarios alfabéticamente por apellido y luego por nombre sin distinguir mayúsculas. */
    private final Comparator<Usuario> comparadorApellyNom = Comparator.comparing(Usuario::verApellido,String.CASE_INSENSITIVE_ORDER).thenComparing(Usuario::verNombre,String.CASE_INSENSITIVE_ORDER);

    //=======================
    //      Singleton
    //=======================
<<<<<<< HEAD
    private static final GestorUsuarios instancia = new GestorUsuarios();
    public GestorUsuarios(){}
=======
>>>>>>> 51de186c92a2d132dc56cedc02f7e45b7b1e58c8
    
    /**
     * Instancia única de {@link GestorUsuarios} creada de forma anticipada.
     */
    private static final GestorUsuarios instancia = new GestorUsuarios();
    /**
     * Inicializa la instancia única del gestor de usuarios.
     */
    private GestorUsuarios(){}
    /**
     * Obtiene la instancia única de {@link GestorUsuarios}.
     *
     * @return instancia única del gestor de usuarios
     */
    public static GestorUsuarios instanciar(){
        return instancia;
    }
    /**
     * Valida los datos requeridos para crear un nuevo {@link Usuario} y comprueba
     * que no exista otro usuario registrado con el mismo correo electrónico.
     *
     * @param correo dirección de correo electrónico, no {@code null} y con carácter {@code @}
     * @param apellido apellido del usuario, no {@code null} ni vacío
     * @param nombre nombre del usuario, no {@code null} ni vacío
     * @param perfil {@link Perfil} del usuario, no {@code null}
     * @param clave contraseña de acceso, no {@code null} ni vacía
     * @param claveRepetida confirmación de la contraseña, igual a {@code clave}
     * @return {@link #VALIDACION_EXITO} si todos los datos son válidos, o la constante de error correspondiente
     */
    private String corroborarDatos(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
        if (correo == null || !correo.contains("@"))
            return ERROR_CORREO;
        if (apellido == null || apellido.isBlank())
            return ERROR_APELLIDO;
        if (nombre == null || nombre.isBlank()){
            return ERROR_NOMBRE;
        }
        if (clave == null|| clave.isBlank() || !clave.equals(claveRepetida) || claveRepetida == null || claveRepetida.isBlank())
            return ERROR_CLAVES;
        if (perfil == null)
            return ERROR_PERFIL;
        Usuario u = new Cliente(correo, clave, apellido, nombre);
        if (GestorUsuarios.usuarios.contains(u))
            return USUARIOS_DUPLICADOS;
        
        return VALIDACION_EXITO;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida){
        String proceso = corroborarDatos(correo, apellido, nombre, perfil, clave, claveRepetida);
        System.out.println();
        
        if (proceso.equals(VALIDACION_EXITO)){
            switch (perfil){
                case Perfil.CLIENTE -> {
                    Usuario u = new Cliente(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u);
                    return EXITO;
                }
                
                case Perfil.EMPLEADO -> {
                    Usuario u1 = new Empleado(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u1);
                    return EXITO;
                }
                
                case Perfil.ENCARGADO -> {
                    Usuario u2 = new Encargado(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u2);
                    return EXITO;
                }
            }
            
        }
        return proceso;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public List<Usuario> verUsuarios(){
        Collections.sort(GestorUsuarios.usuarios,comparadorApellyNom);
        return GestorUsuarios.usuarios;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public List<Usuario> buscarUsuarios(String apellido) {
        List<Usuario> usuariosCoincidentes = new ArrayList<>();
        if (apellido == null) {
            return usuariosCoincidentes;
        }
        for (Usuario u : usuarios) {
            if (u.verApellido() != null && u.verApellido().toLowerCase().contains(apellido.toLowerCase())) {
                usuariosCoincidentes.add(u);
            }
        }
        Collections.sort(usuariosCoincidentes, comparadorApellyNom);
        return usuariosCoincidentes;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existeEsteUsuario(Usuario usuario){
        return usuarios.contains(usuario);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public Usuario obtenerUsuario(String correo){
        if (correo == null) {
            return null;
        }
        for (Usuario u: usuarios){
            if (u.verCorreo().equals(correo)){
                return u;
            }
        }
        return null;
    }
    /**
     * {@inheritDoc}
     * <p>
     * Si el usuario es un {@link Cliente}, verifica previamente mediante
     * {@link GestorPedidos#hayPedidosConEsteCliente(Cliente)} que no posea pedidos asociados.
     */
    @Override
    public String borrarUsuario(Usuario usuario) {
        if (usuario == null || !usuarios.contains(usuario)) {
            return ERROR_NO_EXISTE;
        }
        if (usuario instanceof Cliente && GestorPedidos.instanciar().hayPedidosConEsteCliente((Cliente) usuario)) {
            return ERROR_USUARIO_CON_PEDIDOS;
        }
        usuarios.remove(usuario);
        return EXITO_BORRAR;
    }
}
