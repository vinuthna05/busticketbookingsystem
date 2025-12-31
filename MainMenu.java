package com.busbooking;

import javax.swing.*;

// IMPORTANT: import the other screens

public class MainMenu extends JFrame {

    public MainMenu() {

        setTitle("Bus Ticket Booking - Main Menu");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton bookBtn = new JButton("Book Ticket");
        bookBtn.setBounds(120, 60, 150, 40);
        add(bookBtn);

        JButton viewBtn = new JButton("View Bookings");
        viewBtn.setBounds(120, 130, 150, 40);
        add(viewBtn);

        // OPEN BOOKING WINDOW
        bookBtn.addActionListener(e -> {
            new BookTicket().setVisible(true);
        });

        // OPEN VIEW BOOKINGS WINDOW
        viewBtn.addActionListener(e -> {
            new ViewBookings().setVisible(true);
        });

        setLocationRelativeTo(null);
    }
}