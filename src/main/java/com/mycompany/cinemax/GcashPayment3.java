package com.mycompany.cinemax;

import static com.mycompany.cinemax.GcashPayment2.password;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

public class GcashPayment3 extends javax.swing.JFrame {

    private PaymentOption3 option3;
    private SeatReservation3 seatReservation3;
    public static String password;

    public GcashPayment3(PaymentOption3 option3, SeatReservation3 seatReservation3) {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);

        this.option3 = option3;
        this.seatReservation3 = seatReservation3;

        seatCount();

        txtTitle.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtSeatCount.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtAmount.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtPhoneNum.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtPass.setBackground(new java.awt.Color(0, 0, 0, 1));

        txtPass.setText(password);

    }

    private void seatCount() {
        String title = "Puss In Boots: The Last Wish";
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
        txtTitle = new javax.swing.JTextField();
        txtSeatCount = new javax.swing.JTextField();
        txtAmount = new javax.swing.JTextField();
        txtPhoneNum = new javax.swing.JTextField();
        txtPass = new javax.swing.JPasswordField();
        lblBack = new javax.swing.JLabel();
        lblConfirm = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ckbShow = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtTitle.setEditable(false);
        txtTitle.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtTitle.setForeground(new java.awt.Color(255, 255, 255));
        txtTitle.setBorder(null);
        txtTitle.setFocusable(false);
        jPanel1.add(txtTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 190, 30));

        txtSeatCount.setEditable(false);
        txtSeatCount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtSeatCount.setForeground(new java.awt.Color(255, 255, 255));
        txtSeatCount.setBorder(null);
        txtSeatCount.setFocusable(false);
        txtSeatCount.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtSeatCountCaretUpdate(evt);
            }
        });
        jPanel1.add(txtSeatCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 280, 190, 20));

        txtAmount.setEditable(false);
        txtAmount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtAmount.setForeground(new java.awt.Color(255, 255, 255));
        txtAmount.setBorder(null);
        txtAmount.setFocusable(false);
        jPanel1.add(txtAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 342, 190, 30));

        txtPhoneNum.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtPhoneNum.setForeground(new java.awt.Color(255, 255, 255));
        txtPhoneNum.setBorder(null);
        txtPhoneNum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPhoneNumKeyTyped(evt);
            }
        });
        jPanel1.add(txtPhoneNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 410, 170, 20));

        txtPass.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtPass.setForeground(new java.awt.Color(255, 255, 255));
        txtPass.setBorder(null);
        jPanel1.add(txtPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 470, 190, 30));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 610, 120, 40));

        lblConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblConfirmMouseClicked(evt);
            }
        });
        jPanel1.add(lblConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 610, 110, 40));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("09");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(182, 410, 20, 20));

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

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\GcashPayment.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 760));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSeatCountCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtSeatCountCaretUpdate
        String x = txtSeatCount.getText() + "";
        if (x.equals("")) {
            setPrice(0);
        } else {
            setPrice(Integer.parseInt(x));
        }
    }//GEN-LAST:event_txtSeatCountCaretUpdate

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        option3.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_lblBackMouseClicked

    private void lblConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConfirmMouseClicked
        String phoneNum = txtPhoneNum.getText().trim();
        if (!phoneNum.matches("\\d{9}")) { // Ensures exactly 9 digits
            JOptionPane.showMessageDialog(this,
                    "Phone Number is incorrect.\nPlease input a "
                            + "valid 9-digit phone number.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } else {
            ConfirmationFrame3 confirm = new ConfirmationFrame3(
                    seatReservation3,
                    new MovieSelection(
                            new Joker(new SeatReservation1()),
                            new Alien(new SeatReservation2()),
                            new Puss(seatReservation3)
                    ),
                    this
            );
            confirm.setVisible(true);
            setVisible(false);
        }
    }//GEN-LAST:event_lblConfirmMouseClicked

    private void txtPhoneNumKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPhoneNumKeyTyped
        // Allow only digits and limit input to 9 characters
        String currentText = ((javax.swing.JTextField) evt.getSource()).getText();
        if (!Character.isDigit(evt.getKeyChar()) || currentText.length() >= 9) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPhoneNumKeyTyped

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
            java.util.logging.Logger.getLogger(GcashPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GcashPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GcashPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GcashPayment3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GcashPayment3(new PaymentOption3(
                        new SeatReservation3()), new SeatReservation3
        ()).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox ckbShow;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtPhoneNum;
    private javax.swing.JTextField txtSeatCount;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
