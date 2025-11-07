package vistas;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import logica.Ingreso;
import logica.Usuario;

public class Inicio extends javax.swing.JFrame {
    
    private Datos datos;
    private Login login;
    
    static String precioEstatico; //LInea de prueba. Posiblemente sea modificada mas adelante
    static int numeroMesaEstatico;
    
    private Formulario[] formularios = new Formulario[18];  /* Creo un arreglo de la clase
    formulario que equivalen a las 18 ventanas unicas de los 18 botones
    */
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Inicio.class.getName()); 
    
    public Inicio() {
        initComponents();
        this.setLocationRelativeTo(this);
        datos = new Datos();
    }
        
    public void seleccionado(JButton source){
         int indice = Integer.parseInt(source.getText()) - 1;
         /*Esta linea agarra el numero del boton (el texto) y lo convierte en un entero (EL -1 es 
         para usarlo en el arreglo; los arreglos siempre empiezan en 0)*/
         
         numeroMesaEstatico = indice; //Esto es para agarrar el numero de la messa y mostrarlo en Cobro
         
        //Si la ventana para esa mesa no existe, la creamos
        if (formularios[indice] == null) {
            formularios[indice] = new Formulario(); //Aqui se crea
            formularios[indice].setHome(this);
        }

        if (formularios[indice].isVisible()) {
            return;
        }
        
        formularios[indice].setBotonMesa(source);
        
        source.setBackground(Color.RED);
        source.setForeground(Color.WHITE);
        
        // Se muestra el formulario correspondiente
        formularios[indice].setVisible(true);
        
    }
    
    public void mode(JToggleButton source){ //Este metodo cambia entre modo claro y oscuro
        if (source.isSelected()) {
            jPanel1.setBackground(Color.BLACK);
            panelDecorativo.setBackground(Color.WHITE);
            lblBienvenido.setForeground(Color.BLACK);
            lblTitulo.setForeground(Color.WHITE);
            lblTitulo2.setForeground(Color.WHITE);
            lblDatos.setForeground(Color.white);
            btnIr.setBackground(Color.white);
            btnIr.setForeground(Color.BLACK);
            mode.setBackground(Color.white);
            mode.setForeground(Color.BLACK);
            mode.setText("Light");
        }else{
            jPanel1.setBackground(new Color(255,204,102));
            panelDecorativo.setBackground(Color.BLACK);
            lblBienvenido.setForeground(Color.WHITE);
            lblTitulo.setForeground(Color.BLACK);
            lblTitulo2.setForeground(Color.BLACK);
            lblDatos.setForeground(Color.BLACK);
            btnIr.setBackground(Color.BLACK);
            btnIr.setForeground(Color.WHITE);
            mode.setBackground(Color.BLACK);
            mode.setForeground(Color.WHITE);
            mode.setText("Dark");
        }
        
        if (datos != null) {
            datos.mode(source);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblBienvenido = new javax.swing.JLabel();
        lblTitulo2 = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        panelDecorativo = new javax.swing.JPanel();
        btnIr = new javax.swing.JButton();
        lblDatos = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        mode = new javax.swing.JToggleButton();
        mesa1 = new javax.swing.JButton();
        mesa2 = new javax.swing.JButton();
        mesa3 = new javax.swing.JButton();
        mesa4 = new javax.swing.JButton();
        mesa5 = new javax.swing.JButton();
        mesa6 = new javax.swing.JButton();
        mesa7 = new javax.swing.JButton();
        mesa8 = new javax.swing.JButton();
        mesa9 = new javax.swing.JButton();
        mesa10 = new javax.swing.JButton();
        mesa11 = new javax.swing.JButton();
        mesa12 = new javax.swing.JButton();
        mesa13 = new javax.swing.JButton();
        mesa14 = new javax.swing.JButton();
        mesa15 = new javax.swing.JButton();
        mesa16 = new javax.swing.JButton();
        mesa17 = new javax.swing.JButton();
        mesa18 = new javax.swing.JButton();
        btnAñadirPlatillo = new javax.swing.JButton();
        btnFinalizarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Mesas disponibles");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblBienvenido.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("BIenvenido,");
        jPanel1.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        lblTitulo2.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTitulo2.setText("MESAS TOTALES");
        jPanel1.add(lblTitulo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 100, -1, -1));

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/LogoRedondo1.png"))); // NOI18N
        jPanel1.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 10, -1, 50));

        panelDecorativo.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout panelDecorativoLayout = new javax.swing.GroupLayout(panelDecorativo);
        panelDecorativo.setLayout(panelDecorativoLayout);
        panelDecorativoLayout.setHorizontalGroup(
            panelDecorativoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelDecorativoLayout.setVerticalGroup(
            panelDecorativoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(panelDecorativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 400, 50));

        btnIr.setBackground(new java.awt.Color(0, 0, 0));
        btnIr.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        btnIr.setForeground(new java.awt.Color(255, 255, 255));
        btnIr.setText("IR");
        btnIr.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnIr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIrActionPerformed(evt);
            }
        });
        jPanel1.add(btnIr, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 40, 90, -1));

        lblDatos.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        lblDatos.setText("Datos");
        jPanel1.add(lblDatos, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 10, -1, -1));

        lblTitulo.setFont(new java.awt.Font("Liberation Sans", 1, 36)); // NOI18N
        lblTitulo.setText("Restaurante DJH");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 12, -1, 50));

        mode.setBackground(new java.awt.Color(0, 0, 0));
        mode.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        mode.setForeground(new java.awt.Color(255, 255, 255));
        mode.setText("Dark");
        mode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modeActionPerformed(evt);
            }
        });
        jPanel1.add(mode, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 80, 70, -1));

        mesa1.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa1.setText("1");
        mesa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa1ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 100, 80));

        mesa2.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa2.setText("2");
        mesa2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa2ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 150, 100, 80));

        mesa3.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa3.setText("3");
        mesa3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa3ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 150, 100, 80));

        mesa4.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa4.setText("4");
        mesa4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa4ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 150, 100, 80));

        mesa5.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa5.setText("5");
        mesa5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa5ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa5, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 150, 100, 80));

        mesa6.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa6.setText("6");
        mesa6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa6ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa6, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 150, 100, 80));

        mesa7.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa7.setText("7");
        mesa7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa7ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, 100, 80));

        mesa8.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa8.setText("8");
        mesa8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa8ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa8, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 280, 100, 80));

        mesa9.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa9.setText("9");
        mesa9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa9ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa9, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, 100, 80));

        mesa10.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa10.setText("10");
        mesa10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa10ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa10, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 280, 100, 80));

        mesa11.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa11.setText("11");
        mesa11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa11ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa11, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 280, 100, 80));

        mesa12.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa12.setText("12");
        mesa12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa12ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa12, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 280, 100, 80));

        mesa13.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa13.setText("13");
        mesa13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa13ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa13, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 410, 100, 80));

        mesa14.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa14.setText("14");
        mesa14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa14ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa14, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 410, 100, 80));

        mesa15.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa15.setText("15");
        mesa15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa15ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa15, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 410, 100, 80));

        mesa16.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa16.setText("16");
        mesa16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa16ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa16, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 410, 100, 80));

        mesa17.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa17.setText("17");
        mesa17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa17ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa17, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 410, 100, 80));

        mesa18.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        mesa18.setText("18");
        mesa18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mesa18ActionPerformed(evt);
            }
        });
        jPanel1.add(mesa18, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 410, 100, 80));

        btnAñadirPlatillo.setBackground(new java.awt.Color(0, 0, 0));
        btnAñadirPlatillo.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnAñadirPlatillo.setForeground(new java.awt.Color(255, 255, 255));
        btnAñadirPlatillo.setText("Añadir Platillo");
        btnAñadirPlatillo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAñadirPlatilloActionPerformed(evt);
            }
        });
        jPanel1.add(btnAñadirPlatillo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 70, -1, 30));

        btnFinalizarSesion.setBackground(new java.awt.Color(0, 0, 0));
        btnFinalizarSesion.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnFinalizarSesion.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalizarSesion.setText("Finalizar sesion");
        btnFinalizarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarSesionActionPerformed(evt);
            }
        });
        jPanel1.add(btnFinalizarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 995, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 543, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void modeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modeActionPerformed
        mode((JToggleButton) evt.getSource());
    }//GEN-LAST:event_modeActionPerformed

    private void mesa6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa6ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa6ActionPerformed

    private void mesa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa1ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa1ActionPerformed

    private void mesa2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa2ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa2ActionPerformed

    private void mesa3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa3ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa3ActionPerformed

    private void mesa4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa4ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa4ActionPerformed

    private void mesa5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa5ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa5ActionPerformed

    private void mesa7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa7ActionPerformed
       seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa7ActionPerformed

    private void mesa8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa8ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa8ActionPerformed

    private void mesa9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa9ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa9ActionPerformed

    private void mesa10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa10ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa10ActionPerformed

    private void mesa11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa11ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa11ActionPerformed

    private void mesa12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa12ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa12ActionPerformed

    private void mesa13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa13ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa13ActionPerformed

    private void mesa14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa14ActionPerformed
       seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa14ActionPerformed

    private void mesa15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa15ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa15ActionPerformed

    private void mesa16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa16ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa16ActionPerformed

    private void mesa17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa17ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa17ActionPerformed

    private void mesa18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mesa18ActionPerformed
        seleccionado((JButton) evt.getSource());
    }//GEN-LAST:event_mesa18ActionPerformed

    private void btnIrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIrActionPerformed
        datos.setVisible(true);
        datos.setInicio(this);
        this.setVisible(false);
        datos.mode(mode); //Pasarle la referencia del mode a datos
    }//GEN-LAST:event_btnIrActionPerformed

    private void btnAñadirPlatilloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAñadirPlatilloActionPerformed
        String nombrePlatillo = JOptionPane.showInputDialog(this, "Ingrese el nombre del platillo", "Añadir platillo", JOptionPane.INFORMATION_MESSAGE);

        if (nombrePlatillo == null || nombrePlatillo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debes ingresar un nombre valido");
            return;
        }else{
            Formulario.modeloNombre.addElement(nombrePlatillo);
            
        }
        
        String precioString = JOptionPane.showInputDialog(this, "Ingrese el valor del platillo", "Precio del platillo", JOptionPane.INFORMATION_MESSAGE);
        
        if (precioString == null || precioString.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debes ingresar una cantidad valida");
        }else{
            precioEstatico = precioString;
            JOptionPane.showMessageDialog(this, "Platillo agregado con exito");
            
        }
    }//GEN-LAST:event_btnAñadirPlatilloActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened

        if(Registro.usuarioActual == null){
            JOptionPane.showMessageDialog(this, "Por favor inicia sesion para que el programa funcione correctamente");
            return;
        }
        
    }//GEN-LAST:event_formWindowOpened

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        lblBienvenido.setText("Bienvenido, " + Registro.usuarioActual.getNombre());  //
    }//GEN-LAST:event_formWindowActivated

    private void btnFinalizarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarSesionActionPerformed
        if (Registro.usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "No tienes una cuenta, reinicia el programa");
        }else{
            login.setVisible(true);
            login.setInicio(this);
            this.setVisible(false);
        }
    }//GEN-LAST:event_btnFinalizarSesionActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAñadirPlatillo;
    private javax.swing.JButton btnFinalizarSesion;
    private javax.swing.JButton btnIr;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblDatos;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo2;
    private javax.swing.JButton mesa1;
    private javax.swing.JButton mesa10;
    private javax.swing.JButton mesa11;
    private javax.swing.JButton mesa12;
    private javax.swing.JButton mesa13;
    private javax.swing.JButton mesa14;
    private javax.swing.JButton mesa15;
    private javax.swing.JButton mesa16;
    private javax.swing.JButton mesa17;
    private javax.swing.JButton mesa18;
    private javax.swing.JButton mesa2;
    private javax.swing.JButton mesa3;
    private javax.swing.JButton mesa4;
    private javax.swing.JButton mesa5;
    private javax.swing.JButton mesa6;
    private javax.swing.JButton mesa7;
    private javax.swing.JButton mesa8;
    private javax.swing.JButton mesa9;
    private javax.swing.JToggleButton mode;
    private javax.swing.JPanel panelDecorativo;
    // End of variables declaration//GEN-END:variables

    public void setFormularios(Formulario[] formularios) {
        this.formularios = formularios;
    }

    public void setDatos(Datos datos) {
        this.datos = datos;
    }

    public void setLogin(Login login) {
        this.login = login;
    }    

}
