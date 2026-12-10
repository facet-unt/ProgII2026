/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.Empleado;
import usuarios.modelos.Encargado;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;

/**
 *
 * @author Usuario
 */
public class ModeloTablaUsuarios extends AbstractTableModel {

    private List<Usuario> usuarios;
    private final List<String> columnas = new ArrayList<>();

    public ModeloTablaUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios != null ? usuarios : new ArrayList<>();
        columnas.add("Correo");
        columnas.add("Apellido");
        columnas.add("Nombre");
        columnas.add("Perfil");
    }

    @Override
    public int getRowCount() {
        return this.usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.size();
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Usuario usuarioObtenido = usuarios.get(fila);
        return switch (columna) {
            case 0 ->
                usuarioObtenido.verCorreo();
            case 1 ->
                usuarioObtenido.verApellido();
            case 2 ->
                usuarioObtenido.verNombre();
            case 3 -> {
                if (usuarioObtenido instanceof Empleado) {
                    yield Perfil.EMPLEADO;
                } else if (usuarioObtenido instanceof Encargado) {
                    yield Perfil.ENCARGADO;
                } else if (usuarioObtenido instanceof Cliente) {
                    yield Perfil.CLIENTE;
                }

                yield usuarioObtenido.getClass().getSimpleName();
            }
            default ->
                throw new IndexOutOfBoundsException("La columna " + columna + " no existe");
        };
    }

    @Override
    public String getColumnName(int columna) {
        return columnas.get(columna);
    }

    /**
     * Actualiza la tabla despues de agregar/modificar/eliminar un usuario.
     * @param usuarios 
     */
    public void actualizarTabla(List<Usuario> usuarios) {
        this.usuarios = usuarios != null ? usuarios : new ArrayList<>();
        fireTableDataChanged();
    }

    /**
     * Obtiene un usuario de la tabla.
     * @param fila
     * @return 
     */
    public Usuario obtenerUsuario(int fila) {
        return usuarios.get(fila);
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }
}
