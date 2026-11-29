/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package productos.modelos;

/**
 *
 * @author foxeen
 */
public enum Categoria {
    ENTRADA("ENTRADA"),PLATO_PRINCIPAL("PLATO_PRINCIPAL"),POSTRE("POSTRE");
    
    private final String descripcion;
    
    //====================================
    //      Métodos de Categoria
    //====================================
    
@Override
    public String toString(){
        return descripcion;
    }
    //====================================
    //      Constructor de Categoria
    //====================================
    
    Categoria(String descripcion){
        this.descripcion = descripcion;
    }
}
