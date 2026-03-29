package com.mycompany.cinemax;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;

public class ConfirmPaypal3 extends javax.swing.JFrame {

    private SeatReservation3 seatReservation3;
    private MovieSelection movieSelection;
    private PaypalPayment3 paypal3;
    public JLabel datespick = new JLabel();

    ImageIcon togAvailable;
    public static String dateTime;

    public ConfirmPaypal3(SeatReservation3 seatReservation3,
            MovieSelection movieSelection, PaypalPayment3 paypal3) {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        setSize(420, 760);
        this.seatReservation3 = seatReservation3;
        this.movieSelection = movieSelection;
        this.paypal3 = paypal3;

        togAvailable = new ImageIcon(this.getClass()
                .getResource("/Available.png"));
        dataInfo();
        fixData();

        txtDateIssue.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtTitle.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtSeatCount.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtCinemaNum.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtDateTime.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtSeatNum.setBackground(new java.awt.Color(0, 0, 0, 1));
        txtTotalAmount.setBackground(new java.awt.Color(0, 0, 0, 1));
    }

    private void dataInfo() {
        LocalDateTime ldt = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(
                "MMM / dd / yyyy / HH:mm");
        int seatCount = seatReservation3.getSeatCount();
        String timeSlot = seatReservation3.getTime();
        String seatNum = seatReservation3.getSeatNum();

        txtDateIssue.setText(dtf.format(ldt));
        txtSeatCount.setText(String.valueOf(seatCount));
        txtTotalAmount.setText(String.format("%.2f", seatCount * 320.00));
        txtDateTime.setText(dateTime + " - " + timeSlot);
        txtSeatNum.setText(seatNum);
    }

    private void fixData() {
        String cinemaNum = "Cinema 3";
        String title = "Puss in Boots: The Last Wish";

        txtTitle.setText(title);
        txtCinemaNum.setText(cinemaNum);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtDateIssue = new javax.swing.JTextField();
        txtTitle = new javax.swing.JTextField();
        txtSeatCount = new javax.swing.JTextField();
        txtCinemaNum = new javax.swing.JTextField();
        txtDateTime = new javax.swing.JTextField();
        txtSeatNum = new javax.swing.JTextField();
        txtTotalAmount = new javax.swing.JTextField();
        lblBack = new javax.swing.JLabel();
        lblConfirm = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtDateIssue.setEditable(false);
        txtDateIssue.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtDateIssue.setForeground(new java.awt.Color(255, 255, 255));
        txtDateIssue.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDateIssue.setToolTipText("");
        txtDateIssue.setBorder(null);
        txtDateIssue.setFocusable(false);
        jPanel1.add(txtDateIssue, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 210, 210, 30));

