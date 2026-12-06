/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import usuarios.modelos.Cliente;

/**
 *
 * @author Arebalo
 */
public class ModeloTablaPedidos extends AbstractTableModel{
    private static final String[] COLUMNAS = {"Número", "Fecha", "Hora", "Cliente", "Estado"};
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private List<Pedido> pedidos = new ArrayList<>();

    public ModeloTablaPedidos(List<Pedido> pedidos) {
        if (pedidos != null) {
            this.pedidos = pedidos;
        }
    }

    @Override
    public int getRowCount() {
        return this.pedidos.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNAS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido p = this.pedidos.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.verNumero();
            case 1:
                return (p.verFechaYHora() != null) ? p.verFechaYHora().format(FORMATO_FECHA) : "";
            case 2:
                return (p.verFechaYHora() != null) ? p.verFechaYHora().format(FORMATO_HORA) : "";
            case 3:
                Cliente c = p.verCliente();
                return (c != null) ? c.verApellido() + ", " + c.verNombre() : "";
            case 4:
                return p.verEstado();
            default:
                return "";
        }
    }

    public Pedido verPedido(int fila) {
        if (fila >= 0 && fila < this.pedidos.size()) {
            return this.pedidos.get(fila);
        }
        return null;
    }

    public void actualizar(List<Pedido> pedidos) {
        this.pedidos = (pedidos != null) ? pedidos : new ArrayList<>();
        this.fireTableDataChanged();
    }
    
}
