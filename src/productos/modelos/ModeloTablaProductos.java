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
    private IGestorProductos gestorProductos;
    private List<Producto> productos =new ArrayList<>();

    /**
     * Crea una nueva instancia del modelo de tabla cargando el menú completo
     * de productos desde el gestor.
     * @param gestorProductos el gestor de productos del cual se obtienen los datos.
     */
    public ModeloTablaProductos(IGestorProductos gestorProductos) {
        this.gestorProductos = gestorProductos;
        productos = gestorProductos.menu();
    }
    
   /**
     * Actualiza la tabla para mostrar los productos contenidos en la lista recibida
     * y notifica a la vista para refrescar los datos.
     * @param productosBuscados la lista de productos filtrados a mostrar.
     */
    public void ProductosBuscados(List<Producto> productosBuscados){
        this.productos = productosBuscados;
        fireTableDataChanged();
    }
    
    
    /**
     * Recibe la posición de una fila y devuelve el producto ubicado en esa fila.
     * @param fila el índice de la fila seleccionada en la tabla.
     * @return el producto ubicado en la fila especificada, o null si el índice está fuera de rango.
     */
    public Producto verProductoPorFila (int fila){
        int codigo = (Integer)this.getValueAt(fila, 0);
        Producto producto = gestorProductos.obtenerProducto(codigo);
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
