/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;


import interfaces.IGestorUsuarios;
import java.io.*;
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
    
    private static final String BASE_DE_DATOS = "./src/media/usuarios.txt";
    private static final String DIR = "./src/media";
    private static final String LECTURA_OK = "Se pudieron leer los usuarios";
    private static final String LECTURA_ERROR = "Error al leer los usuarios";
    private static final String CREACION_OK = "Se pudo crear el archivo de usuarios";
    private static final String CREACION_ERROR = "Error al crear el archivo de usuarios";
    private static final String ESCRITURA_OK = "Se pudieron guardar los usuarios";
    private static final String ESCRITURA_ERROR = "Error al guardar los usuarios";
    //=======================
    //      Singleton
    //=======================
    
    /**
     * Instancia única de {@link GestorUsuarios} creada de forma anticipada.
     */
    private static final GestorUsuarios instancia = new GestorUsuarios();
    /**
     * Inicializa la instancia única del gestor de usuarios.
     */
    private GestorUsuarios(){
        obtenerUsuariosDesdeTXT();
    }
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
        if (correo == null || !correo.contains("@") || correo.contains(Usuario.SEPARADOR))
            return ERROR_CORREO;
        if (apellido == null || apellido.isBlank() || apellido.contains(Usuario.SEPARADOR))
            return ERROR_APELLIDO;
        if (nombre == null || nombre.isBlank() || nombre.contains(Usuario.SEPARADOR)){
            return ERROR_NOMBRE;
        }
        if (clave == null || clave.isBlank() || claveRepetida == null || claveRepetida.isBlank() || !clave.equals(claveRepetida) || clave.contains(Usuario.SEPARADOR))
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
        
        if(proceso.equals(VALIDACION_EXITO)){
            switch (perfil){
                case Perfil.CLIENTE -> {
                    Usuario u = new Cliente(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u);
                }
                
                case Perfil.EMPLEADO -> {
                    Usuario u1 = new Empleado(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u1);
                }
                
                case Perfil.ENCARGADO -> {
                    Usuario u2 = new Encargado(correo, clave, apellido, nombre);
                    GestorUsuarios.usuarios.add(u2);
                }
            }
            if(this.subirUsuarios().equals(ESCRITURA_ERROR)) {
                    GestorUsuarios.usuarios.remove(obtenerUsuario(correo));
                    return ESCRITURA_ERROR;
                }
                return EXITO;
            }
            return proceso;
            
        }
        
        /**
         * {@inheritDoc}
         * <p>
         * Actualiza apellido, nombre y clave del usuario sin modificar su correo ni
         * su {@link Perfil}, persiste los cambios en {@link #BASE_DE_DATOS} y
         * restaura los valores anteriores si falla la escritura.
        */
        @Override
        public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
            if (usuario == null || !usuarios.contains(usuario)) {
                return USUARIO_INEXISTENTE;
            }
            if (apellido == null || apellido.isBlank() || apellido.contains(Usuario.SEPARADOR)) {
                return ERROR_APELLIDO;
            }
            if (nombre == null || nombre.isBlank() || nombre.contains(Usuario.SEPARADOR)) {
                return ERROR_NOMBRE;
            }
            if (clave == null || clave.isBlank() || claveRepetida == null || claveRepetida.isBlank() || !clave.equals(claveRepetida) || clave.contains(Usuario.SEPARADOR)) {
                return ERROR_CLAVES;
            }
            Usuario u = usuarios.get(usuarios.indexOf(usuario));
            
            String apellidoAnterior = u.verApellido();
            String nombreAnterior = u.verNombre();
            String claveAnterior = u.verClave();

            u.asignarApellido(apellido);
            u.asignarNombre(nombre);
            u.asignarClave(clave);

            if (this.subirUsuarios().equals(ESCRITURA_ERROR)) {
                u.asignarApellido(apellidoAnterior);
                u.asignarNombre(nombreAnterior);
                u.asignarClave(claveAnterior);
                return ESCRITURA_ERROR;
            }
            return EXITO;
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
     * Lee los usuarios almacenados en {@link #BASE_DE_DATOS} utilizando un buffer
     * y los carga en la lista en memoria. Si el archivo no existe, lo crea vacío.
     */
    private void obtenerUsuariosDesdeTXT() {
        File f = new File(BASE_DE_DATOS);
        if (f.exists()) {
            usuarios.clear();
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.isBlank()) {
                        Usuario u = Usuario.desconcatenar(linea);
                        if (u != null && !usuarios.contains(u)) {
                            usuarios.add(u);
                        }
                    }
                }
                System.out.println(LECTURA_OK);
            } catch (IOException ex) {
                System.out.println(LECTURA_ERROR);
            }
        } else {
            try {
                File dir = new File(DIR);
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                f.createNewFile();
                System.out.println(CREACION_OK);
            } catch (IOException ex) {
                System.out.println(CREACION_ERROR);
            }
        }
    }
    
    /**
     * Guarda la lista actual de usuarios en el archivo {@link #BASE_DE_DATOS}
     * utilizando un buffer.
     *
     * @return {@link #ESCRITURA_OK} si se pudo guardar correctamente, o {@link #ESCRITURA_ERROR} si ocurrió un error
     */
    private String subirUsuarios() {
        File dir = new File(DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        Collections.sort(usuarios, comparadorApellyNom);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BASE_DE_DATOS))) {
            for (Usuario u : usuarios) {
                bw.write(u.concatenar());
                bw.newLine();
            }
            System.out.println(ESCRITURA_OK);
            return ESCRITURA_OK;
        } catch (IOException ex) {
            System.out.println(ESCRITURA_ERROR);
            return ESCRITURA_ERROR;
        }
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
            return USUARIO_INEXISTENTE;
        }
        if (usuario instanceof Cliente && GestorPedidos.instanciar().hayPedidosConEsteCliente((Cliente) usuario)) {
            return PEDIDO_CON_CLIENTE;
        }
        usuarios.remove(usuario);
        if (this.subirUsuarios().equals(ESCRITURA_ERROR)) {
            usuarios.add(usuario);
            return ESCRITURA_ERROR;
        }
        return EXITO;
    }
}
