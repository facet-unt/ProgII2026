/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LUCRECIA
 */
public class ModeloTablaPedidos extends AbstractTableModel{
    private IGestorPedidos gp;
    private List<Pedido> pedidos =new ArrayList<>();

    public ModeloTablaPedidos(IGestorPedidos gp) {
        this.gp = gp;
        pedidos = gp.verPedidos();
    }
    
   public void refrescar(){
       this.pedidos=gp.verPedidos();
       fireTableDataChanged();
   }
   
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
            case 1: return pedido.verFecha();
            case 2: return pedido.verHora();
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
