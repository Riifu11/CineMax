package com.mycompany.cinemax;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JToggleButton;
import javax.swing.ImageIcon;
import javax.swing.JTextArea;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;

public class SeatManager3 {

    private JToggleButton[] seats;
    private JToggleButton[] togTimeSlots;
    private ImageIcon togAvailable, togChosen;
    private JTextArea txtResult;
    private ButtonGroup buttonGroup1;
    private int seatCount = 0;
    private boolean[][] reservedSeats;

    public SeatManager3(JToggleButton[] seats, JToggleButton[] togTimeSlots,
            JTextArea txtResult, ButtonGroup buttonGroup1) {
        this.seats = seats;
        this.togTimeSlots = togTimeSlots;
        this.txtResult = txtResult;
        this.buttonGroup1 = buttonGroup1;

        // Initialize reservedSeats before loading data
        reservedSeats = new boolean[togTimeSlots.length][seats.length];
        loadSeatDataFromFile(); // Now safe to call

        togAvailable = new ImageIcon(this.getClass()
                .getResource("/Available.png"));
        togChosen = new ImageIcon(this.getClass()
                .getResource("/Chosen.png"));

        for (JToggleButton seat : seats) {
            seat.setIcon(togAvailable);
            seat.setEnabled(true);
            seat.setSelected(false);

            seat.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int selectedTimeSlot = getSelectedTimeSlot();

                    if (selectedTimeSlot == -1) {
                        return;
                    }

                    if (seat.isSelected()) {
                        if (!reservedSeats[selectedTimeSlot][getSeatIndex(seat)]) {
                            seat.setIcon(togChosen);
                            seatCount++;
                        } else {
                            seat.setSelected(false);
                            JOptionPane.showMessageDialog(
                                    null,
                                    "This seat is already reserved" + "\n"
                                    + "for the selected time slot.",
                                    "Seat Reserved",
                                    JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        seat.setIcon(togAvailable);
                        seatCount--;
                    }
                    selectionResult();
                }
            });
        }

