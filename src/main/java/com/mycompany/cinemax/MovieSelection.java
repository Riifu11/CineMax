package com.mycompany.cinemax;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;

public class MovieSelection extends javax.swing.JFrame {

    private Alien alien;
    private Joker joker;
    private Puss puss;
    MovieSelection ms;
    login log;
    private String result = "";

    public MovieSelection(Joker joker,
            Alien alien, Puss puss) {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        this.alien = alien;
        this.joker = joker;
        this.puss = puss;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblProfile = new javax.swing.JLabel();
        lblAlien = new javax.swing.JLabel();
        lblPuss = new javax.swing.JLabel();
        lblJoker = new javax.swing.JLabel();
        btnDay1 = new javax.swing.JToggleButton();
        btnDay2 = new javax.swing.JToggleButton();
        btnDay3 = new javax.swing.JToggleButton();
        btnDay4 = new javax.swing.JToggleButton();
        btnDay5 = new javax.swing.JToggleButton();
        btnDay6 = new javax.swing.JToggleButton();
        btnDay7 = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProfile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblProfileMouseClicked(evt);
            }
        });
        jPanel1.add(lblProfile, new org.netbeans.lib.awtextra.AbsoluteConstraints(357, 10, 40, 50));

        lblAlien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAlienMouseClicked(evt);
            }
        });
        jPanel1.add(lblAlien, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, 100, 190));

        lblPuss.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPussMouseClicked(evt);
            }
        });
        jPanel1.add(lblPuss, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 100, 190));

        lblJoker.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblJokerMouseClicked(evt);
            }
        });
        jPanel1.add(lblJoker, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, 100, 190));

        btnDay1.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay1);
        btnDay1.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay1.setForeground(new java.awt.Color(0, 0, 0));
        btnDay1.setText("Dec 11 MON");
        jPanel1.add(btnDay1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        btnDay2.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay2);
        btnDay2.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay2.setForeground(new java.awt.Color(0, 0, 0));
        btnDay2.setText("Dec 12 TUE");
        jPanel1.add(btnDay2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, -1, -1));

        btnDay3.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay3);
        btnDay3.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay3.setForeground(new java.awt.Color(0, 0, 0));
        btnDay3.setText("Dec 13 WED");
        jPanel1.add(btnDay3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 80, -1, -1));

        btnDay4.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay4);
        btnDay4.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay4.setForeground(new java.awt.Color(0, 0, 0));
        btnDay4.setText("Dec 14 THU");
        jPanel1.add(btnDay4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 80, -1, -1));

        btnDay5.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay5);
        btnDay5.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay5.setForeground(new java.awt.Color(0, 0, 0));
        btnDay5.setText("Dec 15 FRI");
        jPanel1.add(btnDay5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, -1, -1));

        btnDay6.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay6);
        btnDay6.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay6.setForeground(new java.awt.Color(0, 0, 0));
        btnDay6.setText("Dec 17 SAT");
        jPanel1.add(btnDay6, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, -1, -1));

        btnDay7.setBackground(new java.awt.Color(255, 153, 0));
        buttonGroup1.add(btnDay7);
        btnDay7.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        btnDay7.setForeground(new java.awt.Color(0, 0, 0));
        btnDay7.setText("Dec 18 SUN");
        btnDay7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(btnDay7, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 120, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\movieSelection.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 760));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblJokerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblJokerMouseClicked
        String dateTime = datePick();
        ConfirmationFrame.dateTime = dateTime;
        ConfirmPaypal.dateTime = dateTime;
        if (!"".equals(result)) {
            joker.datespick.setText(result);
            setVisible(false);
            joker.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Please select"
                    + " date.");
        }

    }//GEN-LAST:event_lblJokerMouseClicked

    private void lblAlienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAlienMouseClicked
          String dateTime = datePick();
        ConfirmationFrame2.dateTime = dateTime;
        ConfirmPaypal2.dateTime = dateTime;
        if (!"".equals(result)) {
            alien.datespick.setText(result);
            setVisible(false);
            alien.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Please select"
                    + " date.");
        }

    }//GEN-LAST:event_lblAlienMouseClicked

    private void lblPussMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPussMouseClicked
          String dateTime = datePick();
        ConfirmationFrame3.dateTime = dateTime;
        ConfirmPaypal3.dateTime = dateTime;
        if (!"".equals(result)) {
            puss.datespick.setText(result);
            setVisible(false);
            puss.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Please select"
                    + " date.");
        }

    }//GEN-LAST:event_lblPussMouseClicked

    private void lblProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProfileMouseClicked
        profile profileWindow = new profile(ms); 
        profileWindow.setVisible(true); 
        this.setVisible(false);
    }//GEN-LAST:event_lblProfileMouseClicked

      public String datePick() {
        if (btnDay1.isSelected()) {
            result = btnDay1.getText();
        }
        if (btnDay2.isSelected()) {
            result = btnDay2.getText();
        }
        if (btnDay3.isSelected()) {
            result = btnDay3.getText();
        }
        if (btnDay4.isSelected()) {
            result = btnDay4.getText();
        }
        if (btnDay5.isSelected()) {
            result = btnDay5.getText();
        }
        if (btnDay6.isSelected()) {
            result = btnDay6.getText();
        }
        if (btnDay7.isSelected()) {
            result = btnDay7.getText();
        }
        return result;
    }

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MovieSelection.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MovieSelection.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MovieSelection.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MovieSelection.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MovieSelection(
                        new Joker(new SeatReservation1()),
                        new Alien(new SeatReservation2()),
                        new Puss(new SeatReservation3())).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnDay1;
    private javax.swing.JToggleButton btnDay2;
    private javax.swing.JToggleButton btnDay3;
    private javax.swing.JToggleButton btnDay4;
    private javax.swing.JToggleButton btnDay5;
    private javax.swing.JToggleButton btnDay6;
    private javax.swing.JToggleButton btnDay7;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblAlien;
    private javax.swing.JLabel lblJoker;
    private javax.swing.JLabel lblProfile;
    private javax.swing.JLabel lblPuss;
    // End of variables declaration//GEN-END:variables
}