        txtTitle.setEditable(false);
        txtTitle.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtTitle.setForeground(new java.awt.Color(255, 255, 255));
        txtTitle.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtTitle.setToolTipText("");
        txtTitle.setBorder(null);
        txtTitle.setFocusable(false);
        jPanel1.add(txtTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 210, 40));

        txtSeatCount.setEditable(false);
        txtSeatCount.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtSeatCount.setForeground(new java.awt.Color(255, 255, 255));
        txtSeatCount.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSeatCount.setToolTipText("");
        txtSeatCount.setBorder(null);
        txtSeatCount.setFocusable(false);
        jPanel1.add(txtSeatCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 340, 210, 30));

        txtCinemaNum.setEditable(false);
        txtCinemaNum.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtCinemaNum.setForeground(new java.awt.Color(255, 255, 255));
        txtCinemaNum.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtCinemaNum.setToolTipText("");
        txtCinemaNum.setBorder(null);
        txtCinemaNum.setFocusable(false);
        jPanel1.add(txtCinemaNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 400, 210, 40));

        txtDateTime.setEditable(false);
        txtDateTime.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtDateTime.setForeground(new java.awt.Color(255, 255, 255));
        txtDateTime.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDateTime.setToolTipText("");
        txtDateTime.setBorder(null);
        txtDateTime.setFocusable(false);
        jPanel1.add(txtDateTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 470, 210, 30));

        txtSeatNum.setEditable(false);
        txtSeatNum.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtSeatNum.setForeground(new java.awt.Color(255, 255, 255));
        txtSeatNum.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSeatNum.setToolTipText("");
        txtSeatNum.setBorder(null);
        txtSeatNum.setFocusable(false);
        jPanel1.add(txtSeatNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 530, 210, 40));

        txtTotalAmount.setEditable(false);
        txtTotalAmount.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtTotalAmount.setForeground(new java.awt.Color(255, 255, 255));
        txtTotalAmount.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtTotalAmount.setToolTipText("");
        txtTotalAmount.setBorder(null);
        txtTotalAmount.setFocusable(false);
        jPanel1.add(txtTotalAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 590, 210, 40));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 660, 110, 40));

        lblConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblConfirmMouseClicked(evt);
            }
        });
        jPanel1.add(lblConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 660, 120, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\1.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 760));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        paypal3.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_lblBackMouseClicked

    private void lblConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConfirmMouseClicked
        if (isSeatSelected()) {
            // Step 1: Construct the message for the dialog
            String message = "Movie Title: " + txtTitle.getText() + "\n"
                    + "Cinema: " + txtCinemaNum.getText() + "\n"
                    + "Date/Time: " + txtDateTime.getText() + "\n"
                    + "Seats: " + txtSeatNum.getText() + "\n"
                    + "Total Seats: " + txtSeatCount.getText() + "\n"
                    + "Total Amount: $" + txtTotalAmount.getText();

            // Show the confirmation dialog
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    message,
                    "CineMax_Ticket",
                    JOptionPane.YES_NO_OPTION
            );

            // Handle user response
            if (confirm == JOptionPane.YES_OPTION) {
                // User confirmed the reservation, save the seat selection
                seatReservation3.paymentConfirmed();  // Now we save the seat reservation
                disableToggleButtons();
                setVisible(false);
                movieSelection.setVisible(true);

                // Data population
                fixData();  // Populate cinema and title info
                dataInfo(); // Populate date, seat, and amount info

                // Get current date and time
                LocalDateTime ldt = LocalDateTime.now();
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd HH:mm:ss");
                String formattedDate = dtf.format(ldt);

                JOptionPane.showMessageDialog(null, "Please Take Screen Shot\n" + txtTitle.getText() + "\n" + 
                                formattedDate);

            } else {
                // User clicked "No" to cancel the reservation
                // Ask the user for confirmation to cancel the reservation
                int cancelConfirm = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to cancel the reservation?",
                        "Cancel Reservation",
                        JOptionPane.YES_NO_OPTION
                );

                if (cancelConfirm == JOptionPane.YES_OPTION) {
                    // User confirmed cancellation, reset only the current user's selected seats
                    seatReservation3.cancelSelection();
                    setVisible(false);
                    movieSelection.setVisible(true);// Reset selected seats
                    JOptionPane.showMessageDialog(null, 
                            "Reservation Cancelled.");
                }
            }
        }
    }//GEN-LAST:event_lblConfirmMouseClicked

    private boolean isSeatSelected() {
        for (JToggleButton seat : seatReservation3.getSeats()) {
            if (seat.isSelected()) {
                return true;
            }
        }
        return false;
    }

    private void disableToggleButtons() {
        for (JToggleButton seat : seatReservation3.getSeats()) {
            if (seat.isSelected()) {
                seat.setEnabled(false);
                seat.setIcon(togAvailable);
            }
        }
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
            java.util.logging.Logger.getLogger(ConfirmPaypal3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConfirmPaypal3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConfirmPaypal3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConfirmPaypal3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConfirmPaypal3(new SeatReservation3(),
                        new MovieSelection(
                                new Joker(new SeatReservation1()),
                                new Alien(new SeatReservation2()),
                                new Puss(new SeatReservation3())),
                        new PaypalPayment3(new PaymentOption3(
                                new SeatReservation3()), new SeatReservation3
        ())).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JTextField txtCinemaNum;
    private javax.swing.JTextField txtDateIssue;
    private javax.swing.JTextField txtDateTime;
    private javax.swing.JTextField txtSeatCount;
    private javax.swing.JTextField txtSeatNum;
    private javax.swing.JTextField txtTitle;
    private javax.swing.JTextField txtTotalAmount;
    // End of variables declaration//GEN-END:variables
}
