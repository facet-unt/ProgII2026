/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.vistas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ModeloTablaProductos extends AbstractTableModel{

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
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    }
    
    
}
