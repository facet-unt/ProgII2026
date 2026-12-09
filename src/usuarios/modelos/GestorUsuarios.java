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
import java.util.Comparator;
import java.util.List;
import pedidos.modelos.GestorPedidos;

/**
 *
 * @author Usuario
 */
public class GestorUsuarios implements IGestorUsuarios {

    /**
     * Lista para guardar los usuarios que se ingresen
     */
    private List<Usuario> listaUsuarios = new ArrayList<>();
    private static GestorUsuarios instancia;

    private static final String ARCHIVO_USUARIOS = "usuarios.txt";
    private static final String SEPARADOR = ";";
    private static final String ERROR_GUARDAR = "Error al guardar los usuarios";

    private GestorUsuarios() {
        this.listaUsuarios = new ArrayList<>();
        crearArchivoSiNoExiste();
        leerUsuariosEnArchivo();
    }

    public static GestorUsuarios instanciar() {
        if (instancia == null) {
            instancia = new GestorUsuarios();
        }
        return instancia;
    }

    /**
     * Crea un nuevo usuario, devolviendo una cadena con el resultado de l
     * aoperación.
     *
     * @param correo
     * @param apellido
     * @param nombre
     * @param perfil
     * @param clave
     * @param claveRepetida
     * @return
     */
    @Override
    public String crearUsuario(String correo, String apellido, String nombre, Perfil perfil, String clave, String claveRepetida) {
        if (correo == null || !(correo.endsWith("@gmail.com")
                || correo.endsWith("@hotmail.com")
                || correo.endsWith("@outlook.com")) || contieneSeparador(correo)) {
            return ERROR_CORREO;
        }

        //trim() para que se recorte los espacios de los extremos,por si se ingresa solamente espacios
        if (apellido == null || apellido.trim().isEmpty() || contieneSeparador(apellido)) {
            return ERROR_APELLIDO;
        }

        if (nombre == null || nombre.length() < 2 || nombre.trim().isEmpty() || contieneSeparador(nombre)) {
            return ERROR_NOMBRE;
        }

        if (perfil == null) {
            return ERROR_PERFIL;
        }

        if (clave == null || clave.length() < 4 || clave.trim().isEmpty() || claveRepetida == null || !clave.equals(claveRepetida) || contieneSeparador(clave)) {
            return ERROR_CLAVES;
        }

        //si es distinto de null,ya hay un usuario con ese correo
        if (obtenerUsuario(correo) != null) {
            return USUARIOS_DUPLICADOS;
        }

        Usuario usuario = instanciarPorPerfil(correo, apellido, nombre, perfil, clave);

        if (usuario == null) {
            return ERROR_PERFIL;
        }

        listaUsuarios.add(usuario);

        if (!guardarUsuariosEnArchivo()) {
            listaUsuarios.remove(usuario);
            return ERROR_GUARDAR;
        }

        guardarUsuariosEnArchivo();
        return EXITO;

    }

