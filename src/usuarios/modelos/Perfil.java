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
    
    /** Perfil correspondiente a un {@link Cliente}. */
    CLIENTE("cliente"),
    
    /** Perfil correspondiente a un {@link Empleado}. */
    EMPLEADO("empleado"),
    
    /** Perfil correspondiente a un {@link Encargado}. */
    ENCARGADO("encargado");
    
    /** Descripción legible asociada al perfil. */
    private final String descripcion;
    
    //=========================================
    //     Constructor de Estado del Pedido
    //=========================================
    
    /**
     * Inicializa la constante del enum con su descripción asociada.
     *
     * @param descripcion nombre legible del perfil
     */
    Perfil(String descripcion){
        this.descripcion = descripcion;
    }
    
    /**
     * Devuelve la descripción legible del perfil.
     *
     * @return texto asociado al perfil
     */
    @Override
    public String toString(){
        return descripcion;
    }
}
