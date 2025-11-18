package vistas;

import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import javax.swing.table.DefaultTableModel;
import logica.Ingreso;


public class Datos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Datos.class.getName());
    
    private Inicio inicio;
    
    // Esta variable la voy a usar para guardar la posicion de registro que se esta editando
    private int posicionEditando = -1;
    
    //Instancia de la clase DFM para poder utilizar la clase de la tabla y pasarle datos
    DefaultTableModel modelo = new DefaultTableModel(); 
    
    public Datos() {
        initComponents();
        this.setLocationRelativeTo(this);
        
       String[] encabezados = {"Nº mesa", "Responsable_Ini", "Responsable_Fin", "Estado",
                                "Platilo", "Precio", "Cantidad", "MetodoPago", "Subtotal"};
       
       modelo.setColumnIdentifiers(encabezados);
       tblDatos.setModel(modelo);
       
       btnActualizar.setEnabled(false);
    }
    
    public void mode(JToggleButton source){
        if(source.isSelected()){
            jPanel1.setBackground(Color.BLACK);
            lblTitulo.setForeground(Color.WHITE);
            btnBuscar.setBackground(Color.WHITE);
            btnBuscar.setForeground(Color.BLACK);
            btnEditar.setBackground(Color.WHITE);
            btnEditar.setForeground(Color.BLACK);
            btnActualizar.setBackground(Color.WHITE);
            btnActualizar.setForeground(Color.BLACK);
            btnEliminar.setBackground(Color.WHITE);
            btnEliminar.setForeground(Color.BLACK);
            tblDatos.setBackground(Color.BLACK);
            tblDatos.setForeground(Color.WHITE);
        }else{
            jPanel1.setBackground(new Color(255,204,102));
            lblTitulo.setForeground(Color.BLACK);
            btnBuscar.setBackground(Color.BLACK);
            btnBuscar.setForeground(Color.WHITE);
            btnEditar.setBackground(Color.BLACK);
            btnEditar.setForeground(Color.WHITE);
            btnActualizar.setBackground(Color.BLACK);
            btnActualizar.setForeground(Color.WHITE);
            btnEliminar.setBackground(Color.BLACK);
            btnEliminar.setForeground(Color.WHITE);
            tblDatos.setBackground(Color.WHITE);
            tblDatos.setForeground(Color.BLACK);
        }
        
    }
    
    public int buscar(String platillo){
        for (int i = 0; i < Formulario.registroPlatillos.size(); i++) {
            if (platillo.equals(Formulario.registroPlatillos.get(i).getNombrePlatillo())) {
                return i;
            }
        }
        
        return -1;
    }
    
    public void mostrar(){//mostrar la info guardad en la tabla 
        
        
        if(Formulario.registroPlatillos != null){
        
            modelo.setRowCount(0);//esto evita que se vuelvan a poner datos que ya estan en la tabla, limpia la tabla

            for (int i = 0; i < Formulario.registroPlatillos.size(); i++) { //El arraylist utiliza un .size
                Ingreso ingreso = Formulario.registroPlatillos.get(i);
                String textoEstado = "";
                
                if (ingreso.isEstado()) {
                        textoEstado = "Pagada";   // si es true
                }else{
                        textoEstado = "Pendiente"; // si es false
               }

                modelo.addRow(new Object[]{
                    ingreso.getNumeroMesa(),
                    ingreso.getResponsableInicial(),
                    ingreso.getResponsableFinal(),
                    textoEstado,
                    ingreso.getNombrePlatillo(),
                    ingreso.getPrecioUnitario(),
                    ingreso.getCantidad(),
                    ingreso.getMetodoPago(),
                    ingreso.getSubtotal()
            });
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        btnEliminar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowFocusListener(new java.awt.event.WindowFocusListener() {
            public void windowGainedFocus(java.awt.event.WindowEvent evt) {
                formWindowGainedFocus(evt);
            }
            public void windowLostFocus(java.awt.event.WindowEvent evt) {
            }
        });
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

        lblTitulo.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTitulo.setText("BASE DE DATOS");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 30, -1, -1));

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblDatos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 93, 1170, 430));

        btnEliminar.setBackground(new java.awt.Color(0, 0, 0));
        btnEliminar.setFont(new java.awt.Font("Noto Sans", 1, 24)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 560, -1, -1));

        btnEditar.setBackground(new java.awt.Color(0, 0, 0));
        btnEditar.setFont(new java.awt.Font("Noto Sans", 1, 24)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("EDITAR");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 560, -1, -1));

        btnActualizar.setBackground(new java.awt.Color(0, 0, 0));
        btnActualizar.setFont(new java.awt.Font("Noto Sans", 1, 24)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 560, -1, -1));

        btnBuscar.setBackground(new java.awt.Color(0, 0, 0));
        btnBuscar.setFont(new java.awt.Font("Noto Sans", 1, 24)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 560, -1, -1));

        btnRefrescar.setBackground(new java.awt.Color(102, 102, 102));
        btnRefrescar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnRefrescar.setForeground(new java.awt.Color(255, 255, 255));
        btnRefrescar.setText("Refrescar tabla");
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });
        jPanel1.add(btnRefrescar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, -1, -1));

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/LogoRedondo1.png"))); // NOI18N
        jPanel1.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 20, -1, -1));

        btnRegresar.setBackground(new java.awt.Color(102, 102, 102));
        btnRegresar.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        jPanel1.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1227, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 630, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        mostrar();
        posicionEditando = -1;
        btnActualizar.setEnabled(false);
        JOptionPane.showConfirmDialog(this, "La tabla se ha actualizado correctamente");
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        if(posicionEditando == -1) {
            JOptionPane.showMessageDialog(this, "Primero debe seleccionar y editar un registro", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            //Obtener la fila seleccioanda
            int filaSeleccionada = tblDatos.getSelectedRow();
            
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una fila para actualizar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String numeroMesa = tblDatos.getValueAt(filaSeleccionada, 0).toString();
            String responsableIni = tblDatos.getValueAt(filaSeleccionada, 1).toString();
            String responsableFin = tblDatos.getValueAt(filaSeleccionada, 2).toString();
            String estadoTexto = tblDatos.getValueAt(filaSeleccionada, 3).toString();
            String platillo = tblDatos.getValueAt(filaSeleccionada, 4).toString();
            double precio = Double.parseDouble(tblDatos.getValueAt(filaSeleccionada, 5).toString());
            float cantidad = Float.parseFloat(tblDatos.getValueAt(filaSeleccionada, 6).toString());
            String metodoPago = tblDatos.getValueAt(filaSeleccionada, 7).toString();
            double subtotal = Double.parseDouble(tblDatos.getValueAt(filaSeleccionada, 8).toString());
            
            boolean estado = estadoTexto.equals("Pagada");
            
            //Actualizar objeto del arraylisy
            Ingreso ingresoActualizado = Formulario.registroPlatillos.get(posicionEditando);
            ingresoActualizado.setNumeroMesa(numeroMesa);
            ingresoActualizado.setResponsableInicial(responsableIni);
            ingresoActualizado.setResponsableFinal(responsableFin);
            ingresoActualizado.setEstado(estado);
            ingresoActualizado.setNombrePlatillo(platillo);
            ingresoActualizado.setPrecioUnitario(precio);
            ingresoActualizado.setCantidad(cantidad);
            ingresoActualizado.setMetodoPago(metodoPago);
            ingresoActualizado.setSubtotal(subtotal);
            
            //reemplazamos
            Formulario.registroPlatillos.set(posicionEditando, ingresoActualizado);
            
            JOptionPane.showMessageDialog(this, "Registro actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            //refrescar tabla
            mostrar();
            
            //deshabilitamos y aqui se resetea la posicion
            btnActualizar.setEnabled(false);
            posicionEditando = -1;
            
             } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error en el formato de los números. Verifique los datos.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        
            
            
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated

    }//GEN-LAST:event_formWindowActivated

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String platillo = JOptionPane.showInputDialog(this, "Ingrese el nombre del platillo", "Buscar pedido", JOptionPane.INFORMATION_MESSAGE);
        
        if (platillo == null || platillo.trim().isEmpty()) {
            return;
        }
        
        int pos = buscar(platillo);
        
        if (pos != -1) {
            Ingreso ingreso = Formulario.registroPlatillos.get(pos);
            String textoEstado = "";
                    
            if (ingreso.isEstado()) {
                textoEstado = "Pagada";
            } else {
                textoEstado = "Pendiente";
            }
            
            modelo.setRowCount(0);
            modelo.addRow(new Object[]{
                ingreso.getNumeroMesa(),
                ingreso.getResponsableInicial(),
                ingreso.getResponsableFinal(),
                textoEstado,
                ingreso.getNombrePlatillo(),
                ingreso.getPrecioUnitario(),
                ingreso.getCantidad(),
                ingreso.getMetodoPago(),
                ingreso.getSubtotal()
            });
        } else {
            JOptionPane.showMessageDialog(this, "No se encontraron datos en la búsqueda", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
                          
        }
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void formWindowGainedFocus(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowGainedFocus
        
    }//GEN-LAST:event_formWindowGainedFocus

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        inicio.setVisible(true);
        inicio.setDatos(this);
        this.setVisible(false);
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        mostrar();
    }//GEN-LAST:event_formWindowOpened

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int filaSeleccionada = tblDatos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila para editar", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // obtener nombre del platillo
        String platilloSeleccionado = tblDatos.getValueAt(filaSeleccionada, 4).toString();
        posicionEditando = buscar(platilloSeleccionado);
        
        if (posicionEditando == -1) {
            JOptionPane.showMessageDialog(this, "Error al identificar el registro", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Habilitar el botón ACTUALIZAR
        btnActualizar.setEnabled(true);
        
        JOptionPane.showMessageDialog(this, 
            "Ahora puede editar los campos de la tabla.\nCuando termine, presione ACTUALIZAR para guardar los cambios.", 
            "Modo Edición", 
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int filaSeleccionada = tblDatos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String platilloSeleccionado = tblDatos.getValueAt(filaSeleccionada, 4).toString();
        
        // la eliminamos
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar el registro del platillo: " + platilloSeleccionado + "?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            // buscamos la posicion
            int pos = buscar(platilloSeleccionado);
            
            if (pos != -1) {
                // Eliminamos del arraylisyt
                Formulario.registroPlatillos.remove(pos);
                
                JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                // Refrescar la tabla
                mostrar();
                
               
                btnActualizar.setEnabled(false);
                posicionEditando = -1;
            } else {
                JOptionPane.showMessageDialog(this, "Error al encontrar el registro", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }                                         

    }//GEN-LAST:event_btnEliminarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblDatos;
    // End of variables declaration//GEN-END:variables

    public void setInicio(Inicio inicio) {
        this.inicio = inicio;
    }
}
