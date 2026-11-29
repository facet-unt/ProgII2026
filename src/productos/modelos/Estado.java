/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package productos.modelos;

/**
 *
 * @author foxeen
 */
public enum Estado {
    DISPONIBLE("DISPONIBLE"),NO_DISPONIBLE("NO_DISPONIBLE");
    
    private final String descripcion;
    
    
    //====================================
    //      Metodos de Estado
    //====================================
    
@Override
    public String toString(){
        return descripcion;
    }
    //====================================
    //      Constructor de Estado
    //====================================
    
    Estado(String descripcion){
        this.descripcion = descripcion;
    }
}

