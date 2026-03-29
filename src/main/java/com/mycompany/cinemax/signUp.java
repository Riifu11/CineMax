package com.mycompany.cinemax;

import javax.swing.JOptionPane;

public class signUp extends javax.swing.JFrame {

    registrationHandler rh;
    login log;
    MovieSelection ms;

    public signUp() {
        initComponents();
        setLocationRelativeTo(null);
        rh = new registrationHandler();
        rh.initAccInfo();
        this.log = new login(ms);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtName = new javax.swing.JTextField();
        txtUserName = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        psfCpassword = new javax.swing.JPasswordField();
        psfPassword = new javax.swing.JPasswordField();
        ckbShowPassword = new javax.swing.JCheckBox();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnSignUp = new javax.swing.JButton();
        lblBack = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNameKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNameKeyTyped(evt);
            }
        });
        jPanel1.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 230, 250, -1));

        txtUserName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtUserNameKeyTyped(evt);
            }
        });
        jPanel1.add(txtUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 320, 250, -1));

        txtEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtEmailKeyTyped(evt);
            }
        });
        jPanel1.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 410, 250, -1));
        jPanel1.add(psfCpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 590, 250, -1));

        psfPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                psfPasswordKeyTyped(evt);
            }
        });
        jPanel1.add(psfPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 500, 250, -1));

        ckbShowPassword.setFont(new java.awt.Font("Segoe UI Symbol", 2, 12)); // NOI18N
        ckbShowPassword.setForeground(new java.awt.Color(0, 0, 0));
        ckbShowPassword.setText("Show Password");
        ckbShowPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckbShowPasswordActionPerformed(evt);
            }
        });
        jPanel1.add(ckbShowPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 550, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Name");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, 50, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("User Name");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 70, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Email");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 380, 50, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Password");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 470, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 2, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Confirm Password");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 560, -1, -1));

        btnSignUp.setBackground(new java.awt.Color(255, 153, 51));
        btnSignUp.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        btnSignUp.setForeground(new java.awt.Color(0, 0, 0));
        btnSignUp.setText("Sign Up");
        btnSignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignUpActionPerformed(evt);
            }
        });
        jPanel1.add(btnSignUp, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 673, 260, 30));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 50, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\signUp1.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignUpActionPerformed
        handleSignUp();
    }//GEN-LAST:event_btnSignUpActionPerformed

    private void ckbShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckbShowPasswordActionPerformed
        if (ckbShowPassword.isSelected()) {
            psfPassword.setEchoChar((char) 0);
            psfCpassword.setEchoChar((char) 0);
        } else {
            psfPassword.setEchoChar('*');
            psfCpassword.setEchoChar('*');

        }
    }//GEN-LAST:event_ckbShowPasswordActionPerformed

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        log.show();
        this.setVisible(false);
    }//GEN-LAST:event_lblBackMouseClicked

    private void txtNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNameKeyTyped
     char typedChar = evt.getKeyChar();
    String text = txtName.getText();

    // Allow only letters and spaces
    if (!Character.isLetter(typedChar) && typedChar != ' ') {
        evt.consume(); // Block non-letter and non-space characters
    }

    // Prevent space at the beginning
    if (text.isEmpty() && typedChar == ' ') {
        evt.consume();
    }

    // Prevent consecutive spaces
    if (!text.isEmpty() && text.charAt(text.length() - 1) == ' ' && typedChar == ' ') {
        evt.consume();
    }
    }//GEN-LAST:event_txtNameKeyTyped

    private void txtUserNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUserNameKeyTyped
     char typedChar = evt.getKeyChar();
    String text = txtName.getText();

    // Allow letters, numbers, and symbols (but not spaces)
    if (!Character.isLetterOrDigit(typedChar) && !isValidSymbol(typedChar)) {
        evt.consume(); // Block non-letter, non-digit, and non-symbol characters
    }

    // Prevent space
    if (typedChar == ' ') {
        evt.consume(); // Block space character
    }
    }//GEN-LAST:event_txtUserNameKeyTyped

    private boolean isValidSymbol(char c) {
    // Define the valid symbols you want to allow
    String validSymbols = "!@#$%^&*()_-+=<>?/";
    return validSymbols.indexOf(c) >= 0;
    }
    
    private void txtEmailKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtEmailKeyTyped
       char c = evt.getKeyChar();
    
    // Allow only letters, digits, dot (.), and at (@)
    if (!Character.isLetterOrDigit(c) && c != '.' && c != '@') {
        evt.consume(); // Ignore the event (do not input the character)
    }
    }//GEN-LAST:event_txtEmailKeyTyped

    private void psfPasswordKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_psfPasswordKeyTyped
        char c = evt.getKeyChar();
    
    // Disallowed characters
    String disallowed = " ,<.>/?;:'\"[{]}\\|-+()!#$%^&*=";
    
    // Check if the character is a disallowed one
    if (disallowed.indexOf(c) >= 0 || Character.isWhitespace(c)) {
        evt.consume(); // Ignore the event
    }
    }//GEN-LAST:event_psfPasswordKeyTyped

    private void txtNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNameKeyReleased
        String text = txtName.getText();

    if (!text.isEmpty()) {
        StringBuilder formattedName = new StringBuilder();
        boolean capitalizeNext = true; // Flag to capitalize the next character

        for (char c : text.toCharArray()) {
            if (Character.isWhitespace(c)) {
                capitalizeNext = true; // Next character should be capitalized
                formattedName.append(c); // Add the space
            } else if (capitalizeNext) {
                formattedName.append(Character.toUpperCase(c)); // Capitalize the letter
                capitalizeNext = false;
            } else {
                formattedName.append(c); // Add the character as-is
            }
        }

        // Update the text field
        txtName.setText(formattedName.toString());
    }
    }//GEN-LAST:event_txtNameKeyReleased
    //method to all
    public void handleSignUp() {
        String email = txtEmail.getText().trim();
        String password = psfPassword.getText().trim();
        String confirmPassword = psfCpassword.getText().trim();
        String name = txtName.getText().trim();
        String username = txtUserName.getText().trim();

        // Validate inputs
        if (!areInputsFilled(name, username, email, password, confirmPassword)) {
            JOptionPane.showMessageDialog(null,
                    "All fields are required. Please fill in all fields.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return; // Exit if any input is empty
        }

        // Validate Gmail format
        if (!isValidGmail(email)) {
            JOptionPane.showMessageDialog(null,
                    "Invalid email address. Please use a valid Gmail account.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return; // Exit if Gmail is invalid
        }

        // Validate passwords match
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(null,
                    "Passwords do not match.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return; // Exit if passwords don't match
        }

        // Create account
        rh.createAccount(name, username, email, password);

        // Show login page
        log.show();
        this.setVisible(false);
    }

    //check if user have empty input
    private boolean areInputsFilled(String name, String username, String email,
            String password, String confirmPassword) {
        return !(name.isEmpty() || username.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty());
    }

    //check if right format of @gmail.com 
    private boolean isValidGmail(String email) {
         // Regular expression to validate Gmail format, ensuring there's something before '@gmail.com'
    String regex = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
    
    // Check if the email matches the regex
    if (email.matches(regex)) {
        // Ensure there's at least one character before '@gmail.com'
        return email.indexOf('@') > 0;
    }
    return false;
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
            java.util.logging.Logger.getLogger(signUp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(signUp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(signUp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(signUp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login(new MovieSelection(
                        new Joker(new SeatReservation1()),
                        new Alien(new SeatReservation2()),
                        new Puss(new SeatReservation3())));

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSignUp;
    private javax.swing.JCheckBox ckbShowPassword;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JPasswordField psfCpassword;
    private javax.swing.JPasswordField psfPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