        for (JToggleButton timeSlotButton : togTimeSlots) {
            timeSlotButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    resetSeats();
                    updateSeatAvailability();
                    selectionResult();
                }
            });
        }
    }

    public int getSeatIndex(JToggleButton seat) {
        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == seat) {
                return i;
            }
        }
        return 0;
    }

    public int getSelectedTimeSlot() {
        for (int i = 0; i < togTimeSlots.length; i++) {
            if (togTimeSlots[i].isSelected()) {
                return i;
            }
        }
        return 0;
    }

    private void resetSeats() {
        int selectedTimeSlot = getSelectedTimeSlot();

        // Reset only the selection state of the seats
        for (int i = 0; i < seats.length; i++) {
            if (!reservedSeats[selectedTimeSlot][i]) {
                seats[i].setSelected(false); // Deselect unreserved seats
                seats[i].setIcon(togAvailable); // Set available icon for unreserved seats
                seats[i].setEnabled(true); // Enable only unreserved seats
            } else {
                seats[i].setSelected(false); // Deselect reserved seats for clarity
                seats[i].setIcon(togChosen); // Keep reserved seats visually marked
                seats[i].setEnabled(false); // Ensure reserved seats stay disabled
            }
        }
        seatCount = 0; // Reset the seat count for the current user
        txtResult.setText("Cinema 1\n\nTime Slot: Unselected\n\nSelected Seat"
                + "/s: None\n\nTotal Reserved Seat/s: 0");
    }

    private void updateSeatAvailability() {
        int selectedTimeSlot = getSelectedTimeSlot();
        for (int i = 0; i < seats.length; i++) {
            if (reservedSeats[selectedTimeSlot][i]) {
                seats[i].setEnabled(false);  // Disable reserved seats
                seats[i].setIcon(togChosen);  // Show as chosen
            } else {
                seats[i].setEnabled(true);  // Enable available seats
                seats[i].setIcon(togAvailable);  // Show as available
            }
        }
    }

    // Save seat data to file
    public void saveSeatDataToFile() {
        String filePath = "C:\\Users\\angma\\OneDrive\\Documents\\"
                + "NetBeansProjects"
                + "\\cineMax\\Seats\\seatsStatus3.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(
                filePath))) {
            for (int timeSlot = 0; timeSlot < reservedSeats.length; timeSlot++) {
                for (int seatIndex = 0; seatIndex < reservedSeats
                        [timeSlot].length; seatIndex++) {
                    writer.write(reservedSeats[timeSlot][seatIndex] ? "1" : "0");
                    writer.write(" ");
                }
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load seat data from file
    public void loadSeatDataFromFile() {
        String filePath = "C:\\Users\\angma\\OneDrive\\Documents\\"
                + "NetBeansProjects\\cineMax\\Seats\\seatsStatus3.txt";
        File file = new File(filePath);
        if (!file.exists()) {
            return;  // No saved data, skip loading
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(
                filePath))) {
            String line;
            int timeSlot = 0;
            while ((line = reader.readLine()) != null && timeSlot
                    < reservedSeats.length) {
                String[] states = line.split(" ");
                for (int i = 0; i < states.length && i < reservedSeats
                        [timeSlot].length; i++) {
                    reservedSeats[timeSlot][i] = states[i].equals("1");
                }
                timeSlot++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void selectionResult() {
        String timeSlot = "Unselected";

        if (buttonGroup1.getSelection() != null) {
            for (int i = 0; i < togTimeSlots.length; i++) {
                if (togTimeSlots[i].isSelected()) {
                    switch (i) {
                        case 0:
                            timeSlot = "10:00AM";
                            break;
                        case 1:
                            timeSlot = "1:00PM";
                            break;
                        case 2:
                            timeSlot = "4:00PM";
                            break;
                        case 3:
                            timeSlot = "7:00PM";
                            break;
                    }
                    break;
                }
            }
        }

        StringBuilder selectedSeats = new StringBuilder();

        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isSelected()) {
                selectedSeats.append("Seat ").append(i + 1).append(", ");
            }
        }

        if (selectedSeats.length() > 0) {
            selectedSeats.setLength(selectedSeats.length() - 2);
        } else {
            selectedSeats.append("None");
        }
        txtResult.setText("Cinema 3" + "\n" + "\n"
                + "Time Slot: " + timeSlot + "\n" + "\n"
                + "Selected Seat/s: " + selectedSeats.toString() + "\n" + "\n"
                + "Total Reserved Seat/s: " + seatCount);
    }

    public void resetSelection() {
        int selectedTimeSlot = getSelectedTimeSlot();

        // Reset only the selection state of the seats (not reserved seats)
        for (int i = 0; i < seats.length; i++) {
            if (!reservedSeats[selectedTimeSlot][i]) {
                seats[i].setSelected(false); // Deselect unreserved seats
                seats[i].setIcon(togAvailable); // Set available icon for unreserved seats
                seats[i].setEnabled(true); // Enable only unreserved seats
            } else {
                // Keep reserved seats visually marked but do not change their reserved status
                seats[i].setSelected(false); // Deselect reserved seats for clarity
                seats[i].setIcon(togChosen); // Keep reserved seats visually marked
                seats[i].setEnabled(false); // Ensure reserved seats stay disabled
            }
        }
        seatCount = 0; // Reset the seat count for the current user
        txtResult.setText("Cinema 1\n\nTime Slot: Unselected\n\nSelected Seat"
                + "/s: None\n\nTotal Reserved Seat/s: 0");
    }

    public void confirmReservation(PaymentOption3 paymentOption3,
            SeatReservation3 seatReservation3) {
        String timeSlot = "Unselected";

        if (buttonGroup1.getSelection() != null) {
            for (int i = 0; i < togTimeSlots.length; i++) {
                if (togTimeSlots[i].isSelected()) {
                    switch (i) {
                        case 0:
                            timeSlot = "10:00AM";
                            break;
                        case 1:
                            timeSlot = "1:00PM";
                            break;
                        case 2:
                            timeSlot = "4:00PM";
                            break;
                        case 3:
                            timeSlot = "7:00PM";
                            break;
                    }
                    break;
                }
            }
        }
        boolean noSeatSelected = seatCount == 0;
        boolean noTimeSlotSelected = timeSlot.equals("Unselected");

        if (noSeatSelected || noTimeSlotSelected) {
            String errorMessage = "Please select at least one seat and time" + "\n"
                    + "before confirming your reservation.";
            JOptionPane.showMessageDialog(
                    null,
                    errorMessage,
                    "Confirmation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder selectedSeats = new StringBuilder();

        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isSelected()) {
                selectedSeats.append("Seat ").append(i + 1).append(", ");
            }
        }

        if (selectedSeats.length() > 0) {
            selectedSeats.setLength(selectedSeats.length() - 2);
        } else {
            selectedSeats.append("None");
        }

        String confirmationMessage = "Cinema 3" + "\n"
                + "Time Slot: " + timeSlot + "\n"
                + "Selected Seat/s: " + selectedSeats.toString() + "\n"
                + "Total Reserved Seat/s: " + seatCount;

        int option = JOptionPane.showConfirmDialog(
                null,
                confirmationMessage,
                "Reservation Confirmation",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.INFORMATION_MESSAGE);
        if (option == JOptionPane.OK_OPTION) {
            paymentOption3.setVisible(true);
            seatReservation3.setVisible(false);
        }
    }

    public void paymentConfirmed() {
        int selectedTimeSlot = getSelectedTimeSlot();
        if (selectedTimeSlot == -1) {
            return; // Ensure a time slot is selected
        }
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isSelected()) {
                reservedSeats[selectedTimeSlot][i] = true; // Mark seat as reserved
                seats[i].setEnabled(false); // Disable the seat
                seats[i].setIcon(togChosen); // Show it as chosen
            }
        }

        // Save the updated reservation data after payment
        saveSeatDataToFile();
    }

    public JToggleButton[] getSeats() {
        return seats;
    }

    public String getSeatNum() {
        StringBuilder selectedSeats = new StringBuilder();
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isSelected()) {
                selectedSeats.append("Seat ").append(i + 1).append(", ");
            }
        }
        return selectedSeats.toString();
    }

    public String getTime() {
        String timeSlot = "Unselected";
        for (int i = 0; i < togTimeSlots.length; i++) {
            if (togTimeSlots[i].isSelected()) {
                switch (i) {
                    case 0:
                        timeSlot = "10:00AM";
                        break;
                    case 1:
                        timeSlot = "1:00PM";
                        break;
                    case 2:
                        timeSlot = "4:00PM";
                        break;
                    case 3:
                        timeSlot = "7:00PM";
                        break;
                }
                break;
            }
        }
        System.out.println("Selected Time Slot: " + timeSlot);
        return timeSlot;
    }

    public void cancelSelection() {
        System.out.println("Canceling reservation and resetting "
                + "current user selected seats...");
        int selectedTimeSlot = getSelectedTimeSlot();

        // Loop through all seats to reset only the current user's selected seats
        for (int i = 0; i < seats.length; i++) {
            // Only reset the seats that are selected by the user and are not reserved
            if (seats[i].isSelected() && !reservedSeats[selectedTimeSlot][i]) {
                seats[i].setSelected(false);  // Deselect the seat
                seats[i].setIcon(togAvailable);  // Reset the icon to available
                seats[i].setEnabled(true);  // Enable the seat for future selection
            }
        }

        seatCount = 0;  // Reset seat count for the current user
        // Update the seat selection UI text
        txtResult.setText("Cinema 1\n\nTime Slot: Unselected\n\n"
                + "Selected Seat/s: None\n\nTotal Reserved Seat/s: 0");
    }
}
