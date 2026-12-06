/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.vistas;

import interfaces.IControladorAMUsuario;
import java.awt.Dialog;
import usuarios.modelos.Empleado;
import usuarios.modelos.Encargado;
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;

/**
 *
 * @author user
 */
//public class VentanaAMUsuario extends javax.swing.JDialog {
//    private IControladorAMUsuario controlador;
//
//    public VentanaAMUsuario(Dialog ventanaPadre, IControladorAMUsuario controlador, Usuario usuarioAModificar) {
//        super(ventanaPadre, true);
//        this.controlador = controlador;
//        initComponents();
//        configurarComponentes(usuarioAModificar);
//    }
//
//    private void configurarComponentes(Usuario usuarioAModificar) {
//        comboPerfil.setModel(new ModeloComboPerfiles());
//
//        btnAceptar.setMnemonic('A');
//        btnCancelar.setMnemonic('C');
//
//        btnAceptar.addActionListener(evt -> controlador.btnAceptarClic(evt));
//        btnCancelar.addActionListener(evt -> controlador.btnCancelarClic(evt));
//        comboPerfil.addActionListener(evt -> controlador.comboPerfilesSeleccion(evt));
//
//        if (usuarioAModificar == null) {
//            this.setTitle(IControladorAMUsuario.TITULO_NUEVO);
//            comboPerfil.setSelectedItem(Perfil.CLIENTE);
//        } else {
//            this.setTitle(IControladorAMUsuario.TITULO_MODIFICAR);
//            txtCorreo.setText(usuarioAModificar.verCorreo());
//            txtCorreo.setEditable(false);
//            txtCorreo.setEnabled(false);
//
//            txtApellido.setText(usuarioAModificar.verApellido());
//            txtNombre.setText(usuarioAModificar.verNombre());
//
//            if (usuarioAModificar instanceof Empleado) {
//                comboPerfil.setSelectedItem(Perfil.EMPLEADO);
//            } else if (usuarioAModificar instanceof Encargado) {
//                comboPerfil.setSelectedItem(Perfil.ENCARGADO);
//            } else {
//                comboPerfil.setSelectedItem(Perfil.CLIENTE);
//            }
//            comboPerfil.setEnabled(false);
//
//            passClave.setText(usuarioAModificar.verClave());
//            passRepetirClave.setText(usuarioAModificar.verClave());
//        }
//    }
//
//    public String verCorreo() {
//        return txtCorreo.getText();
//    }
//
//    public String verApellido() {
//        return txtApellido.getText();
//    }
//
//    public String verNombre() {
//        return txtNombre.getText();
//    }
//
//    public Perfil verPerfil() {
//        return ((ModeloComboPerfiles) comboPerfil.getModel()).obtenerPerfil();
//    }
//
//    public String verClave() {
//        return new String(passClave.getPassword());
//    }
//
//    public String verClaveRepetida() {
//        return new String(passRepetirClave.getPassword());
//    }
//
//    private void initComponents() {
//        lblCorreo = new javax.swing.JLabel();
//        txtCorreo = new javax.swing.JTextField();
//        lblApellido = new javax.swing.JLabel();
//        txtApellido = new javax.swing.JTextField();
//        lblNombre = new javax.swing.JLabel();
//        txtNombre = new javax.swing.JTextField();
//        lblPerfil = new javax.swing.JLabel();
//        comboPerfil = new javax.swing.JComboBox<>();
//        lblClave = new javax.swing.JLabel();
//        passClave = new javax.swing.JPasswordField();
//        lblRepetirClave = new javax.swing.JLabel();
//        passRepetirClave = new javax.swing.JPasswordField();
//        btnAceptar = new javax.swing.JButton();
//        btnCancelar = new javax.swing.JButton();
//
//        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
//        setResizable(false);
//
//        lblCorreo.setText("Correo:");
//        lblApellido.setText("Apellido:");
//        lblNombre.setText("Nombre:");
//        lblPerfil.setText("Perfil:");
//        lblClave.setText("Clave:");
//        lblRepetirClave.setText("Repetir clave:");
//
//        btnAceptar.setText("Aceptar");
//        btnCancelar.setText("Cancelar");
//
//        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
//        getContentPane().setLayout(layout);
//        layout.setHorizontalGroup(
//            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(layout.createSequentialGroup()
//                .addContainerGap()
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                        .addGap(0, 210, Short.MAX_VALUE)
//                        .addComponent(btnAceptar)
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                        .addComponent(btnCancelar))
//                    .addGroup(layout.createSequentialGroup()
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(lblCorreo)
//                            .addComponent(lblApellido)
//                            .addComponent(lblNombre)
//                            .addComponent(lblPerfil)
//                            .addComponent(lblClave)
//                            .addComponent(lblRepetirClave))
//                        .addGap(24, 24, 24)
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(txtCorreo)
//                            .addComponent(txtApellido)
//                            .addComponent(txtNombre)
//                            .addComponent(comboPerfil, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                            .addComponent(passClave)
//                            .addComponent(passRepetirClave))))
//                .addContainerGap())
//        );
//        layout.setVerticalGroup(
//            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(layout.createSequentialGroup()
//                .addContainerGap()
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblCorreo)
//                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblApellido)
//                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblNombre)
//                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblPerfil)
//                    .addComponent(comboPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblClave)
//                    .addComponent(passClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(lblRepetirClave)
//                    .addComponent(passRepetirClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addGap(18, 18, 18)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(btnCancelar)
//                    .addComponent(btnAceptar))
//                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
//        );
//
//        pack();
//    }
//
//    private javax.swing.JButton btnAceptar;
//    private javax.swing.JButton btnCancelar;
//    private javax.swing.JComboBox<Perfil> comboPerfil;
//    private javax.swing.JLabel lblApellido;
//    private javax.swing.JLabel lblClave;
//    private javax.swing.JLabel lblCorreo;
//    private javax.swing.JLabel lblNombre;
//    private javax.swing.JLabel lblPerfil;
//    private javax.swing.JLabel lblRepetirClave;
//    private javax.swing.JPasswordField passClave;
//    private javax.swing.JPasswordField passRepetirClave;
//    private javax.swing.JTextField txtApellido;
//    private javax.swing.JTextField txtCorreo;
//    private javax.swing.JTextField txtNombre;
//}
