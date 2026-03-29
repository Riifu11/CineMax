package com.mycompany.cinemax;

public class PaymentOption3 extends javax.swing.JFrame {

    private SeatReservation3 seatReservation3;

    public PaymentOption3(SeatReservation3 seatReservation3) {
        initComponents();
        this.seatReservation3 = seatReservation3;
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblBack = new javax.swing.JLabel();
        rdoG = new javax.swing.JRadioButton();
        rdoP = new javax.swing.JRadioButton();
        lblBuy = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 50, 50));

        buttonGroup1.add(rdoG);
        rdoG.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        rdoG.setForeground(new java.awt.Color(255, 255, 255));
        rdoG.setText("Gcash");
        jPanel1.add(rdoG, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 555, -1, 30));

        buttonGroup1.add(rdoP);
        rdoP.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        rdoP.setForeground(new java.awt.Color(255, 255, 255));
        rdoP.setText("PayPal");
        rdoP.setToolTipText("");
        rdoP.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(rdoP, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 554, -1, 30));

        lblBuy.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBuyMouseClicked(evt);
            }
        });
        jPanel1.add(lblBuy, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 660, 130, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\Name (2).png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 760));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        setVisible(false);
        seatReservation3.setVisible(true);
    }//GEN-LAST:event_lblBackMouseClicked

    private void lblBuyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBuyMouseClicked
        GcashPayment3 gcash = new GcashPayment3(this, seatReservation3);
        PaypalPayment3 paypal = new PaypalPayment3(this, seatReservation3);
        if (rdoG.isSelected()) {
            gcash.setVisible(true);
            setVisible(false);
        } else if (rdoP.isSelected()) {
            paypal.setVisible(true);
            setVisible(false);
        }
    }//GEN-LAST:event_lblBuyMouseClicked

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
            java.util.logging.Logger.getLogger(PaymentOption3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PaymentOption3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PaymentOption3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PaymentOption3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaymentOption3(new SeatReservation3()).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblBuy;
    private javax.swing.JRadioButton rdoG;
    private javax.swing.JRadioButton rdoP;
    // End of variables declaration//GEN-END:variables
}
