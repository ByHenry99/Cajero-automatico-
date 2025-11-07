package vistas;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.Ingreso;

public class Formulario extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Formulario.class.getName());
    
    static DefaultComboBoxModel<String> modeloNombre = new DefaultComboBoxModel<>();
    private Cajero cobrar;
    Datos datos = new Datos();
    private JButton botonMesa;
    
    //En este array se guardaran todos los datos de los pedidos de comida/platillos
    public static ArrayList<Ingreso> registroPlatillos= new ArrayList();
    
    static String responsableInicialEstatico;
    static String responsableFinalEstatico;
    static String nombrePlatilloEstatico;
    static String cantidadEstatico;
    static String metodoPagoEstatico;
    
    private Inicio home;
    
    public Formulario() {
        initComponents();
        this.setLocationRelativeTo(this);
        txtCantidad.requestFocus();
        cobrar = new Cajero();
        cbxNombrePlatillo.setModel(modeloNombre);
        String[] encabezados = {"Platillo", "Cantidad", "Tipo_pago"};
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpEstado = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblDetallePedido = new javax.swing.JLabel();
        lblMetodoPago = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnCobrar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        txtCantidad = new javax.swing.JTextField();
        panelDetallePedido = new javax.swing.JPanel();
        cbxMetodoPago = new javax.swing.JComboBox<>();
        lblCantidad1 = new javax.swing.JLabel();
        cbxNombrePlatillo = new javax.swing.JComboBox<>();
        lblNombrePlatillo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Formulario ");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));
        jPanel1.setMinimumSize(new java.awt.Dimension(680, 272));
        jPanel1.setPreferredSize(new java.awt.Dimension(640, 271));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDetallePedido.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblDetallePedido.setForeground(new java.awt.Color(255, 255, 255));
        lblDetallePedido.setText("Detalle del pedido");
        jPanel1.add(lblDetallePedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 30, -1, -1));

        lblMetodoPago.setBackground(new java.awt.Color(0, 0, 0));
        lblMetodoPago.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblMetodoPago.setText("Metodo de pago");
        jPanel1.add(lblMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 190, 130, -1));

        btnCancelar.setBackground(new java.awt.Color(255, 0, 0));
        btnCancelar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setText("Eliminar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 270, -1, -1));

        btnCobrar.setBackground(new java.awt.Color(102, 102, 0));
        btnCobrar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnCobrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCobrar.setText("Cobrar");
        btnCobrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCobrarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCobrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, -1, -1));

        btnGuardar.setBackground(new java.awt.Color(0, 172, 49));
        btnGuardar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel1.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 270, 110, -1));
        jPanel1.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 160, 140, -1));

        panelDetallePedido.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.add(panelDetallePedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 210, 40));

        cbxMetodoPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Efectivo", "Tarjeta", "Transferencia", "Bonos u otros"}));
        jPanel1.add(cbxMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 220, 140, -1));

        lblCantidad1.setBackground(new java.awt.Color(0, 0, 0));
        lblCantidad1.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblCantidad1.setText("Cantidad");
        jPanel1.add(lblCantidad1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 130, 80, -1));

        cbxNombrePlatillo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {""}));
        jPanel1.add(cbxNombrePlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 140, -1));

        lblNombrePlatillo.setBackground(new java.awt.Color(0, 0, 0));
        lblNombrePlatillo.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblNombrePlatillo.setText("Nombre del platillo");
        jPanel1.add(lblNombrePlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 70, 160, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 320));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void limpiar() {
        cbxNombrePlatillo.setSelectedIndex(-1);
        txtCantidad.setText("");
        cbxMetodoPago.setSelectedIndex(-1);
    }
    
    public boolean verificar(){
        if (cbxNombrePlatillo.getSelectedIndex() == -1 || txtCantidad.getText().trim().isEmpty() ||
            cbxMetodoPago.getSelectedIndex() == -1) {
            return true;
        }else{
            return false;
        }
    }
    
    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
       
    }//GEN-LAST:event_formWindowActivated

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (verificar()) {
            JOptionPane.showMessageDialog(this, "Por favor rellena todos los campos");
        }else{
            responsableInicialEstatico = Registro.usuarioActual.getNombre();
            nombrePlatilloEstatico = (String) cbxNombrePlatillo.getSelectedItem();
            cantidadEstatico = txtCantidad.getText();
            metodoPagoEstatico = (String) cbxMetodoPago.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Se ha guardado el pedido exitosamente");
            home.setVisible(true);
            this.setVisible(false);
        }
        
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCobrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCobrarActionPerformed
        if (verificar()) {
            JOptionPane.showMessageDialog(this, "Por favor rellena todos los campos");
        }else{
            if (responsableInicialEstatico == null) {
                responsableInicialEstatico = Registro.usuarioActual.getNombre();
            }
            nombrePlatilloEstatico = (String) cbxNombrePlatillo.getSelectedItem();
            cantidadEstatico = txtCantidad.getText();
            metodoPagoEstatico = (String) cbxMetodoPago.getSelectedItem();
            responsableFinalEstatico = Registro.usuarioActual.getNombre();
            cobrar.setVisible(true);
            cobrar.setForm(this);
            this.setVisible(false);
        }
        
        
    }//GEN-LAST:event_btnCobrarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int op = JOptionPane.showConfirmDialog(this, "¿Estas seguro de que deseas borrar este pedido?",
            "Borrar pedido", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (op == JOptionPane.YES_OPTION) {
            limpiar();
            home.setVisible(true);
            this.setVisible(false);

            if (botonMesa != null) {
                botonMesa.setBackground(Color.LIGHT_GRAY);
                botonMesa.setForeground(Color.BLACK);
            }
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened

    }//GEN-LAST:event_formWindowOpened

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCobrar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cbxMetodoPago;
    private javax.swing.JComboBox<String> cbxNombrePlatillo;
    private javax.swing.ButtonGroup grpEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCantidad1;
    private javax.swing.JLabel lblDetallePedido;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblNombrePlatillo;
    private javax.swing.JPanel panelDetallePedido;
    private javax.swing.JTextField txtCantidad;
    // End of variables declaration//GEN-END:variables

    public void setHome(Inicio home) {
        this.home = home;
    }

    public void setBotonMesa(JButton botonMesa) {
        this.botonMesa = botonMesa;
    }

    public void setDatos(Datos datos) {
        this.datos = datos;
    }

    public void setBtnCobrar(JButton btnCobrar) {
        this.btnCobrar = btnCobrar;
    }
    
}
