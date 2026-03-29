package com.mycompany.cinemax;

import javax.swing.JOptionPane;

public class login extends javax.swing.JFrame {

    registrationHandler rh;
    MovieSelection ms;

    public login(MovieSelection ms) {
        initComponents();
        rh = new registrationHandler();
        rh.initAccInfo();
        setLocationRelativeTo(null);
        this.ms = ms;

        txtUserName.setBackground(new java.awt.Color(0, 0, 0, 1));
        psfPassword.setBackground(new java.awt.Color(0, 0, 0, 1));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        ckbShowPassword = new javax.swing.JCheckBox();
        btnEnter = new javax.swing.JButton();
        txtUserName = new javax.swing.JTextField();
        psfPassword = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        lblSignUp = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Password");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 530, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("User Name");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 440, 70, -1));

        ckbShowPassword.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        ckbShowPassword.setForeground(new java.awt.Color(0, 0, 0));
        ckbShowPassword.setText("Show Password");
        ckbShowPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckbShowPasswordActionPerformed(evt);
            }
        });
        jPanel1.add(ckbShowPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 600, -1, 30));

        btnEnter.setBackground(new java.awt.Color(255, 153, 51));
        btnEnter.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        btnEnter.setForeground(new java.awt.Color(0, 0, 0));
        btnEnter.setText("ENTER");
        btnEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnterActionPerformed(evt);
            }
        });
        jPanel1.add(btnEnter, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 640, 240, 30));

        txtUserName.setBorder(null);
        jPanel1.add(txtUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 470, 260, 30));

        psfPassword.setBorder(null);
        jPanel1.add(psfPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 560, 260, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Symbol", 2, 12)); // NOI18N
        jLabel4.setText("Don't have an account? Click here: ");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 710, 190, -1));

        lblSignUp.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblSignUp.setForeground(new java.awt.Color(0, 51, 255));
        lblSignUp.setText("Sign Up");
        lblSignUp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSignUpMouseClicked(evt);
            }
        });
        jPanel1.add(lblSignUp, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 710, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\login.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ckbShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckbShowPasswordActionPerformed
        if (ckbShowPassword.isSelected()) {
            psfPassword.setEchoChar((char) 0);
        } else {
            psfPassword.setEchoChar('*');

        }
    }//GEN-LAST:event_ckbShowPasswordActionPerformed

    private void btnEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnterActionPerformed
        //only one method to call 
        handleLogin();
    }//GEN-LAST:event_btnEnterActionPerformed

    //Sign Up
    private void lblSignUpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSignUpMouseClicked
        new signUp().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_lblSignUpMouseClicked

    //method for login account
    private boolean isInputValid(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username or Password cannot be empty.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    //method to check if the account exist or not
    private void initializeAccountInfoIfNeeded() {
        if (registrationHandler.list == null || registrationHandler.list
                .isEmpty()) {
            rh.initAccInfo();
        }
    }

    //check if the account already exist username and password of user
    private signUpPath findAccount(String username, String password) {
        for (signUpPath account : registrationHandler.list) {
            if (account.getUserName().equals(username)
                    && account.getPassword().equals(password)) {
                return account;
            }
        }
        return null;
    }

    //loading JFrame 
    private void showLoadingScreen() {
        if (ms == null) {
            ms = new MovieSelection(
                    new Joker(new SeatReservation1()),
                    new Alien(new SeatReservation2()),
                    new Puss(new SeatReservation3())
            );
        }
        loading loadingScreen = new loading(ms);
        loadingScreen.setVisible(true); // Show loading screen
        this.setVisible(false); // Hide current screen
    }

    //method to all 
    public void handleLogin() {
        initializeAccountInfoIfNeeded();

        String username = txtUserName.getText().trim();
        String password = psfPassword.getText().trim();

        if (!isInputValid(username, password)) {
            return; // Stop processing if input is invalid
        }

        signUpPath account = findAccount(username, password);

        if (account != null) {
            // Set profile details
            profile.fullName = account.getFullName();
            profile.username = account.getUserName();
            profile.email = account.getEmail();

            //set toGcashPayment password
            GcashPayment.password = account.getPassword();
            GcashPayment2.password = account.getPassword();
            GcashPayment3.password = account.getPassword();

            PaypalPayment.password = account.getPassword();
            PaypalPayment2.password = account.getPassword();
            PaypalPayment3.password = account.getPassword();

            JOptionPane.showMessageDialog(this, "Login "
                    + "Successful");
            showLoadingScreen();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password. Please try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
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
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Joker joker = new Joker(new SeatReservation1());
                Alien alien = new Alien(new SeatReservation2());
                Puss puss = new Puss(new SeatReservation3());

                MovieSelection ms = new MovieSelection(joker, alien, puss);
                new login(ms).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEnter;
    private javax.swing.JCheckBox ckbShowPassword;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblSignUp;
    private javax.swing.JPasswordField psfPassword;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
