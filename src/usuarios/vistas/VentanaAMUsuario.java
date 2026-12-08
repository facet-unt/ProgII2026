/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package usuarios.vistas;

import interfaces.IControladorAMUsuario;
import java.awt.Color;
import usuarios.controladores.ControladorAMUsuario;
import usuarios.modelos.Cliente;
import usuarios.modelos.Encargado;
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;

/**
 *
 * @author LUCRECIA
 */
public class VentanaAMUsuario extends javax.swing.JDialog {
    private IControladorAMUsuario controlador;
    
    /**
     * Crea una nueva ventana para el alta o modificación de un usuario.
     * @param ventanaPadre la ventana de gestión de usuarios que actúa como ventana padre.
     * @param controlador el controlador encargado de gestionar los eventos de la vista.
     */
    public VentanaAMUsuario(VentanaUsuarios ventanaPadre, ControladorAMUsuario controlador) {
        super(ventanaPadre, true);
        initComponents();
        this.controlador = controlador;
    }
    
    /**
     * Asigna el modelo de datos al desplegable de perfiles de usuario.
     * @param modelo el ModeloComboPerfiles con los perfiles disponibles.
     */
    public void asignarComboPerfil(ModeloComboPerfiles modelo){
        this.comboPerfiles.setModel(modelo);
    }
    
    /**
     * Devuelve el correo electrónico ingresado sin espacios laterales.
     * @return la cadena correspondiente al correo del usuario.
     */
    public String verCorreo (){
        return this.txtCorreo.getText().trim();
    }
    
    /**
     * Devuelve el apellido ingresado sin espacios laterales.
     * @return la cadena correspondiente al apellido del usuario.
     */
    public String verApellido (){
        return this.txtApellido.getText().trim();
    }
    
    /**
     * Devuelve el nombre ingresado sin espacios laterales.
     * @return la cadena correspondiente al nombre del usuario.
     */
    public String verNombre (){
        return this.txtNombre.getText().trim();
    }
    
    /**
     * Devuelve los caracteres ingresados en el campo de contraseña.
     * @return un arreglo de caracteres con la clave ingresada.
     */
    public char[] verClave (){
        return this.passClave.getPassword();
    }
    
    /**
     * Devuelve los caracteres ingresados en el campo de repetición de contraseña.
     * @return un arreglo de caracteres con la repetición de la clave.
     */
    public char[] verClaveRepetida (){
        return this.passRepetirClave.getPassword();
    }
    
    /**
     * Devuelve el perfil actualmente seleccionado en el desplegable.
     * @return el {@link Perfil} seleccionado, o {@code null} si no hay selección.
     */
    public Perfil verPerfil (){
        return ((ModeloComboPerfiles)this.comboPerfiles.getModel()).obtenerEstado();
    }
    
    /**
     * Carga los datos de un usuario existente en los campos del formulario para su modificación,
     * deshabilitando la edición del correo y del perfil.
     * @param usuario el usuario cuyos datos se mostrarán en la ventana.
     */
    public void llenarVentanaModificar(Usuario usuario){
        this.txtCorreo.setDisabledTextColor(Color.DARK_GRAY);
        this.txtCorreo.setText(usuario.verCorreo());
        this.txtCorreo.setEnabled(false);
        this.txtApellido.setText(usuario.verApellido());
        this.txtNombre.setText(usuario.verNombre());
        this.comboPerfiles.setSelectedItem(this.obtenerPerfil(usuario));
        this.comboPerfiles.setEnabled(false);
        this.passClave.setText(usuario.verClave());
        this.passRepetirClave.setText(usuario.verClave());
    }

    private Perfil obtenerPerfil (Usuario usuario){
        if(usuario instanceof Cliente)
            return Perfil.CLIENTE;
        if(usuario instanceof Encargado)
            return Perfil.ENCARGADO;
        return Perfil.EMPLEADO;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        passClave = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        comboPerfiles = new javax.swing.JComboBox();
        jLabel7 = new javax.swing.JLabel();
        passRepetirClave = new javax.swing.JPasswordField();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btnAceptar.setMnemonic('A');
        btnAceptar.setText("Aceptar");
        btnAceptar.setToolTipText("");
        btnAceptar.addActionListener(this::btnAceptarClic);

        btnCancelar.setMnemonic('C');
        btnCancelar.setText("Cancelar");
        btnCancelar.setToolTipText("");
        btnCancelar.addActionListener(this::btnCancelarClic);

        jLabel4.setText("Correo:");

        txtCorreo.setToolTipText("");

        jLabel6.setText("Clave:");

        jLabel1.setText("Apellido:");

        txtApellido.setToolTipText("");

        jLabel2.setText("Nombre:");

        txtNombre.setToolTipText("");

        comboPerfiles.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboPerfiles.addActionListener(this::comboPerfilesSeleccion);

        jLabel7.setText("Repetir Clave:");

        jLabel8.setText("Perfil:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel8)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addGap(3, 3, 3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(passRepetirClave)
                    .addComponent(passClave)
                    .addComponent(txtNombre)
                    .addComponent(txtCorreo)
                    .addComponent(txtApellido)
                    .addComponent(comboPerfiles, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(238, Short.MAX_VALUE)
                .addComponent(btnAceptar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCancelar)
                .addGap(7, 7, 7))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboPerfiles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passRepetirClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAceptar)
                    .addComponent(btnCancelar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel1, jLabel2, jLabel4, jLabel6, jLabel7, jLabel8});

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarClic(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarClic
        controlador.btnAceptarClic(evt);
    }//GEN-LAST:event_btnAceptarClic

    private void btnCancelarClic(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarClic
        controlador.btnCancelarClic(evt);
    }//GEN-LAST:event_btnCancelarClic

    private void comboPerfilesSeleccion(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboPerfilesSeleccion
        controlador.comboPerfilesSeleccion(evt);
    }//GEN-LAST:event_comboPerfilesSeleccion

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JComboBox comboPerfiles;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPasswordField passClave;
    private javax.swing.JPasswordField passRepetirClave;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
