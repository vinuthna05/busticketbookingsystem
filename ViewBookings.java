package com.busbooking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewBookings extends JFrame {

    JTable table;

    public ViewBookings() {

        setTitle("View Bookings");
        setSize(600, 400);

        table = new JTable();
        JScrollPane pane = new JScrollPane(table);
        add(pane);

        loadData();
        setLocationRelativeTo(null);
    }

    private void loadData() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bookings");

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"ID", "Name", "Source", "Destination", "Date", "Seats"}, 0
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("date"),
                        rs.getInt("seats")
                });
            }

            table.setModel(model);

        } catch (SQLException e) {
        }
    }
}