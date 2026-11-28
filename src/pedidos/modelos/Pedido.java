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
 * @author estudiante
 */
public class Pedido implements Comparable  <Pedido>{
    private int numero;
    private LocalDateTime fechaYHora;
    private Estado estado;
    private Cliente unCliente;
    private List<ProductoDelPedido> productos = new ArrayList<>();

    public Pedido(int numero, LocalDateTime fechaYHora, List<ProductoDelPedido> productos, Cliente unCliente) {
        this.numero = numero;
        this.fechaYHora = fechaYHora;
        this.unCliente = unCliente;
        this.productos = productos;
        this.estado=Estado.CREADO;
       
        if(unCliente !=null){ //Asocia el pedido al historial del cliente, si existe.
            unCliente.agregarPedido(this);
        }
        GestorPedidos.instanciar().registrarPedido(this); 
        //Registra el pedido en el gestor globlal. 
        //Esto permite que los pedidos creados directamente por constructor también queden 
        //registrados para los controles de integridad.
    }
    
    public int verNumero() {
        return numero;
    }

    public LocalDateTime verFechaYHora() {
        return fechaYHora;
    }

    public Estado verEstado() {
        return estado;
    }

    public void asignarNumero(int numero) {
        this.numero = numero;
    }

    public void asignarFechaYHora(LocalDateTime fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public void asignarEstado(Estado estado) {
        this.estado = estado;
    }

    public Cliente verUnCliente() {
        return unCliente;
    }

    public void asignarUnCliente(Cliente unCliente) {
        this.unCliente = unCliente;
    }

    public List<ProductoDelPedido> verProductos() {
        return productos;
    }

    public void asignarProductos(List<ProductoDelPedido> productos) {
        this.productos = productos;
    }

    public LocalTime verHora(){
        return fechaYHora.toLocalTime();
    }
    
    public LocalDate verFecha(){
        return fechaYHora.toLocalDate();
    }
    
    //equals y hashcode. Dos pedidos son iguales si tienen el mismo numero de pedido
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
        final Pedido other = (Pedido) obj;
        return this.numero == other.numero;
    }
    
     //Metodo mostrar para Pedido
    public void mostrar(){
      DateTimeFormatter formatoFecha= DateTimeFormatter.ofPattern("dd/MM/yyyy");
      DateTimeFormatter formatoHora= DateTimeFormatter.ofPattern("HH:mm");
      System.out.printf("Nro: %d \t\t\t\tEstado: %s%n", numero, estado);
      System.out.printf("Fecha: %s \t\tHora: %s%n", fechaYHora.format(formatoFecha), fechaYHora.format(formatoHora));
      System.out.printf("Cliente: %s, %s%n", unCliente.verApellido(), unCliente.verNombre());
      System.out.printf("%-35s %s%n", "Producto", "\t\tCantidad");
      System.out.println("================================================================");
      for(ProductoDelPedido p : productos){
          System.out.printf("[%d] %-25s $%.2f \t\t %d%n",
                p.verUnProducto().verCodigo(),
                p.verUnProducto().verDescripcion(),
                p.verUnProducto().verPrecio(),
                p.verCantidad());
      }
    }

    @Override
    public int compareTo(Pedido o) {
        return this.numero - o.numero;
    }
}