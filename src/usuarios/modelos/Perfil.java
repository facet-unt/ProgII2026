/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

/**
 * Representa los perfiles o roles disponibles para los {@link Usuario usuarios}
 * del sistema.
 *
 * @author homep
 */
public enum Perfil {

    /**
     * Perfil correspondiente a un {@link Cliente}.
     */
    CLIENTE("Cliente"),
    /**
     * Perfil correspondiente a un {@link Empleado}.
     */
    EMPLEADO("Empleado"),
    /**
     * Perfil correspondiente a un {@link Encargado}.
     */
    ENCARGADO("Encargado");

    /**
     * Descripción legible asociada al perfil.
     */
    private final String descripcion;

    //=========================================
    //     Constructor de Estado del Pedido
    //=========================================
    /**
     * Inicializa la constante del enum con su descripción asociada.
     *
     * @param descripcion nombre legible del perfil
     */
    Perfil(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Busca la constante de {@link Perfil} cuya descripción coincide con el
     * texto indicado, ignorando mayúsculas, minúsculas y espacios en los
     * extremos.
     *
     * @param s texto que representa un perfil de usuario
     * @return constante de {@link Perfil} correspondiente, o {@code null} si no
     * existe coincidencia
     */
    public static Perfil esValido(String s) {
        if (s == null) {
            return null;
        }
        for (Perfil p : Perfil.values()) {
            if (p.toString().equalsIgnoreCase(s.trim())) {
                return p;
            }
        }
        return null;
    }

    /**
     * Devuelve la descripción legible del perfil.
     *
     * @return texto asociado al perfil
     */
    @Override
    public String toString() {
        return descripcion;
    }
}
