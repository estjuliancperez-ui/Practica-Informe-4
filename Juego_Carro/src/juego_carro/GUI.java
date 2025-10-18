package juego_carro;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 *
 * @author USUARIO
 */

public class GUI extends javax.swing.JFrame implements ActionListener {
    
    private String selectedBet; // Para guardar la apuesta seleccionada
     private boolean isPaused = false; // Para rastrear si la carrera está pausada
     private Timer checkFinish; // Declarar el Timer como campo para accederlo
     private double betAmount = 0; // Monto apostado
     
    /**
     * Creates new form GUI
     */
    public GUI() {
        initComponents();
        
        // Deshabilitar jButton1, jButton2 y jButton3 inicialmente
        jButton1.setEnabled(false);
        jButton2.setEnabled(false);
        jButton3.setEnabled(false);
        
        // Guardar la apuesta inicial y actualizar el label
        selectedBet = (String) jComboBox1.getSelectedItem();
        updateLabel();
        
        // Listener para jComboBox1: Actualizar apuesta al cambiar selección
        jComboBox1.addActionListener(e -> {
            selectedBet = (String) jComboBox1.getSelectedItem();
            updateLabel();
            checkStartButton(); // Chequear si habilitar jButton1
        });
        
        // Listener para jTextField1: Actualizar monto al cambiar
        jTextField1.addActionListener(e -> {
            try {
                betAmount = Double.parseDouble(jTextField1.getText());
                updateLabel();
                checkStartButton(); // Chequear si habilitar jButton1
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingresa un monto válido (número).", "Error", JOptionPane.ERROR_MESSAGE);
                jTextField1.setText("");
                betAmount = 0;
                updateLabel();
                checkStartButton(); // Deshabilitar jButton1
            }
        });
        
        // Listener para jSlider1: Ajustar velocidad del timer en el panel
        jSlider1.addChangeListener(e -> jPanel1.setTimerDelay(jSlider1.getValue()));
        
        // Listener para jButton1: Iniciar la carrera
        jButton1.addActionListener(e -> {
            jPanel1.startRace();
            jButton1.setEnabled(false); // Deshabilitar botón después de iniciar
            jButton2.setEnabled(false); // Deshabilitar reinicio durante la partida
            jComboBox1.setEnabled(false); // Deshabilitar cambio de apuesta durante la partida
            jTextField1.setEnabled(false); // Deshabilitar cambio de monto durante la partida
            jButton3.setEnabled(true); // Habilitar pausa durante la partida
            checkFinish.start(); // Reiniciar el Timer para chequear el fin de la carrera
        });
        
        // Listener para jButton2: Reiniciar el juego
        jButton2.addActionListener(e -> {
            jPanel1.reset(); // Reinicializar el panel
            jButton1.setEnabled(betAmount > 0); // Habilitar solo si hay monto
            jComboBox1.setEnabled(true); // Habilitar cambio de apuesta al reiniciar
            jTextField1.setEnabled(true); // Habilitar cambio de monto al reiniciar
            selectedBet = (String) jComboBox1.getSelectedItem(); // Actualizar apuesta
            updateLabel(); // Resetear label a apuesta
            isPaused = false; // Reiniciar estado de pausa
            jButton3.setText("Detener / Despausar"); // Resetear texto del botón de pausa
            jButton3.setEnabled(false); // Deshabilitar pausa al reiniciar
        });
        
        // Listener para jButton3: Pausar/Despausar la carrera
        jButton3.addActionListener(e -> {
            if (isPaused) {
                jPanel1.resumeRace(); // Método para reanudar (agregado en JPanel)
                jButton3.setText("Detener / Despausar");
            } else {
                jPanel1.pauseRace(); // Método para pausar (agregado en JPanel)
                jButton3.setText("Despausar");
            }
            isPaused = !isPaused;
        });
        
        // Timer para chequear si la carrera terminó y mostrar resultados
        checkFinish = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jPanel1.isRaceFinished()) {
                    ((Timer) e.getSource()).stop();
                    showResults();
                }
            }
        });
    }
    
    // Método para chequear si habilitar jButton1
    private void checkStartButton() {
        jButton1.setEnabled(betAmount > 0);
    }
    
    // Método para actualizar el label con apuesta y monto
    private void updateLabel() {
        jLabel1.setText("Apostando " + betAmount + " $ Por El " + selectedBet);
    }
    
    // Método para mostrar resultados en un JOptionPane (solo tabla) y actualizar el label
    private void showResults() {
        List<String[]> results = jPanel1.getResults();
        
        // Crear datos para la tabla
        Object[][] data = new Object[10][2];
        for (int i = 0; i < results.size(); i++) {
            data[i] = results.get(i);
        }
        
        // Crear JTable con resultados
        JTable table = new JTable(data, new String[]{"Vehículo", "Tiempo"});
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Verificar apuesta (convertir "Auto X" a "Carro X" para coincidir con winner)
        String winner = results.get(0)[0]; // Primer lugar
        String selectedCar = selectedBet.replace("Auto", "Carro"); // Convertir para comparación
        String message;
        if (selectedCar.equals(winner)) {
            double winnings = betAmount * 2; // Ejemplo: duplicar la apuesta si gana
            message = "¡Ganaste! El " + winner + " quedo primero. Ganaste " + winnings + " $.";
        } else {
            message = "El ganador fue el " + winner + ". // Pierdes " + betAmount + " $.";
        }
        
        // Actualizar el label con el resultado
        jLabel1.setText(message);
        
        // Mostrar JOptionPane solo con la tabla
        JOptionPane.showMessageDialog(this, scrollPane, "Resultados de la Carrera", JOptionPane.INFORMATION_MESSAGE);
        
        // Habilitar reinicio después de mostrar resultados
        jButton2.setEnabled(true);
        jButton3.setEnabled(false); // Deshabilitar pausa después de terminar
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new juego_carro.JPanel();
        jButton1 = new javax.swing.JButton();
        jSlider1 = new javax.swing.JSlider();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1005, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Times New Roman", 3, 36)); // NOI18N
        jButton1.setText("Inicar Juego");
        jButton1.setToolTipText("Haz clic para iniciar");
        jButton1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jButton1.addActionListener(this);

        jSlider1.setBackground(new java.awt.Color(51, 255, 0));
        jSlider1.setMaximum(200);
        jSlider1.setMinimum(10);
        jSlider1.setPaintLabels(true);
        jSlider1.setPaintTicks(true);
        jSlider1.setSnapToTicks(true);
        jSlider1.setToolTipText("");
        jSlider1.setValue(200);
        jSlider1.setInverted(true);

        jComboBox1.setBackground(new java.awt.Color(204, 255, 255));
        jComboBox1.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Auto 1", "Auto 2", "Auto 3", "Auto 4", "Auto 5", "Auto 6", "Auto 7", "Auto 8", "Auto 9", "Auto 10", " " }));
        jComboBox1.setToolTipText("Selecciona el auto para apostar");
        jComboBox1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jComboBox1.setKeySelectionManager(null);
        jComboBox1.addActionListener(this);

        jButton2.setBackground(new java.awt.Color(255, 255, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 3, 24)); // NOI18N
        jButton2.setText("Jugar de Nuevo");

        jButton3.setBackground(new java.awt.Color(255, 0, 0));
        jButton3.setFont(new java.awt.Font("Times New Roman", 3, 24)); // NOI18N
        jButton3.setText("Detener / Despausar");
        jButton3.addActionListener(this);

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jTextField1.setBackground(new java.awt.Color(242, 242, 242));
        jTextField1.setFont(new java.awt.Font("Times New Roman", 3, 24)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setToolTipText("");
        jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 4));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSlider1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox1, 0, 328, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 110, Short.MAX_VALUE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jSlider1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27))
        );

        jComboBox1.getAccessibleContext().setAccessibleName("Lista de apuestas");

        pack();
    }

    // Code for dispatching events from components to event handlers.

    public void actionPerformed(java.awt.event.ActionEvent evt) {
        if (evt.getSource() == jComboBox1) {
            GUI.this.jComboBox1ActionPerformed(evt);
        }
        else if (evt.getSource() == jButton1) {
            GUI.this.jButton1ActionPerformed(evt);
        }
        else if (evt.getSource() == jButton3) {
            GUI.this.jButton3ActionPerformed(evt);
        }
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new GUI().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    javax.swing.JButton jButton1;
    javax.swing.JButton jButton2;
    javax.swing.JButton jButton3;
    javax.swing.JComboBox<String> jComboBox1;
    javax.swing.JLabel jLabel1;
    juego_carro.JPanel jPanel1;
    javax.swing.JSlider jSlider1;
    javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
