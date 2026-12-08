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
 * @author MARYPAZ
 */
public abstract class Usuario implements Comparable<Usuario> {
    private String correo;
    private String clave;
    private String apellido;
    private String nombre;

    public Usuario(String correo, String clave, String apellido, String nombre) {
        this.correo = correo;
        this.clave = clave;
        this.apellido = apellido;
        this.nombre = nombre;
    }

    public String verCorreo() {
        return correo;
    }

    public String verClave() {
        return clave;
    }

    public String verApellido() {
        return apellido;
    }

    public String verNombre() {
        return nombre;
    }

    public void asignarCorreo(String correo) {
        this.correo = correo;
    }

    public void asignarClave(String clave) {
        this.clave = clave;
    }

    public void asignarApellido(String apellido) {
        this.apellido = apellido;
    }

    public void asignarNombre(String nombre) {
        this.nombre = nombre;
    }
    
    //equals y hashcode. Dos usuarios son iguales si comparten el mismo correo
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + Objects.hashCode(this.correo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null|| !(obj instanceof Usuario)) {
            return false;
        }
        final Usuario other = (Usuario) obj;
        return Objects.equals(this.correo, other.correo);
    }
    
    public abstract List<Pedido> verPedidos();
    
    public void mostrar(){
        System.out.println("\t: "+apellido +", " +nombre );
        System.out.println("\tclave: "+clave +" | correo: " +correo+ "\n" );
    }
    
    @Override
    public int compareTo(Usuario u){
        if(this.apellido.equals(u.verApellido())){
            return this.nombre.compareTo(u.verNombre());
        }
        else{
            return this.apellido.compareTo(u.verApellido());
        }      
    }
    
    @Override
    public String toString(){
        return this.verApellido() + ", " + this.verNombre();
    }
    }

