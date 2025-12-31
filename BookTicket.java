package com.busbooking;

import java.awt.HeadlessException;
import javax.swing.*;
import java.sql.*;

public class BookTicket extends JFrame {

    JTextField nameField, dateField, seatsField;
    JComboBox<String> sourceBox, destBox;

    public BookTicket() {

        setTitle("Book Bus Ticket");
        setSize(400, 350);
        setLayout(null);

        JLabel name = new JLabel("Name:");
        name.setBounds(30, 40, 120, 30);
        add(name);

        nameField = new JTextField();
        nameField.setBounds(150, 40, 180, 30);
        add(nameField);

        JLabel source = new JLabel("Source:");
        source.setBounds(30, 90, 120, 30);
        add(source);

        sourceBox = new JComboBox<>(new String[]{"Hyderabad", "Mumbai", "Chennai", "Bangalore"});
        sourceBox.setBounds(150, 90, 180, 30);
        add(sourceBox);

        JLabel dest = new JLabel("Destination:");
        dest.setBounds(30, 140, 120, 30);
        add(dest);

        destBox = new JComboBox<>(new String[]{"Hyderabad", "Mumbai", "Chennai", "Bangalore"});
        destBox.setBounds(150, 140, 180, 30);
        add(destBox);

        JLabel date = new JLabel("Date:");
        date.setBounds(30, 190, 120, 30);
        add(date);

        dateField = new JTextField();
        dateField.setBounds(150, 190, 180, 30);
        add(dateField);

        JLabel seats = new JLabel("Seats:");
        seats.setBounds(30, 240, 120, 30);
        add(seats);

        seatsField = new JTextField();
        seatsField.setBounds(150, 240, 180, 30);
        add(seatsField);

        JButton bookBtn = new JButton("Book Ticket");
        bookBtn.setBounds(120, 280, 150, 30);
        add(bookBtn);

        bookBtn.addActionListener(e -> bookTicket());

        setLocationRelativeTo(null);
    }

    private void bookTicket() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO bookings(name,source,destination,date,seats) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, nameField.getText());
            pst.setString(2, sourceBox.getSelectedItem().toString());
            pst.setString(3, destBox.getSelectedItem().toString());
            pst.setString(4, dateField.getText());
            pst.setInt(5, Integer.parseInt(seatsField.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Ticket Booked Successfully!");

        } catch (HeadlessException | NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        BookTicket bt = new BookTicket();
        bt.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bt.setVisible(true);
    });
}
}
