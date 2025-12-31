package com.busbooking;

import javax.swing.*;

public class Login extends JFrame {

    private final JTextField userField;
    private final JPasswordField passField;

    public Login() {

        setTitle("Bus Ticket Booking - Login");
        setSize(350, 250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 40, 100, 30);
        add(userLabel);

        // Username Field
        userField = new JTextField();
        userField.setBounds(130, 40, 150, 30);
        add(userField);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 90, 100, 30);
        add(passLabel);

        // Password Field
        passField = new JPasswordField();
        passField.setBounds(130, 90, 150, 30);
        add(passField);

        // Login Button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(110, 140, 120, 30);
        add(loginBtn);

        // Action Listener
        loginBtn.addActionListener(e -> checkLogin());

        setLocationRelativeTo(null);
    }

    private void checkLogin() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("123")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            new MainMenu().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}