/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ModeloTablaProductos extends AbstractTableModel {

    private List<Producto> productos;
    private List<String> columnas = new ArrayList<>();

    public ModeloTablaProductos(List<Producto> productos) {
        this.productos = productos;
        columnas.add("Codigo");
        columnas.add("Descripcion");
        columnas.add("Categoria");
        columnas.add("Estado");
        columnas.add("Precio");
    }

    @Override
    public int getRowCount() {
        return this.productos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Producto productoObtenido = productos.get(fila);
        switch (columna) {
            case 0:
                return productoObtenido.verCodigo();
            case 1:
                return productoObtenido.verDescripcion();
            case 2:
                return productoObtenido.verCategoria();
            case 3:
                return productoObtenido.verEstado();
            case 4:
                return productoObtenido.verPrecio();
            default:
                throw new IndexOutOfBoundsException("La columna " + columna + " no existe");
        }
    }

    @Override
    public String getColumnName(int columna) {
        return columnas.get(columna);
    }

    /**
     * Actualiza la tabla despues de agregar/modificar/eliminar un producto.
     * @param productos 
     */
    public void actualizarTabla(List<Producto> productos) {
        this.productos = productos;
        fireTableDataChanged();
    }

    /**
     * Obtiene un producto de la tabla.
     * @param fila
     * @return 
     */
    public Producto obtenerProducto(int fila) {
        return productos.get(fila);
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }
}
