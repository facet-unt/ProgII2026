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
 * @author tinytuber2
 */
public class ModeloTablaPedidos extends AbstractTableModel{
    private final String[] columnas = {"Número", "Fecha", "Hora", "Cliente", "Estado"};
    private final IGestorPedidos gp = (IGestorPedidos) GestorPedidos.instanciar();
    private  List<Pedido> listaPedidos;
    
    public ModeloTablaPedidos (){
        this.actualizarLista();
    }
    
    
    //======================
    //      Metodos
    //======================
    //Actualiza la lista con los datos actuales de gestor de productos
    public void actualizarLista() {
        List<Pedido> listaActualizada = gp.verPedidos();
        this.listaPedidos = (listaActualizada != null)? new ArrayList<>(listaActualizada) : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public void actualizarLista(List<Pedido>  lp) {
        this.listaPedidos = (lp != null)? new ArrayList<>(lp) : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public Pedido getProductoEnFila(int fila) {
        if (fila < 0 || fila >= listaPedidos.size()) {
            return null;
        }
        return this.listaPedidos.get(fila);
    }
    @Override
    public int getRowCount() {
        return this.listaPedidos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Evita edición directa en la tabla si se gestionan cambios con los botones
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido u = this.listaPedidos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.verNumero();
            case 1 -> u.verFecha();
            case 2 -> u.verHora();
            case 3 -> u.verCliente();
            case 4 -> u.verEstado();
            default -> null;
        };
    }
}
