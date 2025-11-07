package vistas;

import javax.swing.JOptionPane;
import logica.Usuario;

public class Login extends javax.swing.JFrame {

    private Inicio inicio;
    private Registro registro;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    public Login() {
        initComponents();
        this.setLocationRelativeTo(this);
        txtUsuario.requestFocus();
        registro = new Registro();
        inicio = new Inicio();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblContraseña = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblUsuario1 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnIniciarSesion = new javax.swing.JButton();
        lblTexto1 = new javax.swing.JLabel();
        lblTexto2 = new javax.swing.JLabel();
        lblTexto4 = new javax.swing.JLabel();
        lblTexto5 = new javax.swing.JLabel();
        btnCrearCuenta = new javax.swing.JButton();
        lblTexto3 = new javax.swing.JLabel();
        btnPrivacidad = new javax.swing.JButton();
        btnAyuda = new javax.swing.JButton();
        panelDecorativo = new javax.swing.JPanel();
        imagen = new javax.swing.JLabel();
        temp = new javax.swing.JButton();
        panelDecorativo2 = new javax.swing.JPanel();
        imagen1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Inicio de sesion");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setFocusable(false);
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblContraseña.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        lblContraseña.setForeground(new java.awt.Color(255, 255, 255));
        lblContraseña.setText("Contraseña:");
        jPanel1.add(lblContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, 140, -1));

