/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LUCRECIA
 */
public class ModeloTablaPedidos extends AbstractTableModel{
    private IGestorPedidos gestorPedidos;
    private List<Pedido> pedidos =new ArrayList<>();

    /**
     * Crea una instancia del modelo de tabla cargando los pedidos registrados en el gestor.
     * @param gestorPedidos el gestor de pedidos del cual se obtienen los datos.
     */
    public ModeloTablaPedidos(IGestorPedidos gestorPedidos) {
        this.gestorPedidos = gestorPedidos;
        pedidos = gestorPedidos.verPedidos();
    }
    
   /**
    * Actualiza la lista interna de pedidos consultando al gestor y notifica a la vista para 
    * refrescar el contenido de la tabla.
    */
   public void refrescar(){
       this.pedidos=gestorPedidos.verPedidos();
       fireTableDataChanged();
   }
   
   /**
    * Devuelve el pedido ubicado en la fila especificada de la tabla.
    * @param fila el índice de la fila seleccionada.
    * @return el pedido correspondiente a la fila o null si el índice está fuera de rango.
    */
   public Pedido verPedidoPorFila (int fila){
       if(fila < 0 || fila >=pedidos.size())
           return null;
       return pedidos.get(fila);
   }
    
    @Override
    public int getRowCount() {
        return pedidos.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido pedido = pedidos.get(rowIndex);
        switch (columnIndex) {
            case 0: return pedido.verNumero();
            case 1: return pedido.verFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            case 2: return pedido.verHora().format(DateTimeFormatter.ofPattern("HH:mm"));
            case 3: return pedido.verUnCliente();
            default: return pedido.verEstado();
        }
    }
    
    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "Número";
            case 1: return "Fecha";
            case 2: return "Hora";
            case 3: return "Cliente";
            default: return "Estado";
        }
    }  
}
