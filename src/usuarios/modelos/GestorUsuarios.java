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
 * @author ramayo
 */
public class GestorUsuarios implements IGestorUsuarios {
    private static final String NOMBRE_ARCHIVO = "Lista de usuarios.txt";
    private static final String SEPARADOR = ";";

    private static final String LECTURA_ERROR = "Error al leer los usuarios";
    private static final String CREACION_ERROR = "Error al crear el archivo de usuarios";
    private static final String LECTURA_OK = "Se pudieron leer los usuarios";
    private static final String CREACION_OK = "Se pudo crear el archivo de usuarios";
    private static final String ESCRITURA_OK = "Se pudieron guardar los usuarios";
    private static final String ESCRITURA_ERROR = "Error al guardar los usuarios";

    private final File archivo = new File(NOMBRE_ARCHIVO);
    private static final List<Usuario> listaUsuario = new ArrayList<>();
    private String validacion;
    private String respuestaArchivo;

    //<editor-fold defaultstate="collapsed" desc="Patrón Singleton">
    private static GestorUsuarios gestor;

    /**
     * Constructor de clase GestorUsuarios.
     * Carga los usuarios desde el archivo de texto al instanciar el gestor.
     */
    private GestorUsuarios() {
        this.respuestaArchivo = leerArchivo();
    }

    /**
     * Patrón Singleton.
     * @return Un Gestor de Usuarios.
     */
    public static GestorUsuarios instanciar() {
        if (gestor == null) {
            gestor = new GestorUsuarios();
        }
        return gestor;
    }
    //</editor-fold>

