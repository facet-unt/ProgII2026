/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import interfaces.IGestorProductos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


/**
 *
 * @author LUCRECIA
 */
public class ModeloTablaProductos extends AbstractTableModel{
    IGestorProductos gp;
    List<Producto> productos =new ArrayList<>();

    public ModeloTablaProductos(IGestorProductos gp) {
        this.gp = gp;
        productos = gp.menu();
    }
    
    /**
     * Actualiza la tabla para mostrar los productos contenidos en el
     * List recibido
     * @param productosBuscados 
     */
    public void ProductosBuscados(List<Producto> productosBuscados){
        this.productos = productosBuscados;
        fireTableDataChanged();
    }
    
    
    /**
     * Recibe la posicion de una fila y devuelve el producto
     * ubicado en esa fila
     * @param fila
     * @return Producto en la fila especificada
     */
    public Producto verProductoPorFila (int fila){
        int codigo = (Integer)this.getValueAt(fila, 0);
        Producto producto = gp.obtenerProducto(codigo);
        return producto;
    }
    
    @Override
    public int getRowCount() {
        return productos.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Producto u = productos.get(rowIndex);
        switch (columnIndex) {
            case 0: return u.verCodigo();
            case 1: return u.verCategoria();
            case 2: return u.verDescripcion();
            case 3: return u.verPrecio();
            default: return u.verEstado();
        }
    }
    
    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "Código";
            case 1: return "Categoría";
            case 2: return "Descripción";
            case 3: return "Precio";
            default: return "Estado";
        }
    }  
}
