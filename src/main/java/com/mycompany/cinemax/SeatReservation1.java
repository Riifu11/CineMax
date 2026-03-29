package com.mycompany.cinemax;

import javax.swing.JLabel;
import javax.swing.JToggleButton;

public class SeatReservation1 extends javax.swing.JFrame {

    SeatManager1 sm1;
    public JLabel datespick = new JLabel();

    public SeatReservation1() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        setSize(420, 760);

        ButtonManager();
    }

    private void ButtonManager() {
        JToggleButton[] seats = {togSeat1, togSeat2, togSeat3, togSeat4,
            togSeat5, togSeat6, togSeat7, togSeat8, togSeat9, togSeat10,
            togSeat11, togSeat12, togSeat13, togSeat14, togSeat15, togSeat16,
            togSeat17, togSeat18, togSeat19, togSeat20, togSeat21, togSeat22,
            togSeat23, togSeat24, togSeat25, togSeat26, togSeat27, togSeat28,
            togSeat29, togSeat30};
        JToggleButton[] togTimeSlots = {togTimeSlot1, togTimeSlot2,
            togTimeSlot3, togTimeSlot4};

        sm1 = new SeatManager1(seats, togTimeSlots, txtReservationResult,
                buttonGroup1);
    }

    public void clearReservationResult() {
        sm1.resetSelection();
    }

    public JToggleButton[] getSeats() {
        return sm1.getSeats();
    }

    public String getTime() {
        return sm1.getTime();
    }

    public void paymentConfirmed() {
        sm1.paymentConfirmed();
    }

    public String getSeatNum() {
        return sm1.getSeatNum();
    }

    public void cancelSelection() {
        sm1.cancelSelection();
    }

    public int getSeatCount() {
        int seatCount = 0;
        for (JToggleButton seat : getSeats()) {
            if (seat.isSelected()) {
                seatCount++;
            }
        }
        return seatCount;
    }

    public void backMovieSelection() {
        Joker joker = new Joker(this);
        Alien alien = new Alien(new SeatReservation2());
        Puss puss = new Puss(new SeatReservation3());
        MovieSelection movies = new MovieSelection(joker, alien, puss);
        movies.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        togTimeSlot1 = new javax.swing.JToggleButton();
        togTimeSlot2 = new javax.swing.JToggleButton();
        togTimeSlot3 = new javax.swing.JToggleButton();
        togTimeSlot4 = new javax.swing.JToggleButton();
        togSeat1 = new javax.swing.JToggleButton();
        togSeat2 = new javax.swing.JToggleButton();
        togSeat3 = new javax.swing.JToggleButton();
        togSeat4 = new javax.swing.JToggleButton();
        togSeat5 = new javax.swing.JToggleButton();
        togSeat6 = new javax.swing.JToggleButton();
        togSeat7 = new javax.swing.JToggleButton();
        togSeat8 = new javax.swing.JToggleButton();
        togSeat9 = new javax.swing.JToggleButton();
        togSeat10 = new javax.swing.JToggleButton();
        togSeat11 = new javax.swing.JToggleButton();
        togSeat12 = new javax.swing.JToggleButton();
        togSeat13 = new javax.swing.JToggleButton();
        togSeat14 = new javax.swing.JToggleButton();
        togSeat15 = new javax.swing.JToggleButton();
        togSeat16 = new javax.swing.JToggleButton();
        togSeat17 = new javax.swing.JToggleButton();
        togSeat18 = new javax.swing.JToggleButton();
        togSeat19 = new javax.swing.JToggleButton();
        togSeat20 = new javax.swing.JToggleButton();
        togSeat21 = new javax.swing.JToggleButton();
        togSeat22 = new javax.swing.JToggleButton();
        togSeat23 = new javax.swing.JToggleButton();
        togSeat24 = new javax.swing.JToggleButton();
        togSeat25 = new javax.swing.JToggleButton();
        togSeat26 = new javax.swing.JToggleButton();
        togSeat27 = new javax.swing.JToggleButton();
        togSeat28 = new javax.swing.JToggleButton();
        togSeat29 = new javax.swing.JToggleButton();
        togSeat30 = new javax.swing.JToggleButton();
        btnConfirmSeats = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtReservationResult = new javax.swing.JTextArea();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(420, 760));

        jPanel1.setBackground(new java.awt.Color(3, 31, 55));
        jPanel1.setForeground(new java.awt.Color(255, 153, 0));
        jPanel1.setPreferredSize(new java.awt.Dimension(420, 760));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 153, 0));
        jLabel1.setText("Seat Reservation");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 153, 0));
        jLabel2.setText("Cinema 1");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 153, 0));
        jLabel3.setText("Joker: Folie à Deux");

        jLabel4.setForeground(new java.awt.Color(204, 153, 0));
        jLabel4.setText("2024");

        jLabel5.setForeground(new java.awt.Color(204, 153, 0));
        jLabel5.setText("2h 18m ");

        jLabel6.setForeground(new java.awt.Color(204, 153, 0));
        jLabel6.setText("Showtime:");

        buttonGroup1.add(togTimeSlot1);
        togTimeSlot1.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        togTimeSlot1.setText("10:00AM");

        buttonGroup1.add(togTimeSlot2);
        togTimeSlot2.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        togTimeSlot2.setText("1:00PM");

        buttonGroup1.add(togTimeSlot3);
        togTimeSlot3.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        togTimeSlot3.setText("4:00PM");

        buttonGroup1.add(togTimeSlot4);
        togTimeSlot4.setFont(new java.awt.Font("Rockwell", 2, 12)); // NOI18N
        togTimeSlot4.setText("7:00PM");

        togSeat1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat1.setBorderPainted(false);
        togSeat1.setContentAreaFilled(false);

        togSeat2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat2.setBorderPainted(false);
        togSeat2.setContentAreaFilled(false);

        togSeat3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat3.setBorderPainted(false);
        togSeat3.setContentAreaFilled(false);

        togSeat4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat4.setBorderPainted(false);
        togSeat4.setContentAreaFilled(false);

        togSeat5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat5.setBorderPainted(false);
        togSeat5.setContentAreaFilled(false);

        togSeat6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat6.setBorderPainted(false);
        togSeat6.setContentAreaFilled(false);

        togSeat7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat7.setBorderPainted(false);
        togSeat7.setContentAreaFilled(false);

        togSeat8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat8.setBorderPainted(false);
        togSeat8.setContentAreaFilled(false);

        togSeat9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat9.setBorderPainted(false);
        togSeat9.setContentAreaFilled(false);

        togSeat10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat10.setBorderPainted(false);
        togSeat10.setContentAreaFilled(false);

        togSeat11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat11.setBorderPainted(false);
        togSeat11.setContentAreaFilled(false);

        togSeat12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat12.setBorderPainted(false);
        togSeat12.setContentAreaFilled(false);

        togSeat13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat13.setBorderPainted(false);
        togSeat13.setContentAreaFilled(false);

        togSeat14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat14.setBorderPainted(false);
        togSeat14.setContentAreaFilled(false);

        togSeat15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat15.setBorderPainted(false);
        togSeat15.setContentAreaFilled(false);

        togSeat16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat16.setBorderPainted(false);
        togSeat16.setContentAreaFilled(false);

        togSeat17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat17.setBorderPainted(false);
        togSeat17.setContentAreaFilled(false);

        togSeat18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat18.setBorderPainted(false);
        togSeat18.setContentAreaFilled(false);

        togSeat19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat19.setBorderPainted(false);
        togSeat19.setContentAreaFilled(false);

        togSeat20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat20.setBorderPainted(false);
        togSeat20.setContentAreaFilled(false);

        togSeat21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat21.setBorderPainted(false);
        togSeat21.setContentAreaFilled(false);

        togSeat22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat22.setBorderPainted(false);
        togSeat22.setContentAreaFilled(false);

        togSeat23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat23.setBorderPainted(false);
        togSeat23.setContentAreaFilled(false);

        togSeat24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat24.setBorderPainted(false);
        togSeat24.setContentAreaFilled(false);

        togSeat25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat25.setBorderPainted(false);
        togSeat25.setContentAreaFilled(false);

        togSeat26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat26.setBorderPainted(false);
        togSeat26.setContentAreaFilled(false);

        togSeat27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat27.setBorderPainted(false);
        togSeat27.setContentAreaFilled(false);

        togSeat28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat28.setBorderPainted(false);
        togSeat28.setContentAreaFilled(false);

        togSeat29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat29.setBorderPainted(false);
        togSeat29.setContentAreaFilled(false);

        togSeat30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Available.png"))); // NOI18N
        togSeat30.setBorderPainted(false);
        togSeat30.setContentAreaFilled(false);

        btnConfirmSeats.setBackground(new java.awt.Color(255, 153, 51));
        btnConfirmSeats.setFont(new java.awt.Font("Segoe UI Symbol", 3, 14)); // NOI18N
        btnConfirmSeats.setForeground(new java.awt.Color(0, 0, 0));
        btnConfirmSeats.setText("Confirm Selection");
        btnConfirmSeats.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnConfirmSeats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmSeatsActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(255, 153, 51));
        btnReset.setFont(new java.awt.Font("Segoe UI Symbol", 3, 14)); // NOI18N
        btnReset.setForeground(new java.awt.Color(0, 0, 0));
        btnReset.setText("Reset Selection");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/back-button.png"))); // NOI18N
        btnBack.setBorderPainted(false);
        btnBack.setContentAreaFilled(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        txtReservationResult.setEditable(false);
        txtReservationResult.setBackground(new java.awt.Color(0, 0, 51));
        txtReservationResult.setColumns(20);
        txtReservationResult.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtReservationResult.setForeground(new java.awt.Color(204, 153, 0));
        txtReservationResult.setLineWrap(true);
        txtReservationResult.setRows(5);
        txtReservationResult.setFocusable(false);
        txtReservationResult.setMargin(new java.awt.Insets(3, 6, 3, 6));
        jScrollPane1.setViewportView(txtReservationResult);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(jLabel1))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(148, 148, 148)
                                .addComponent(jLabel2)))
                        .addGap(0, 77, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator3)
                            .addComponent(jSeparator4))))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(btnConfirmSeats, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(togSeat13, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat14, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat15, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(togSeat16, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat17, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat18, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(togSeat7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat9, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(55, 55, 55)
                                    .addComponent(togSeat10, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat11, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat12, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(togSeat1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(55, 55, 55)
                                    .addComponent(togSeat4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(togSeat6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(togSeat19, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat20, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat21, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(togSeat22, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat23, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat24, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(togSeat25, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat26, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat27, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(togSeat28, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat29, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(togSeat30, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(31, 31, 31)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(togTimeSlot1)
                                .addGap(18, 18, 18)
                                .addComponent(togTimeSlot2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(togTimeSlot3)
                                .addGap(23, 23, 23)))
                        .addComponent(togTimeSlot4)
                        .addGap(36, 36, 36))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(31, 31, 31)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(togTimeSlot1)
                    .addComponent(togTimeSlot2)
                    .addComponent(togTimeSlot3)
                    .addComponent(togTimeSlot4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(togSeat1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat4, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat5, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat6, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(togSeat7, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat9, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat10, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat11, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat12, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat8, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(togSeat13, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat15, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat16, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat17, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat18, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat14, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(togSeat19, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat21, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat22, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat23, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat24, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat20, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(togSeat25, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat27, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat28, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat29, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat30, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(togSeat26, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmSeats, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfirmSeatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmSeatsActionPerformed
        PaymentOption1 option = new PaymentOption1(this);
        sm1.confirmReservation(option, this);

    }//GEN-LAST:event_btnConfirmSeatsActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        sm1.resetSelection();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        backMovieSelection();
        setVisible(false);
    }//GEN-LAST:event_btnBackActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SeatReservation1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnConfirmSeats;
    private javax.swing.JButton btnReset;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JToggleButton togSeat1;
    private javax.swing.JToggleButton togSeat10;
    private javax.swing.JToggleButton togSeat11;
    private javax.swing.JToggleButton togSeat12;
    private javax.swing.JToggleButton togSeat13;
    private javax.swing.JToggleButton togSeat14;
    private javax.swing.JToggleButton togSeat15;
    private javax.swing.JToggleButton togSeat16;
    private javax.swing.JToggleButton togSeat17;
    private javax.swing.JToggleButton togSeat18;
    private javax.swing.JToggleButton togSeat19;
    private javax.swing.JToggleButton togSeat2;
    private javax.swing.JToggleButton togSeat20;
    private javax.swing.JToggleButton togSeat21;
    private javax.swing.JToggleButton togSeat22;
    private javax.swing.JToggleButton togSeat23;
    private javax.swing.JToggleButton togSeat24;
    private javax.swing.JToggleButton togSeat25;
    private javax.swing.JToggleButton togSeat26;
    private javax.swing.JToggleButton togSeat27;
    private javax.swing.JToggleButton togSeat28;
    private javax.swing.JToggleButton togSeat29;
    private javax.swing.JToggleButton togSeat3;
    private javax.swing.JToggleButton togSeat30;
    private javax.swing.JToggleButton togSeat4;
    private javax.swing.JToggleButton togSeat5;
    private javax.swing.JToggleButton togSeat6;
    private javax.swing.JToggleButton togSeat7;
    private javax.swing.JToggleButton togSeat8;
    private javax.swing.JToggleButton togSeat9;
    private javax.swing.JToggleButton togTimeSlot1;
    private javax.swing.JToggleButton togTimeSlot2;
    private javax.swing.JToggleButton togTimeSlot3;
    private javax.swing.JToggleButton togTimeSlot4;
    private javax.swing.JTextArea txtReservationResult;
    // End of variables declaration//GEN-END:variables
}
