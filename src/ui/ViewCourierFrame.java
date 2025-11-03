package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewCourierFrame extends JFrame {
    JTable table;
    JButton btnBack;

    public ViewCourierFrame() {
        setTitle("View Couriers");
        setSize(700, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        table = new JTable();
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        btnBack = new JButton("Back to Menu");
        add(btnBack, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> {
            if (e.getSource() == btnBack) {
                new MainMenu().setVisible(true);
                dispose();
            }
        });

        loadCouriers();
    }

    private void loadCouriers() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM couriers");

            String[] cols = {"ID", "Sender", "Receiver", "Address", "Weight", "Status", "Date"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("sender_name"),
                    rs.getString("receiver_name"),
                    rs.getString("receiver_address"),
                    rs.getDouble("weight"),
                    rs.getString("status"),
                    rs.getDate("date")
                };
                model.addRow(row);
            }
            table.setModel(model);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }
}