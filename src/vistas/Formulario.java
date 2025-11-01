package vistas;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import logica.Ingreso;

public class Formulario extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Formulario.class.getName());
    
    Datos datos = new Datos();
    private JButton botonMesa;
    
    //En este array se guardaran todos los datos de los pedidos de comida/platillos
    public static ArrayList<Ingreso> registroPlatillos= new ArrayList();
    
    private Inicio home;
    
    public Formulario() {
        initComponents();
        this.setLocationRelativeTo(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpEstado = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblSeccion2 = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        lblCantidad = new javax.swing.JLabel();
        lblResponsableFinal = new javax.swing.JLabel();
        lblSeccion1 = new javax.swing.JLabel();
        lblMesa = new javax.swing.JLabel();
        lblNombrePlatillo = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        lblPrecio = new javax.swing.JLabel();
        lblMetodoPago = new javax.swing.JLabel();
        lblResponsableInicial = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnCobrar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        txtMesa = new javax.swing.JTextField();
        txtCantidad = new javax.swing.JTextField();
        txtResponsableInicial = new javax.swing.JTextField();
        rdbEsperando = new javax.swing.JRadioButton();
        rdbPaga = new javax.swing.JRadioButton();
        txtResponsableFinal = new javax.swing.JTextField();
        txtNombrePlatillo = new javax.swing.JTextField();
        txtSubtotal = new javax.swing.JTextField();
        txtPrecio = new javax.swing.JTextField();
        cbxMetodoPago = new javax.swing.JComboBox<>();
        panelSeccion2 = new javax.swing.JPanel();
        panelSeccion1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Formulario ");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblSeccion2.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblSeccion2.setForeground(new java.awt.Color(255, 255, 255));
        lblSeccion2.setText("Detalle del pedido");
        jPanel1.add(lblSeccion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 250, -1, -1));

        lblEstado.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblEstado.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado.setText(" Estado:");
        jPanel1.add(lblEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 150, 70, -1));

        lblCantidad.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblCantidad.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidad.setText("Cantidad:");
        jPanel1.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 390, 90, -1));

        lblResponsableFinal.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblResponsableFinal.setForeground(new java.awt.Color(255, 255, 255));
        lblResponsableFinal.setText("Responsable Final:");
        jPanel1.add(lblResponsableFinal, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        lblSeccion1.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblSeccion1.setForeground(new java.awt.Color(255, 255, 255));
        lblSeccion1.setText("Informacion de la mesa");
        jPanel1.add(lblSeccion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 220, -1));

        lblMesa.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblMesa.setForeground(new java.awt.Color(255, 255, 255));
        lblMesa.setText("Nº de mesa:");
        jPanel1.add(lblMesa, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, -1, -1));

        lblNombrePlatillo.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblNombrePlatillo.setForeground(new java.awt.Color(255, 255, 255));
        lblNombrePlatillo.setText("Nombre del platillo:");
        jPanel1.add(lblNombrePlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        lblSubtotal.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblSubtotal.setForeground(new java.awt.Color(255, 255, 255));
        lblSubtotal.setText("Subtotal:");
        jPanel1.add(lblSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 470, 80, -1));

        lblPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblPrecio.setForeground(new java.awt.Color(255, 255, 255));
        lblPrecio.setText("Precio unitario:");
        jPanel1.add(lblPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 350, -1, -1));

        lblMetodoPago.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblMetodoPago.setForeground(new java.awt.Color(255, 255, 255));
        lblMetodoPago.setText("Metodo de pago:");
        jPanel1.add(lblMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 430, -1, -1));

        lblResponsableInicial.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        lblResponsableInicial.setForeground(new java.awt.Color(255, 255, 255));
        lblResponsableInicial.setText("Responsable Inicial:");
        jPanel1.add(lblResponsableInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, -1, -1));

        btnCancelar.setBackground(new java.awt.Color(255, 0, 0));
        btnCancelar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setText("Eliminar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 520, -1, -1));

        btnCobrar.setBackground(new java.awt.Color(102, 102, 0));
        btnCobrar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnCobrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCobrar.setText("Cobrar");
        btnCobrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCobrarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCobrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 520, -1, -1));

        btnGuardar.setBackground(new java.awt.Color(0, 172, 49));
        btnGuardar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel1.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 520, 110, -1));
        jPanel1.add(txtMesa, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 70, 310, -1));
        jPanel1.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 390, 130, -1));
        jPanel1.add(txtResponsableInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 110, 310, -1));

        grpEstado.add(rdbEsperando);
        rdbEsperando.setForeground(new java.awt.Color(255, 255, 255));
        rdbEsperando.setText("Esperando paga");
        jPanel1.add(rdbEsperando, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 150, -1, -1));

        grpEstado.add(rdbPaga);
        rdbPaga.setForeground(new java.awt.Color(255, 255, 255));
        rdbPaga.setText("Paga");
        jPanel1.add(rdbPaga, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 150, -1, -1));
        jPanel1.add(txtResponsableFinal, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 190, 310, -1));
        jPanel1.add(txtNombrePlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 310, -1));
        jPanel1.add(txtSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 470, 230, -1));
        jPanel1.add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 350, 230, -1));

        cbxMetodoPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Efectivo", "Tarjeta", "Transferencia", "Bonos u otros" }));
        jPanel1.add(cbxMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 430, -1, -1));

        panelSeccion2.setBackground(new java.awt.Color(0, 102, 0));
        jPanel1.add(panelSeccion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 240, 210, 40));

        panelSeccion1.setBackground(new java.awt.Color(153, 153, 0));
        jPanel1.add(panelSeccion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, 310, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 660, 590));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void limpiar() {
        txtMesa.setText("");
        txtResponsableInicial.setText("");
        grpEstado.clearSelection();
        txtResponsableFinal.setText("");
        txtNombrePlatillo.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        cbxMetodoPago.setSelectedIndex(-1);
        txtSubtotal.setText("");
    }
    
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

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        JOptionPane.showMessageDialog(this, "Se ha guardado el pedido exitosamente");
        home.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCobrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCobrarActionPerformed
        String numeroMesa = txtMesa.getText();
        String responsableInicial = txtResponsableInicial.getText();
        String responsableFinal = txtResponsableFinal.getText();
        boolean estado = true;
        String nombrePlatillo = txtNombrePlatillo.getText();
        double precioUnitario = Double.parseDouble(txtPrecio.getText());
        float cantidad = Float.parseFloat(txtCantidad.getText());
        String metodoPago = cbxMetodoPago.getSelectedItem().toString();
        double subtotal = Double.parseDouble(txtSubtotal.getText());
        
        registroPlatillos.add(new Ingreso(numeroMesa, responsableInicial, responsableFinal, estado, 
        nombrePlatillo, precioUnitario, cantidad, metodoPago, subtotal));
        datos.mostrar();
        limpiar();
        JOptionPane.showMessageDialog(this, "Pedido cobrado exitosamente");
        this.setVisible(false);
        botonMesa.setBackground(Color.LIGHT_GRAY);
        botonMesa.setForeground(Color.BLACK);
        
    }//GEN-LAST:event_btnCobrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCobrar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cbxMetodoPago;
    private javax.swing.ButtonGroup grpEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblMesa;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblNombrePlatillo;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblResponsableFinal;
    private javax.swing.JLabel lblResponsableInicial;
    private javax.swing.JLabel lblSeccion1;
    private javax.swing.JLabel lblSeccion2;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JPanel panelSeccion1;
    private javax.swing.JPanel panelSeccion2;
    private javax.swing.JRadioButton rdbEsperando;
    private javax.swing.JRadioButton rdbPaga;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtMesa;
    private javax.swing.JTextField txtNombrePlatillo;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtResponsableFinal;
    private javax.swing.JTextField txtResponsableInicial;
    private javax.swing.JTextField txtSubtotal;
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
    
    
}