    /**
     * Valida que los datos del usuario no sean nulos/vacíos,
     * que las claves coincidan y que no exista otro usuario registrado con el mismo correo.
     */
    private String validarUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        if (correo == null || correo.trim().isEmpty()||
            !(correo.contains("@")) || correo.contains(SEPARADOR)) {
            return ERROR_CORREO;
        }
        if (apellido == null || apellido.trim().isEmpty() || apellido.contains(SEPARADOR)) {
            return ERROR_APELLIDO;
        }
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(SEPARADOR)) {
            return ERROR_NOMBRE;
        }
        if (perfil != Perfil.CLIENTE && perfil != Perfil.EMPLEADO && perfil != Perfil.ENCARGADO) {
            return ERROR_PERFIL;
        }
        if (clave == null || clave.trim().isEmpty() || clave.contains(SEPARADOR)|| claveRepetida == null || claveRepetida.trim().isEmpty() ||claveRepetida.contains(SEPARADOR) || !(claveRepetida.equals(clave))) {
            return ERROR_CLAVES;
        }
        for (Usuario u : listaUsuario) {
            if (u.verCorreo().equalsIgnoreCase(correo.trim())) {
                return USUARIOS_DUPLICADOS;
            }
        }
        return VALIDACION_EXITO;
    }

    /**
     * Valida los campos editables al modificar un usuario existente (correo y perfil no se cambian).
     */
    private String validarModificacion(String apellido, String nombre, String clave, String claveRepetida) {
        if (apellido == null || apellido.trim().isEmpty()) {
            return ERROR_APELLIDO;
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            return ERROR_NOMBRE;
        }
        if (clave == null || clave.trim().isEmpty() || claveRepetida == null || claveRepetida.trim().isEmpty() || !(claveRepetida.equals(clave))) {
            return ERROR_CLAVES;
        }
        return VALIDACION_EXITO;
    }

    /**
     * Crea una instancia de Cliente, Empleado o Encargado según el perfil indicado,
     * la guarda en la lista si no está duplicada y actualiza el archivo.
     */
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        validacion = validarUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        if (validacion.equals(VALIDACION_EXITO)) {
            Usuario nuevo = instanciarSubclase(correo.trim(), clave, apellido.trim(), nombre.trim(), perfil);
            if (!(listaUsuario.contains(nuevo))) {
                listaUsuario.add(nuevo);
                respuestaArchivo = modificarArchivo();
                if (respuestaArchivo.equals(ESCRITURA_OK)) {
                    return EXITO;
                } else {
                    listaUsuario.remove(nuevo);
                    return respuestaArchivo;
                }
            } else {
                return USUARIOS_DUPLICADOS;
            }
        } else {
            return validacion;
        }
    }

    /**
     * Modifica apellido, nombre y clave de un usuario existente y persiste el cambio en archivo.
     * El correo y el perfil no se modifican.
     */
    @Override
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        if (!existeEsteUsuario(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        validacion = validarModificacion(apellido, nombre, clave, claveRepetida);
        if (!validacion.equals(VALIDACION_EXITO)) {
            return validacion;
        }

        String apellidoAnterior = usuario.verApellido();
        String nombreAnterior = usuario.verNombre();
        String claveAnterior = usuario.verClave();

        usuario.asignarApellido(apellido.trim());
        usuario.asignarNombre(nombre.trim());
        usuario.asignarClave(clave);

        respuestaArchivo = modificarArchivo();
        if (respuestaArchivo.equals(ESCRITURA_OK)) {
            return EXITO;
        } else {
            usuario.asignarApellido(apellidoAnterior);
            usuario.asignarNombre(nombreAnterior);
            usuario.asignarClave(claveAnterior);
            return respuestaArchivo;
        }
    }

    /**
     * Ordena la lista usando el compareTo de Usuario (apellido y luego nombre)
     * y devuelve todos los usuarios registrados.
     */
    @Override
    public List<Usuario> verUsuarios() {
        Collections.sort(listaUsuario);
        return listaUsuario;
    }

    /**
     * Filtra los usuarios cuyo apellido contenga el texto buscado,
     * sin distinguir mayúsculas, y devuelve el resultado ordenado por apellido y nombre.
     */
    @Override
    public List<Usuario> buscarUsuarios(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            return verUsuarios();
        }
        List<Usuario> usuarioBuscado = new ArrayList<>();
        String filtro = apellido.trim().toLowerCase();
        for (Usuario u : listaUsuario) {
            String apellidoMinuscula = u.verApellido().toLowerCase();
            if (apellidoMinuscula.contains(filtro)) {
                usuarioBuscado.add(u);
            }
        }
        Collections.sort(usuarioBuscado);
        return usuarioBuscado;
    }

    /**
     * Verifica si el usuario ya existe en la lista de Usuarios comparándolos por correo.
     */
    @Override
    public boolean existeEsteUsuario(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        return listaUsuario.contains(usuario);
    }

    /**
     * Busca y devuelve el usuario que tenga exactamente el correo indicado, o null si no existe.
     */
    @Override
    public Usuario obtenerUsuario(String correo) {
        if (correo != null && (correo.contains("@"))) {
            for (Usuario u : listaUsuario) {
                if (u.verCorreo().equalsIgnoreCase(correo.trim())) {
                    return u;
                }
            }
        }
        return null;
    }

    /**
     * Elimina el usuario de la lista y del archivo solo si existe y, si es Cliente,
     * no tiene pedidos asociados.
     */
    @Override
    public String borrarUsuario(Usuario usuario) {
        if (!existeEsteUsuario(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        if (usuario instanceof Cliente) {
            IGestorPedidos gp = GestorPedidos.instanciar();
            if (gp.hayPedidosConEsteCliente((Cliente) usuario)) {
                return PEDIDO_CON_CLIENTE;
            }
        }
        listaUsuario.remove(usuario);
        respuestaArchivo = modificarArchivo();
        if (respuestaArchivo.equals(ESCRITURA_OK)) {
            return EXITO;
        } else {
            listaUsuario.add(usuario);
            return respuestaArchivo;
        }
    }

    private Usuario instanciarSubclase(String correo, String clave, String apellido, String nombre, Perfil perfil) {
        switch (perfil) {
            case EMPLEADO:
                return new Empleado(correo, clave, apellido, nombre);
            case ENCARGADO:
                return new Encargado(correo, clave, apellido, nombre);
            default:
                return new Cliente(correo, clave, apellido, nombre);
        }
    }

    private Perfil obtenerPerfil(Usuario u) {
        if (u instanceof Empleado) {
            return Perfil.EMPLEADO;
        }
        if (u instanceof Encargado) {
            return Perfil.ENCARGADO;
        }
        return Perfil.CLIENTE;
    }

    private String crearArchivo() {
        try {
            if (!(archivo.exists())) {
                if (!(archivo.createNewFile())) {
                    return CREACION_ERROR;
                }
            }
            return CREACION_OK;
        } catch (IOException ex) {
            return CREACION_ERROR;
        }
    }

    private String modificarArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                for (Usuario u : listaUsuario) {
                    bw.write(u.verCorreo() + SEPARADOR
                            + u.verApellido() + SEPARADOR
                            + u.verNombre() + SEPARADOR
                            + obtenerPerfil(u).name() + SEPARADOR
                            + u.verClave());
                    bw.newLine();
                }
                return ESCRITURA_OK;
            } catch (IOException ex) {
                return ESCRITURA_ERROR;
            }
        } else {
            return CREACION_ERROR;
        }
    }

    private String leerArchivo() {
        if (crearArchivo().equals(CREACION_OK)) {
            List<Usuario> listaLeidos = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.trim().isEmpty()) {
                        String[] dato = linea.split(SEPARADOR);
                        String correo = dato[0];
                        String apellido = dato[1];
                        String nombre = dato[2];
                        Perfil perfil = Perfil.valueOf(dato[3]);
                        String clave = dato[4];

                        Usuario u = instanciarSubclase(correo, clave, apellido, nombre, perfil);
                        listaLeidos.add(u);
                    }
                }
                listaUsuario.clear();
                listaUsuario.addAll(listaLeidos);
                return LECTURA_OK;
            } catch (IOException | IllegalArgumentException ex) {
                return LECTURA_ERROR;
            }
        } else {
            return CREACION_ERROR;
        }
    }
}

