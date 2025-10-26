package vistas;

import javax.swing.JOptionPane;

public class Inicio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Inicio.class.getName());

    public Inicio() {
        initComponents();
        this.setLocationRelativeTo(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblBIenvenido = new javax.swing.JLabel();
        mesa2 = new javax.swing.JToggleButton();
        mesa1 = new javax.swing.JToggleButton();
        mesa3 = new javax.swing.JToggleButton();
        mesa4 = new javax.swing.JToggleButton();
        mesa5 = new javax.swing.JToggleButton();
        mesa6 = new javax.swing.JToggleButton();
        mesa7 = new javax.swing.JToggleButton();
        mesa8 = new javax.swing.JToggleButton();
        lblTItulo = new javax.swing.JLabel();
        lblMesa1 = new javax.swing.JLabel();
        lblMesa2 = new javax.swing.JLabel();
        lblMesa3 = new javax.swing.JLabel();
        lblMesa4 = new javax.swing.JLabel();
        lblMesa5 = new javax.swing.JLabel();
        lblMesa6 = new javax.swing.JLabel();
        lblMesa7 = new javax.swing.JLabel();
        lblMesa8 = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        panelDecorativo = new javax.swing.JPanel();
        btnIr = new javax.swing.JButton();
        lblDatos = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblBIenvenido.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        lblBIenvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBIenvenido.setText("BIenvenido,");
        jPanel1.add(lblBIenvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));
        jPanel1.add(mesa2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 150, 100, 80));
        jPanel1.add(mesa1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 100, 80));
        jPanel1.add(mesa3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 150, 100, 80));
        jPanel1.add(mesa4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 150, 100, 80));
        jPanel1.add(mesa5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 300, 100, 80));
        jPanel1.add(mesa6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 300, 100, 80));

        mesa7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa7ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa7, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 300, 100, 80));
        jPanel1.add(mesa8, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 300, 100, 80));

        lblTItulo.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTItulo.setText("Restaurante DJH");
        jPanel1.add(lblTItulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 80, -1, -1));

        lblMesa1.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa1.setText("Mesa 1");
        jPanel1.add(lblMesa1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 130, 70, -1));

        lblMesa2.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa2.setText("Mesa 2");
        jPanel1.add(lblMesa2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 70, -1));

        lblMesa3.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa3.setText("Mesa 3");
        jPanel1.add(lblMesa3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 130, 70, -1));

        lblMesa4.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa4.setText("Mesa 4");
        jPanel1.add(lblMesa4, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 130, 70, -1));

        lblMesa5.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa5.setText("Mesa 5");
        jPanel1.add(lblMesa5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 70, -1));

        lblMesa6.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa6.setText("Mesa 6");
        jPanel1.add(lblMesa6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 280, 70, -1));

        lblMesa7.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa7.setText("Mesa 7");
        jPanel1.add(lblMesa7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 70, -1));

        lblMesa8.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblMesa8.setText("Mesa 8");
        jPanel1.add(lblMesa8, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 280, 70, -1));

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/LogoRedondo1.png"))); // NOI18N
        jPanel1.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, -1, -1));

        panelDecorativo.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout panelDecorativoLayout = new javax.swing.GroupLayout(panelDecorativo);
        panelDecorativo.setLayout(panelDecorativoLayout);
        panelDecorativoLayout.setHorizontalGroup(
            panelDecorativoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        panelDecorativoLayout.setVerticalGroup(
            panelDecorativoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel1.add(panelDecorativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 400, 50));

        btnIr.setBackground(new java.awt.Color(0, 0, 0));
        btnIr.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        btnIr.setForeground(new java.awt.Color(255, 255, 255));
        btnIr.setText("IR");
        jPanel1.add(btnIr, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 40, 90, -1));

        lblDatos.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblDatos.setText("Datos");
        jPanel1.add(lblDatos, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 10, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 668, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mesa7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mesa7ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIr;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBIenvenido;
    private javax.swing.JLabel lblDatos;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMesa1;
    private javax.swing.JLabel lblMesa2;
    private javax.swing.JLabel lblMesa3;
    private javax.swing.JLabel lblMesa4;
    private javax.swing.JLabel lblMesa5;
    private javax.swing.JLabel lblMesa6;
    private javax.swing.JLabel lblMesa7;
    private javax.swing.JLabel lblMesa8;
    private javax.swing.JLabel lblTItulo;
    private javax.swing.JToggleButton mesa1;
    private javax.swing.JToggleButton mesa2;
    private javax.swing.JToggleButton mesa3;
    private javax.swing.JToggleButton mesa4;
    private javax.swing.JToggleButton mesa5;
    private javax.swing.JToggleButton mesa6;
    private javax.swing.JToggleButton mesa7;
    private javax.swing.JToggleButton mesa8;
    private javax.swing.JPanel panelDecorativo;
    // End of variables declaration//GEN-END:variables
}
