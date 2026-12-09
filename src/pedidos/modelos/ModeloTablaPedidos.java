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
 * Modelo de tabla que gestiona y muestra los {@link Pedido pedidos} registrados
 * en {@link pedidos.vistas.VentanaPedidos}.
 *
 * @author tinytuber2
 */
public class ModeloTablaPedidos extends AbstractTableModel {

    private final String[] columnas = {"Número", "Fecha", "Hora", "Cliente", "Estado"};
    private final IGestorPedidos gp = (IGestorPedidos) GestorPedidos.instanciar();
    private List<Pedido> listaPedidos;

    /**
     * Inicializa el modelo cargando los pedidos actuales desde
     * {@link GestorPedidos}.
     */
    public ModeloTablaPedidos() {
        this.actualizarLista();
    }

    //======================
    //      Metodos
    //======================
    /**
     * Recarga la tabla con todos los pedidos registrados en
     * {@link GestorPedidos}.
     */
    public void actualizarLista() {
        List<Pedido> listaActualizada = gp.verPedidos();
        this.listaPedidos = (listaActualizada != null) ? new ArrayList<>(listaActualizada) : new ArrayList<>();
        fireTableDataChanged();
    }

    /**
     * Reemplaza los pedidos mostrados por la lista indicada y refresca la
     * tabla.
     *
     * @param lp nueva lista de {@link Pedido pedidos} a mostrar
     */
    public void actualizarLista(List<Pedido> lp) {
        this.listaPedidos = (lp != null) ? new ArrayList<>(lp) : new ArrayList<>();
        fireTableDataChanged();
    }

    /**
     * Devuelve el {@link Pedido} ubicado en la fila indicada.
     *
     * @param fila índice de la fila en la tabla
     * @return pedido correspondiente, o {@code null} si el índice es inválido
     */
    public Pedido getPedidoEnFila(int fila) {
        if (fila < 0 || fila >= listaPedidos.size()) {
            return null;
        }
        return this.listaPedidos.get(fila);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getRowCount() {
        return this.listaPedidos.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getColumnCount() {
        return this.columnas.length;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Evita edición directa en la tabla si se gestionan cambios con los botones
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido u = this.listaPedidos.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                u.verNumero();
            case 1 ->
                u.verFecha();
            case 2 ->
                u.verHora();
            case 3 ->
                u.verCliente();
            case 4 ->
                u.verEstado();
            default ->
                null;
        };
    }
}