    /**
     * Modifica el Usuario ingresado,verificando
     *
     * @param usuario
     * @param correo
     * @param apellido
     * @param nombre
     * @param clave
     * @param claveRepetida
     * @return String con el usuario y sus respectivos cambios
     */
    @Override
    public String modificarUsuario(Usuario usuario, String correo, String apellido, String nombre, String clave, String claveRepetida) {
        if (usuario == null || !listaUsuarios.contains(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        if (apellido == null || apellido.isEmpty() || contieneSeparador(apellido)) {
            return ERROR_APELLIDO;
        }
        if (nombre == null || nombre.isEmpty() || contieneSeparador(nombre)) {
            return ERROR_NOMBRE;
        }
        if (clave == null || clave.isEmpty() || claveRepetida == null || !clave.equals(claveRepetida) || contieneSeparador(clave)) {
            return ERROR_CLAVES;
        }

        String apellidoAnterior = usuario.verApellido();
        String nombreAnterior = usuario.verNombre();
        String claveAnterior = usuario.verClave();

        usuario.asignarApellido(apellido);
        usuario.asignarNombre(nombre);
        usuario.asignarClave(clave);

        if (!guardarUsuariosEnArchivo()) {
            usuario.asignarApellido(apellidoAnterior);
            usuario.asignarNombre(nombreAnterior);
            usuario.asignarClave(claveAnterior);
            return ERROR_GUARDAR;
        }

        guardarUsuariosEnArchivo();
        return EXITO;
    }

    /**
     * Verifica que exista el usuario especificado.
     *
     * @param usuario que se busca
     * @return true si existe el usuario,false en caso contrario
     */
    @Override
    public boolean existeEsteUsuario(Usuario usuario) {

        if (usuario == null) {
            return false;
        }

        return (obtenerUsuario(usuario.verCorreo()) != null);
    }

    /**
     * Obtiene el usuario con el correo especificado.
     *
     * @param correo utilizado para buscar un usuario
     * @return el usuario en caso de encontrarlo,null en caso contrario
     */
    @Override
    public Usuario obtenerUsuario(String correo) {

        for (Usuario u : listaUsuarios) {
            if (u.verCorreo().equalsIgnoreCase(correo)) {
                return u;
            }
        }

        return null;
    }

    /**
     * @return toda la lista de usuarios
     */
    @Override
    public List<Usuario> verUsuarios() {
        Collections.sort(listaUsuarios, ordenarUsuarios);
        return listaUsuarios;
    }

    /**
     * Borra un usuario siempre y cuando no haya pedidos con el mismo.Devuelve
     * una cadena con el resultado de la operacion.
     *
     * @param usuario
     * @return
     */
    @Override
    public String borrarUsuario(Usuario usuario) {
        if (usuario == null || !listaUsuarios.contains(usuario)) {
            return USUARIO_INEXISTENTE;
        }
        if (usuario instanceof Cliente && GestorPedidos.instanciar().hayPedidosConEsteCliente((Cliente) usuario)) {
            return PEDIDO_CON_CLIENTE;
        }

        int indice = listaUsuarios.indexOf(usuario);
        listaUsuarios.remove(indice);

        if (!guardarUsuariosEnArchivo()) {
            listaUsuarios.add(indice, usuario);
            return ERROR_GUARDAR;
        }

        return EXITO;
    }

    /**
     * metodo para buscar un apellido en una lista de usuarios
     *
     * @param Apellido a buscar
     * @return lista de usuarios que coincidan total o parcialmente con el
     * ingresado
     */
    @Override
    public List<Usuario> buscarUsuarios(String Apellido) {

        List<Usuario> encontrados = new ArrayList<>();

        for (Usuario u : listaUsuarios) {
            if (u.verApellido().toLowerCase().contains(Apellido.toLowerCase())) {
                encontrados.add(u);
            }
        }
        Collections.sort(encontrados, ordenarUsuarios);
        return encontrados;
    }

    /**
     * Ordena alfabéticamnete por apellido y luego por nombre.
     */
    Comparator<Usuario> ordenarUsuarios = (u1, u2) -> {
        int ordenarPorApellido = u1.verApellido().compareTo(u2.verApellido());
        if (ordenarPorApellido != 0) {
            return ordenarPorApellido;
        }
        return u1.verNombre().compareTo(u2.verNombre());
    };

    /**
     * Metodo auxiliar para instanciar un usuario
     *
     * @param correo
     * @param apellido
     * @param nombre
     * @param perfil
     * @param clave
     * @return
     */
    private Usuario instanciarPorPerfil(String correo, String apellido, String nombre, Perfil perfil, String clave) {
        return switch (perfil) {
            case EMPLEADO ->
                new Empleado(correo, apellido, nombre, clave);
            case ENCARGADO ->
                new Encargado(correo, apellido, nombre, clave);
            case CLIENTE ->
                new Cliente(correo, apellido, nombre, clave);
        };
    }

    /**
     * metodo auxiliar para verificar si un texto contiene el separador
     *
     * @param texto
     * @return true en caso de que si contenga el separador,false en caso
     * contrario
     */
    private boolean contieneSeparador(String texto) {
        return texto != null && texto.contains(SEPARADOR);
    }

    private void crearArchivoSiNoExiste() {
        File archivo = new File(ARCHIVO_USUARIOS);
        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo de usuarios");
        }
    }

    private void leerUsuariosEnArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_USUARIOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] datos = linea.split(SEPARADOR);

                    if (datos.length != 5) {
                        continue;
                    }

                    String correo = datos[0].trim();
                    String apellido = datos[1].trim();
                    String nombre = datos[2].trim();
                    Perfil perfil = Perfil.valueOf(datos[3].trim());
                    String clave = datos[4].trim();

                    if (correo.isEmpty() || apellido.isEmpty() || nombre.isEmpty() || clave.isEmpty() || obtenerUsuario(correo) != null) {
                        continue;
                    }

                    Usuario u = instanciarPorPerfil(correo, apellido, nombre, perfil, clave);
                    if (u != null) {
                        listaUsuarios.add(u);
                    }

                } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                    //saltea lineas no validas      
                }

            }
        } catch (IOException | IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Error al leer los usuarios");
        }
    }

    private boolean guardarUsuariosEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_USUARIOS))) {
            for (Usuario u : listaUsuarios) {
                String perfil = switch (u) {
                    case Empleado e ->
                        Perfil.EMPLEADO.name();
                    case Encargado e ->
                        Perfil.ENCARGADO.name();
                    default ->
                        Perfil.CLIENTE.name();
                };

                String linea = u.verCorreo()
                        + SEPARADOR + u.verApellido()
                        + SEPARADOR + u.verNombre()
                        + SEPARADOR + perfil
                        + SEPARADOR + u.verClave();
                bw.write(linea);
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println(ERROR_GUARDAR);
            return false;
        }
    }
}
