/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import pedidos.modelos.Pedido;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ModeloTablaPedidos extends AbstractTableModel {

    List<Pedido> pedidos;
    List<String> columnas = new ArrayList<>();

    public ModeloTablaPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        columnas.add("Número");
        columnas.add("Fecha");
        columnas.add("Hora");
        columnas.add("Cliente");
        columnas.add("Estado");
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    @Override
    public int getRowCount() {
        return this.pedidos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.size();
    }

    @Override
    public String getColumnName(int columna) {
        return this.columnas.get(columna);
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Pedido pedidoObtenido = pedidos.get(fila);
        switch (columna) {
            case 0:
                return pedidoObtenido.verNumero();
            case 1:
                return pedidoObtenido.verFechaFormateada();
            case 2:
                return pedidoObtenido.verHoraFormateada();
            case 3:
                return pedidoObtenido.verUnCliente();
            case 4:
                return pedidoObtenido.verEstado();
            default:
                throw new IndexOutOfBoundsException("la columna " + columna + " no existe.");
        }
    }

    /**
     * Obtiene un pedido de la tabla.
     * @param fila
     * @return 
     */
    public Pedido obtenerPedido(int fila) {
        return this.pedidos.get(fila);
    }

    /**
     * Actualiza la tabla despues de agregar/modificar/cancelar un pedido.
     * @param pedidos 
     */
    public void actualizarTabla(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        fireTableDataChanged();
    }
}
