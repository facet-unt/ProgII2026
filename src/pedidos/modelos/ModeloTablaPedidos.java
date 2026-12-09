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
 * @author tobias150
 */
public class ModeloTablaPedidos extends AbstractTableModel{
    private IGestorPedidos gp = GestorPedidos.instanciar();
    private List<Pedido> pedidos = new ArrayList<>();
    private String[] columnasTablas = {"Numero", "Fecha", "Hora", "Cliente", "Estado"};
    
    public ModeloTablaPedidos(){
        this.actualizarTabla();
    }
    
    @Override
    public int getRowCount() {
        return this.pedidos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnasTablas.length;
    }

    @Override
    public Object getValueAt(int i, int j) {
        Pedido pd = this.pedidos.get(i);
        
        switch(j){
            case 0 :
                return pd.verNumero();
            case 1 :
                return pd.verFecha();
            case 2 :
                return pd.verHora();
            case 3 :
                return pd.verCliente();
            case 4 :
                return pd.verEstado();
            default :
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnasTablas[column];
    }
    
    public void actualizarTabla(){
        this.pedidos = gp.verPedidos();
        fireTableDataChanged();
    }
    
    public Pedido obtenerPedidoSeleccionado(int fila){
        return this.pedidos.get(fila);
    }
    
}
