/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package pedidos.modelos;
/**
 *
 * @author lourdes
 */
public enum Estado {
    CREADO("creado"), PROCESANDO("procesando"), ENTREGADO("entregado");
    
    private final String descripcion;
    
    //====================================
    //      Métodos de Estado
    //====================================
    @Override
    public String toString(){
        return descripcion;
    }
    //====================================
    //      Constructores de Estado
    //====================================
    
    Estado(String descripcion){
        this.descripcion = descripcion;
    }
}
