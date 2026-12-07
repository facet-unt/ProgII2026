/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import java.util.List;
import java.util.Objects;
import pedidos.modelos.Pedido;

/**
 *
 * @author Arebalo
 * @author Peralta
 */
public abstract class Usuario {
    private String correo;
    private String clave;
    private String apellido;
    private String nombre;
    //====================================================================================
    //                            Constructor Usuario
    //==================================================================================== 
    public Usuario(String correo, String clave, String apellido, String nombre) {
        this.correo = correo;
        this.clave = clave;
        this.apellido = apellido;
        this.nombre = nombre;
    }
    //====================================================================================
    //                            Getters y setters
    //==================================================================================== 
    public String verApellido() {
        return apellido;
    }

    public void asignarApellido(String apellido) {
        this.apellido = apellido;
    }

    public String verCorreo() {
        return correo;
    }

    public void asignarCorreo(String correo) {
        this.correo = correo;
    }

    public String verNombre() {
        return nombre;
    }

    public void asignarNombre(String nombre) {
        this.nombre = nombre;
    }

    public String verClave() {
        return clave;
    }

    public void asignarClave(String clave) {
        this.clave = clave;
    }
    //====================================================================================
    //                            Metodos de Usuario
    //==================================================================================== 
    public void mostrar(){
        System.out.println("Usuario: " + apellido + ", " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Clave: " + clave);
    }
    public abstract List<Pedido> verPedidos();
    
    //====================================================================================
    //                            Equals y HashCode
    //==================================================================================== 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        
        if (!(obj instanceof Usuario)) return false;
        
        Usuario otro = (Usuario) obj;
        return Objects.equals(this.correo, otro.correo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(correo);
    }
    //=============================================================================
    //                                  toString
    //=============================================================================
    @Override
    public String toString() {
        return this.apellido + ", " + this.nombre;
    }
}
