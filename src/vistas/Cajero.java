package vistas;

import java.awt.Color;
import javax.swing.JOptionPane;
import logica.Ingreso;
import logica.Platillo;

public class Cajero extends javax.swing.JFrame {
    
    private Formulario form;
    private Datos datos;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Cajero.class.getName());
    

    public Cajero() {
        initComponents();
        this.setLocationRelativeTo(this);
    }
    
    public void calcularDevolucion(){
        double subtotal = Double.parseDouble(txtSubtotal.getText());
        double dineroRecibido = Double.parseDouble(txtDineroRecibido.getText());
        
        double devolucion = dineroRecibido - subtotal;
        
        txtDevolucion.setText(devolucion + "");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel = new javax.swing.JPanel();
        panelInformacionMesa = new javax.swing.JPanel();
        lblInformacionMesa = new javax.swing.JLabel();
        lblResponsableInicial = new javax.swing.JLabel();
        lblNumeroMesa = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        lblDineroRecibido = new javax.swing.JLabel();
        txtNumeroMesa = new javax.swing.JTextField();
        txtResponsableInicial = new javax.swing.JTextField();
        rdbEsperando = new javax.swing.JRadioButton();
        txtResponsableFInal = new javax.swing.JTextField();
        panelTitulo1 = new javax.swing.JPanel();
        lblTitulo1 = new javax.swing.JLabel();
        lblDevolucion = new javax.swing.JLabel();
        txtDevolucion = new javax.swing.JTextField();
        panelnformacionPedido = new javax.swing.JPanel();
        lblInformacionPedido = new javax.swing.JLabel();
        txtDineroRecibido = new javax.swing.JTextField();
        lblNombrePedido = new javax.swing.JLabel();
        txtNombrePedido = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        lblMetodoPago = new javax.swing.JLabel();
        txtSubtotal = new javax.swing.JTextField();
        btnFinalizarPedido = new javax.swing.JButton();
        btnCancelarCobro = new javax.swing.JButton();
        txtPrecio = new javax.swing.JTextField();
        lblResponsableFinal = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        txtMetodoPago = new javax.swing.JTextField();
        btnCalcular = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel.setBackground(new java.awt.Color(255, 204, 102));
        jPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelInformacionMesa.setBackground(new java.awt.Color(0, 0, 0));

        lblInformacionMesa.setBackground(new java.awt.Color(255, 255, 255));
        lblInformacionMesa.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblInformacionMesa.setForeground(new java.awt.Color(255, 255, 255));
        lblInformacionMesa.setText("Informacion de la mesa");

        javax.swing.GroupLayout panelInformacionMesaLayout = new javax.swing.GroupLayout(panelInformacionMesa);
        panelInformacionMesa.setLayout(panelInformacionMesaLayout);
        panelInformacionMesaLayout.setHorizontalGroup(
            panelInformacionMesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInformacionMesaLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lblInformacionMesa)
                .addContainerGap(31, Short.MAX_VALUE))
        );
        panelInformacionMesaLayout.setVerticalGroup(
            panelInformacionMesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInformacionMesaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblInformacionMesa)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel.add(panelInformacionMesa, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 300, 270, -1));

        lblResponsableInicial.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblResponsableInicial.setText("Responsable Inicial");
        jPanel.add(lblResponsableInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 410, -1, -1));

        lblNumeroMesa.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblNumeroMesa.setText("Nº de mesa");
        jPanel.add(lblNumeroMesa, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 350, -1, -1));

        lblEstado.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblEstado.setText("Estado");
        jPanel.add(lblEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 470, 60, -1));

        lblDineroRecibido.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblDineroRecibido.setText("Dinero recibido");
        jPanel.add(lblDineroRecibido, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, -1, -1));

        txtNumeroMesa.setForeground(new java.awt.Color(51, 51, 51));
        txtNumeroMesa.setEnabled(false);
        jPanel.add(txtNumeroMesa, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 380, 190, -1));

        txtResponsableInicial.setForeground(new java.awt.Color(51, 51, 51));
        txtResponsableInicial.setEnabled(false);
        jPanel.add(txtResponsableInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 440, 190, -1));

        rdbEsperando.setBackground(new java.awt.Color(0, 0, 0));
        rdbEsperando.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        rdbEsperando.setText("Esperando pago");
        rdbEsperando.setEnabled(false);
        jPanel.add(rdbEsperando, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 500, 150, -1));

        txtResponsableFInal.setForeground(new java.awt.Color(51, 51, 51));
        txtResponsableFInal.setEnabled(false);
        jPanel.add(txtResponsableFInal, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 560, 190, -1));

        panelTitulo1.setBackground(new java.awt.Color(0, 0, 0));

        lblTitulo1.setBackground(new java.awt.Color(255, 255, 255));
        lblTitulo1.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo1.setText("Cajero");

        javax.swing.GroupLayout panelTitulo1Layout = new javax.swing.GroupLayout(panelTitulo1);
        panelTitulo1.setLayout(panelTitulo1Layout);
        panelTitulo1Layout.setHorizontalGroup(
            panelTitulo1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTitulo1Layout.createSequentialGroup()
                .addContainerGap(74, Short.MAX_VALUE)
                .addComponent(lblTitulo1)
                .addGap(82, 82, 82))
        );
        panelTitulo1Layout.setVerticalGroup(
            panelTitulo1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTitulo1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel.add(panelTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, -1, -1));

        lblDevolucion.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblDevolucion.setText("Devolucion");
        jPanel.add(lblDevolucion, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 130, 100, -1));

        txtDevolucion.setEditable(false);
        txtDevolucion.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        txtDevolucion.setForeground(new java.awt.Color(102, 102, 102));
        txtDevolucion.setText("0");
        txtDevolucion.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDevolucionFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDevolucionFocusLost(evt);
            }
        });
        jPanel.add(txtDevolucion, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 160, 210, 30));

        panelnformacionPedido.setBackground(new java.awt.Color(0, 0, 0));

        lblInformacionPedido.setBackground(new java.awt.Color(255, 255, 255));
        lblInformacionPedido.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblInformacionPedido.setForeground(new java.awt.Color(255, 255, 255));
        lblInformacionPedido.setText("Informacion del pedido");

        javax.swing.GroupLayout panelnformacionPedidoLayout = new javax.swing.GroupLayout(panelnformacionPedido);
        panelnformacionPedido.setLayout(panelnformacionPedidoLayout);
        panelnformacionPedidoLayout.setHorizontalGroup(
            panelnformacionPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelnformacionPedidoLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lblInformacionPedido)
                .addContainerGap(31, Short.MAX_VALUE))
        );
        panelnformacionPedidoLayout.setVerticalGroup(
            panelnformacionPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelnformacionPedidoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblInformacionPedido)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel.add(panelnformacionPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, -1, -1));

        txtDineroRecibido.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        txtDineroRecibido.setForeground(new java.awt.Color(102, 102, 102));
        txtDineroRecibido.setText("Ingrese el dinero recibido:");
        txtDineroRecibido.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDineroRecibidoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDineroRecibidoFocusLost(evt);
            }
        });
        txtDineroRecibido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDineroRecibidoActionPerformed(evt);
            }
        });
        jPanel.add(txtDineroRecibido, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 210, 30));

        lblNombrePedido.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblNombrePedido.setText("Nombre del pedido");
        jPanel.add(lblNombrePedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 350, -1, -1));

        txtNombrePedido.setForeground(new java.awt.Color(51, 51, 51));
        txtNombrePedido.setEnabled(false);
        jPanel.add(txtNombrePedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, 190, -1));

        lblPrecio.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblPrecio.setText("Precio");
        jPanel.add(lblPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 410, -1, -1));

        txtCantidad.setForeground(new java.awt.Color(51, 51, 51));
        txtCantidad.setText("0");
        txtCantidad.setEnabled(false);
        jPanel.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 500, 190, -1));

        lblCantidad.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblCantidad.setText("Cantidad");
        jPanel.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 470, 80, -1));

        lblMetodoPago.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMetodoPago.setText("Metodo de pago");
        jPanel.add(lblMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 530, 140, -1));

        txtSubtotal.setForeground(new java.awt.Color(51, 51, 51));
        txtSubtotal.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSubtotal.setEnabled(false);
        jPanel.add(txtSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 630, 190, 30));

        btnFinalizarPedido.setBackground(new java.awt.Color(0, 51, 0));
        btnFinalizarPedido.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnFinalizarPedido.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalizarPedido.setText("Finalizar pedido");
        btnFinalizarPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarPedidoActionPerformed(evt);
            }
        });
        jPanel.add(btnFinalizarPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(238, 210, 180, -1));

        btnCancelarCobro.setBackground(new java.awt.Color(255, 0, 0));
        btnCancelarCobro.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnCancelarCobro.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelarCobro.setText("Cancelar cobro");
        btnCancelarCobro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarCobroActionPerformed(evt);
            }
        });
        jPanel.add(btnCancelarCobro, new org.netbeans.lib.awtextra.AbsoluteConstraints(242, 250, 170, -1));

        txtPrecio.setForeground(new java.awt.Color(51, 51, 51));
        txtPrecio.setText("0");
        txtPrecio.setEnabled(false);
        jPanel.add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 440, 190, -1));

        lblResponsableFinal.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblResponsableFinal.setText("Responsable FInal");
        jPanel.add(lblResponsableFinal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 530, 170, -1));

        lblSubtotal.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblSubtotal.setText("SUBTOTAL");
        jPanel.add(lblSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 600, -1, -1));

        txtMetodoPago.setForeground(new java.awt.Color(51, 51, 51));
        txtMetodoPago.setEnabled(false);
        jPanel.add(txtMetodoPago, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 560, 190, -1));

        btnCalcular.setBackground(new java.awt.Color(0, 0, 0));
        btnCalcular.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        btnCalcular.setForeground(new java.awt.Color(255, 255, 255));
        btnCalcular.setText("Calcular");
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });
        jPanel.add(btnCalcular, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 160, -1, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 663, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 675, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDineroRecibidoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDineroRecibidoFocusGained
        txtDineroRecibido.setText("");
    }//GEN-LAST:event_txtDineroRecibidoFocusGained

    private void txtDineroRecibidoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDineroRecibidoFocusLost
        if (txtDineroRecibido.getText().equals("")) {
            txtDineroRecibido.setText("Ingrese el dinero recibido: ");
        }
    }//GEN-LAST:event_txtDineroRecibidoFocusLost

    private void txtDineroRecibidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDineroRecibidoActionPerformed
        
    }//GEN-LAST:event_txtDineroRecibidoActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        rdbEsperando.setSelected(true);
        txtResponsableInicial.setText(Formulario.responsableInicialEstatico);
        txtResponsableFInal.setText(Formulario.responsableFinalEstatico);
        txtNumeroMesa.setText(Inicio.numeroMesaEstatico+"");
        
        int n = Formulario.modeloNombre.getSize();        // número de elementos
        String nombreBuscado = Formulario.nombrePlatilloEstatico;
        
        for (int i = 0; i < n; i++) {
            Platillo p = Formulario.modeloNombre.getElementAt(i);
            if (p.getNombre().equals(nombreBuscado)) {
                txtNombrePedido.setText(p.getNombre());
                txtPrecio.setText(String.valueOf(p.getPrecio()));
                break;
            }
        }
        
        txtCantidad.setText(Formulario.cantidadEstatico);
        txtMetodoPago.setText(Formulario.metodoPagoEstatico);


        double precio = Double.parseDouble(txtPrecio.getText());
        double cantidad = Double.parseDouble(txtCantidad.getText());
        double subtotal = precio * cantidad;


        txtSubtotal.setText(subtotal+"");

    }//GEN-LAST:event_formWindowOpened

    private void txtDevolucionFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDevolucionFocusGained

    }//GEN-LAST:event_txtDevolucionFocusGained

    private void txtDevolucionFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDevolucionFocusLost

    }//GEN-LAST:event_txtDevolucionFocusLost

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        
    }//GEN-LAST:event_formWindowActivated

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        calcularDevolucion();
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void btnFinalizarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarPedidoActionPerformed
        String numeroMesa = txtNumeroMesa.getText();
        String responsableInicial = txtResponsableInicial.getText();
        String responsableFinal = txtResponsableFInal.getText();
        boolean estado = true;
        String nombrePlatillo = txtNombrePedido.getText();
        double precioUnitario = Double.parseDouble(txtPrecio.getText());
        float cantidad = Float.parseFloat(txtCantidad.getText());
        String metodoPago = txtMetodoPago.getText();
        double subtotal = Double.parseDouble(txtSubtotal.getText());

        Ingreso nuevoIngreso = new Ingreso(numeroMesa, responsableInicial, responsableFinal, 
                                           estado, nombrePlatillo, precioUnitario, 
                                           cantidad, metodoPago, subtotal);

        Formulario.registroPlatillos.add(nuevoIngreso);

        if (datos != null) {
            datos.mostrar();
        }

        if (form != null && form.getBotonMesa() != null) {
            form.getBotonMesa().setBackground(Color.LIGHT_GRAY);
            form.getBotonMesa().setForeground(Color.BLACK);

        }

        if (form != null) {
            form.dispose();
        }

        JOptionPane.showMessageDialog(this, "Pedido registrado exitosamente");
        this.dispose();
    }//GEN-LAST:event_btnFinalizarPedidoActionPerformed

    private void btnCancelarCobroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarCobroActionPerformed
        int op = JOptionPane.showConfirmDialog(this, "¿Estas seguro de que deseas cancelar el cobro?",
            "Cancelar cobro", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (op == JOptionPane.YES_OPTION){
            this.dispose();
        }
    }//GEN-LAST:event_btnCancelarCobroActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnCancelarCobro;
    private javax.swing.JButton btnFinalizarPedido;
    private javax.swing.JPanel jPanel;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblDevolucion;
    private javax.swing.JLabel lblDineroRecibido;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblInformacionMesa;
    private javax.swing.JLabel lblInformacionPedido;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblNombrePedido;
    private javax.swing.JLabel lblNumeroMesa;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblResponsableFinal;
    private javax.swing.JLabel lblResponsableInicial;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTitulo1;
    private javax.swing.JPanel panelInformacionMesa;
    private javax.swing.JPanel panelTitulo1;
    private javax.swing.JPanel panelnformacionPedido;
    private javax.swing.JRadioButton rdbEsperando;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtDevolucion;
    private javax.swing.JTextField txtDineroRecibido;
    private javax.swing.JTextField txtMetodoPago;
    private javax.swing.JTextField txtNombrePedido;
    private javax.swing.JTextField txtNumeroMesa;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtResponsableFInal;
    private javax.swing.JTextField txtResponsableInicial;
    private javax.swing.JTextField txtSubtotal;
    // End of variables declaration//GEN-END:variables

    public void setForm(Formulario form) {
        this.form = form;
    }

    void setDatos(Datos datos) {
        this.datos = datos;
    }
}
