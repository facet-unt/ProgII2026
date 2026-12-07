/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import usuarios.modelos.Cliente;

/**
 *
 * @author tobias150
 */
public class Pedido implements Comparable<Pedido>{
     private int numero;
     private LocalDateTime fechaYHora;
     private EstadoPedido estado;
     private Cliente cliente;
     private List<ProductoDelPedido> listaProductos = new ArrayList<>();

     public Pedido(int numero, LocalDateTime fechaYHora, List<ProductoDelPedido> listaProductos, Cliente cliente) {
        this.numero = numero;
        this.fechaYHora = fechaYHora;
        this.estado = EstadoPedido.CREADO;
        this.cliente = cliente;
        this.listaProductos = listaProductos;
     }

     public int verNumero() {
        return numero;
     }

     public void asignarNumero(int numero) {
        this.numero = numero;
     }

     public EstadoPedido verEstado() {
        return estado;
     }

     public void asignarEstado(EstadoPedido estado) {
        this.estado = estado;
     }

     public Cliente verCliente() {
        return cliente;
     }

     public void asignarCliente(Cliente cliente) {
        this.cliente = cliente;
     }
    
     public LocalDate verFecha(){
        return this.fechaYHora.toLocalDate();
     }
    
     public LocalTime verHora(){
        return this.fechaYHora.toLocalTime();
     }
    
     public List<ProductoDelPedido> verListaPedidos(){
         return this.listaProductos;
     }

    public void asignarListaProductos(List<ProductoDelPedido> listaProductos) {
        this.listaProductos = listaProductos;
    }
     
    
     private String horaFormateada(){
        String formato = "hh:mm";
        String horaEnCadena = this.fechaYHora.format(DateTimeFormatter.ofPattern(formato));
        return horaEnCadena;
     }
        
     private String fechaFormateada(){
        String formato = "dd/mm/yyyy";
        String fechaEnCadena = this.fechaYHora.format(DateTimeFormatter.ofPattern(formato));
        return fechaEnCadena;
     }
    
     public void mostrar(){
        System.out.println("Nro : " + this.numero + "\t\t\t\tEstado : " + this.estado);
        System.out.println("Fecha : " + this.fechaFormateada() + "\t\t" + "Hora : " + this.horaFormateada());
        System.out.println("Cliente : " + this.cliente.verApellido() + ", " + this.cliente.verNombre());
        System.out.println("\tProducto\t\t\tCantidad");
        System.out.println("\t========================================");
         for(int i = 0; i < this.listaProductos.size(); i++){
            ProductoDelPedido pdp = this.listaProductos.get(i);
            System.out.println("\t[" + pdp.verProducto().verCodigo() + "]" + " " + pdp.verProducto().verDescripcion() + "\t$" + pdp.verProducto().verPrecio() + "\t\t " + pdp.verCantidad());
         }
     }

     @Override
     public int hashCode() {
         int hash = 7;
         hash = 59 * hash + this.numero;
         return hash;
     }

     @Override
     public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         }
         if (obj == null) {
            return false;
         }
         if (getClass() != obj.getClass()) {
            return false;
         }
         Pedido other = (Pedido) obj;
         return this.numero == other.numero;
     }

    @Override
    public int compareTo(Pedido t) {
        return this.numero - t.verNumero();
    }
          
}
