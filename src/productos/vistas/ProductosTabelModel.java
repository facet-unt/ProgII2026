package productos.vistas;


import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import principal.controladores.interfaces.IGestorProductos;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import usuarios.modelos.Usuario;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tinytuber2
 */
public final class ProductosTabelModel extends DefaultTableModel {
    private final String[] columnas = {"Codigo", "Descripcion", "Categoria", "Estado", "Precio"};
    private final IGestorProductos gp = (IGestorProductos) GestorProductos.instanciar();
    private  List<Producto> listaProductos;
    
    
    public ProductosTabelModel (List<Producto> listaDeProductos){
        this.listaProductos = new ArrayList<>();
        actualizarLista();
    }
    
    //======================
    //      Metodos
    //======================
    //Actualiza la lista con los datos actuales de gestor de productos
    public void actualizarLista() {
        List<Producto> listaActualizada = gp.verProductos();
        this.listaProductos = (listaActualizada != null)? new ArrayList<>(listaActualizada) : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public void actualizarLista(List<Producto>  lp) {
        this.listaProductos = (lp != null)? new ArrayList<>(lp) : new ArrayList<>();
        fireTableDataChanged();
    }
//    //elimina al producto de la lista
//    public void eliminarProducto(Producto producto){
//        if (producto != null && listaProductos.contains(producto))
//            listaProductos.remove(producto);
//        actualizarLista();   
//    }
    
    // Es de Meta IA
    public Producto getProductoEnFila(int fila) {
        if (fila < 0 || fila >= listaProductos.size()) {
            return null;
        }
        return this.listaProductos.get(fila);
    }
    
    //======================
    //      Overrited
    //======================
    
    @Override
    public int getRowCount() {
        return this.listaProductos.size();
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
        Producto u = listaProductos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.verCodigo();
            case 1 -> u.verDescripcion();
            case 2 -> u.verCategoria();
            case 3 -> u.verEstado();
            case 4 -> u.verPrecio();
            default -> null;
        };
    }

    
}
