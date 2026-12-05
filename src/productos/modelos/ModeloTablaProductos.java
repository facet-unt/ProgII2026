/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author tobias150
 */
public class ModeloTablaProductos extends AbstractTableModel{
    private GestorProductos gp = GestorProductos.instanciar();
    private List<Producto> productos = new ArrayList<>();
    private String[] columnasTabla = {"Codigo", "Categoría", "Descripción", "Precio", "Estado"};

    
    public ModeloTablaProductos(){
        this.actualizarTabla();
    }
    
    public void actualizarTabla(){
        this.productos = gp.menu();
        fireTableDataChanged();
    }
    
    public void actualizarTabla(List<Producto> lista){
        this.productos = lista;
        fireTableDataChanged();
    }
    
    @Override
    public int getRowCount() {
        return this.productos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnasTabla.length;
    }

    @Override
    public Object getValueAt(int i, int j) {
        Producto p = this.productos.get(i);
        
        switch(j){
            case 0 :
                return p.verCodigo();
            case 1 :
                return p.verCategoria();
            case 2 :
                return p.verDescripcion();
            case 3 :
                return p.verPrecio();
            case 4 :
                return p.verEstado();
            default :
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnasTabla[column];
    }
    
    public Producto obtenerProductoSeleccionado(int fila){
        return this.productos.get(fila);
    }
}
