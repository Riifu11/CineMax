package com.mycompany.cinemax;

public class loading extends javax.swing.JFrame {

    MovieSelection ms;

    public loading(MovieSelection ms) {
        initComponents();
        this.ms = ms;
        setLocationRelativeTo(null);
        simulateLoading(); // Start loading simulation
    }

    private void simulateLoading() {
        new Thread(() -> { // Run on a separate thread to avoid freezing the UI
            try {
                for (int i = 0; i <= 100; i++) {
                    Thread.sleep(10); // Simulate a delay for loading
                    final int value = i; // Declare final for use in EDT
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        progress.setValue(value); // Update progress bar
                        percent.setText(value + "%"); // Update percentage label
                    });
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // After loading completes
            javax.swing.SwingUtilities.invokeLater(() -> {
                setVisible(false); // Hide loading screen
                ms.setVisible(true); // Show MovieSelection screen
                dispose(); // Free resources
            });
        }).start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        progress = new javax.swing.JProgressBar();
        percent = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        progress.setStringPainted(true);
        jPanel1.add(progress, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 354, 340, 30));

        percent.setText("%");
        jPanel1.add(percent, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 410, 30, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angma\\OneDrive\\Documents\\NetBeansProjects\\cineMax\\src\\main\\resources\\loading.gif")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(loading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(loading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(loading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(loading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        // Create the dependent objects
        SeatReservation1 seatReservation1 = new SeatReservation1();
        SeatReservation2 seatReservation2 = new SeatReservation2();
        SeatReservation3 seatReservation3 = new SeatReservation3();
        Joker joker = new Joker(seatReservation1);
        Alien alien = new Alien(seatReservation2);
        Puss puss = new Puss(seatReservation3);

        // Pass those objects to MovieSelection
        MovieSelection ms = new MovieSelection(joker, alien, puss);

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new loading(ms).setVisible(true);
            }
        });

        // Simulating loading progress
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    javax.swing.JLabel percent;
    javax.swing.JProgressBar progress;
    // End of variables declaration//GEN-END:variables
}