        lblTitulo.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Inicia sesión");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, -1, -1));

        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 120, 240, 30));

        lblUsuario1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        lblUsuario1.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuario1.setText("Usuario:");
        jPanel1.add(lblUsuario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 120, -1, -1));
        jPanel1.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 200, 240, 30));

        btnIniciarSesion.setBackground(new java.awt.Color(0, 0, 0));
        btnIniciarSesion.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        btnIniciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        btnIniciarSesion.setText("Iniciar sesion");
        btnIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarSesionActionPerformed(evt);
            }
        });
        jPanel1.add(btnIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 320, -1, -1));

        lblTexto1.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        lblTexto1.setForeground(new java.awt.Color(255, 255, 255));
        lblTexto1.setText("Utiliza tu cuenta de");
        jPanel1.add(lblTexto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, -1));

        lblTexto2.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        lblTexto2.setForeground(new java.awt.Color(255, 255, 255));
        lblTexto2.setText("la empresa.");
        jPanel1.add(lblTexto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));

        lblTexto4.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        lblTexto4.setForeground(new java.awt.Color(255, 255, 255));
        lblTexto4.setText("¿No tienes una cuenta?  Usa los");
        jPanel1.add(lblTexto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 250, -1, -1));

        lblTexto5.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        lblTexto5.setForeground(new java.awt.Color(255, 255, 255));
        lblTexto5.setText("botones de abajo para crear una.");
        jPanel1.add(lblTexto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 270, -1, -1));

        btnCrearCuenta.setBackground(new java.awt.Color(0, 0, 0));
        btnCrearCuenta.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        btnCrearCuenta.setForeground(new java.awt.Color(255, 255, 255));
        btnCrearCuenta.setText("Crear cuenta");
        btnCrearCuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearCuentaActionPerformed(evt);
            }
        });
        jPanel1.add(btnCrearCuenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 320, -1, -1));

        lblTexto3.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        lblTexto3.setForeground(new java.awt.Color(255, 255, 255));
        lblTexto3.setText("¿No tienes usuario?");
        jPanel1.add(lblTexto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 160, -1, -1));

        btnPrivacidad.setBackground(new java.awt.Color(0, 0, 0));
        btnPrivacidad.setForeground(new java.awt.Color(255, 255, 255));
        btnPrivacidad.setText("privacidad");
        btnPrivacidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrivacidadActionPerformed(evt);
            }
        });
        jPanel1.add(btnPrivacidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 320, -1, 30));

        btnAyuda.setBackground(new java.awt.Color(0, 0, 0));
        btnAyuda.setForeground(new java.awt.Color(255, 255, 255));
        btnAyuda.setText("ayuda");
        btnAyuda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAyudaActionPerformed(evt);
            }
        });
        jPanel1.add(btnAyuda, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, -1, 30));

        panelDecorativo.setBackground(new java.awt.Color(102, 102, 102));
        panelDecorativo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        imagen.setForeground(new java.awt.Color(255, 255, 255));
        imagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/usuario.png"))); // NOI18N
        panelDecorativo.add(imagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(54, 6, -1, -1));

        temp.setText("Ver Inicio");
        temp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tempActionPerformed(evt);
            }
        });
        panelDecorativo.add(temp, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 130, 40));

        jPanel1.add(panelDecorativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 600, 80));

        panelDecorativo2.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout panelDecorativo2Layout = new javax.swing.GroupLayout(panelDecorativo2);
        panelDecorativo2.setLayout(panelDecorativo2Layout);
        panelDecorativo2Layout.setHorizontalGroup(
            panelDecorativo2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        panelDecorativo2Layout.setVerticalGroup(
            panelDecorativo2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        jPanel1.add(panelDecorativo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 600, -1));

        imagen1.setForeground(new java.awt.Color(255, 255, 255));
        imagen1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/LogoRedondo2.png"))); // NOI18N
        jPanel1.add(imagen1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 594, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrivacidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrivacidadActionPerformed
        JOptionPane.showMessageDialog(this, "Al utilizar nuestros servicios, nos confías tus datos. Entendemos que es una gran responsabilidad y nos esforzamos al máximo para proteger tu información y permitirte controlarla.");
    }//GEN-LAST:event_btnPrivacidadActionPerformed

    private void btnAyudaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAyudaActionPerformed
        JOptionPane.showMessageDialog(this, "Si no puedes iniciar sesion, recuerda crear una cuenta primero.");
        JOptionPane.showMessageDialog(this, "En caso de que tu error persista, escribenos tu inquietud al siguiente correo: calaveraflameante@gmail.com");
    }//GEN-LAST:event_btnAyudaActionPerformed

    private void btnCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearCuentaActionPerformed
        registro.setVisible(true);
        registro.setLogin(this); //Le digo a la instancia registro de la clase Registro que setee siempre la misma ventana de Login
        this.setVisible(false);
    }//GEN-LAST:event_btnCrearCuentaActionPerformed

    private void btnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarSesionActionPerformed
        String usuarioIngresado = txtUsuario.getText();
        String contraseñaIngresada = new String(txtPassword.getPassword());

        boolean encontrado = false;
        for (Usuario i : Registro.registros) {
            if (i.getUsuario().equals(usuarioIngresado) && i.getPassword().equals(contraseñaIngresada)) {
                JOptionPane.showMessageDialog(this, "Bienvenido, " + i.getNombre());
                Registro.usuarioActual = i;
                txtUsuario.setText("");
                txtPassword.setText("");
                inicio.setVisible(true);
                inicio.setLogin(this);
                this.setVisible(false);
                encontrado = true;
                //this.dispose();
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrecta");
        }
    }//GEN-LAST:event_btnIniciarSesionActionPerformed

    private void tempActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tempActionPerformed
        inicio.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_tempActionPerformed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed

    }//GEN-LAST:event_txtUsuarioActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAyuda;
    private javax.swing.JButton btnCrearCuenta;
    private javax.swing.JButton btnIniciarSesion;
    private javax.swing.JButton btnPrivacidad;
    private javax.swing.JLabel imagen;
    private javax.swing.JLabel imagen1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblContraseña;
    private javax.swing.JLabel lblTexto1;
    private javax.swing.JLabel lblTexto2;
    private javax.swing.JLabel lblTexto3;
    private javax.swing.JLabel lblTexto4;
    private javax.swing.JLabel lblTexto5;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario1;
    private javax.swing.JPanel panelDecorativo;
    private javax.swing.JPanel panelDecorativo2;
    private javax.swing.JButton temp;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables

    public void setRegistro(Registro registro) {
        this.registro = registro;
    }

    public void setInicio(Inicio inicio) {
        this.inicio = inicio;
    }

}
