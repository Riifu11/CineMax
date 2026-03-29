package com.mycompany.cinemax;

import static com.mycompany.cinemax.PaypalPayment.password;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

public class PaypalPayment3 extends javax.swing.JFrame {

    private PaymentOption3 option3;
    private SeatReservation3 seatReservation3;
    public static String password;

    public PaypalPayment3(PaymentOption3 option3, SeatReservation3 seatReservation3) {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);

        this.option3 = option3;
        txtEmail.setText(profile.email);
        this.seatReservation3 = seatReservation3;

        seatCount();

        txtTitle.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtSeatCount.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtAmount.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtEmail.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtPass.setBackground(new java.awt.Color(0, 0, 0, 1));

        txtPass.setText(password);

    }

    private void seatCount() {
        String title = "Puss in Boots: The Last Wish";
        int seatCount = seatReservation3.getSeatCount();

        txtTitle.setText(title);
        txtSeatCount.setText(String.valueOf(seatCount));
        setPrice(seatCount);
    }

    public void setPrice(int quantity) {
        try {
            DecimalFormat df = new DecimalFormat("00.00");
            double price = 320.00;
            price = price * quantity;
            txtAmount.setText(df.format(price));
        } catch (Exception e) {
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtPass = new javax.swing.JPasswordField();
        txtSeatCount = new javax.swing.JTextField();
        lblBack = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblConfirm = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        txtAmount = new javax.swing.JTextField();
        ckbShow = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtPass.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtPass.setForeground(new java.awt.Color(255, 255, 255));
        txtPass.setBorder(null);
        jPanel1.add(txtPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 470, 190, 30));

        txtSeatCount.setEditable(false);
        txtSeatCount.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtSeatCount.setForeground(new java.awt.Color(255, 255, 255));
        txtSeatCount.setBorder(null);
        jPanel1.add(txtSeatCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 190, 40));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 606, 120, 40));

        txtEmail.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(255, 255, 255));
        txtEmail.setBorder(null);
        jPanel1.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 410, 190, 30));

        lblConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblConfirmMouseClicked(evt);
            }
        });
        jPanel1.add(lblConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 606, 110, 40));

        txtTitle.setEditable(false);
        txtTitle.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtTitle.setForeground(new java.awt.Color(255, 255, 255));
        txtTitle.setBorder(null);
        jPanel1.add(txtTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 190, 30));

        txtAmount.setEditable(false);
        txtAmount.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAmount.setForeground(new java.awt.Color(255, 255, 255));
        txtAmount.setBorder(null);
        jPanel1.add(txtAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 340, 190, 30));

        ckbShow.setBackground(new java.awt.Color(0, 0, 102));
        ckbShow.setFont(new java.awt.Font("Segoe UI Variable", 1, 12)); // NOI18N
        ckbShow.setForeground(new java.awt.Color(255, 255, 255));
        ckbShow.setText("Show Password");
        ckbShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckbShowActionPerformed(evt);
            }
        });
        jPanel1.add(ckbShow, new org.netbeans.lib.awtextra.AbsoluteConstraints(285, 540, 110, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\PaypalPayment.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 760));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        option3.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_lblBackMouseClicked

    private void lblConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConfirmMouseClicked
        if (!txtEmail.getText().contains("@gmail.com")) {

            JOptionPane.showMessageDialog(this, "Email is Incorrect"
                    + "\nPlaese put a Correct Email");

        } else {
            ConfirmPaypal3 confirm = new ConfirmPaypal3(seatReservation3,
                    new MovieSelection(
                            new Joker(new SeatReservation1()),
                            new Alien(new SeatReservation2()),
                            new Puss(seatReservation3)), this);
            confirm.setVisible(true);
            setVisible(false);
        }
    }//GEN-LAST:event_lblConfirmMouseClicked

    private void ckbShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckbShowActionPerformed
        if (ckbShow.isSelected()) {
            txtPass.setEchoChar((char) 0);
        } else {
            txtPass.setEchoChar('*');

        }
    }//GEN-LAST:event_ckbShowActionPerformed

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
            java.util.logging.Logger.getLogger(PaypalPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PaypalPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PaypalPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PaypalPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaypalPayment3(new PaymentOption3(
                        new SeatReservation3()), new SeatReservation3())
                        .setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox ckbShow;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtSeatCount;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
