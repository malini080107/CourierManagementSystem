package ui;

import db.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.time.LocalDate;

public class AddCourierFrame extends JFrame {
    private JTextField txtSender, txtReceiver, txtAddress, txtWeight;
    private JButton btnAdd, btnBack;

    public AddCourierFrame() {
        setTitle("Add Courier");
        setSize(400, 350);
        setLayout(new GridLayout(6, 2, 10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        add(new JLabel("Sender Name:"));
        txtSender = new JTextField();
        add(txtSender);

        add(new JLabel("Receiver Name:"));
        txtReceiver = new JTextField();
        add(txtReceiver);

        add(new JLabel("Receiver Address:"));
        txtAddress = new JTextField();
        add(txtAddress);

        add(new JLabel("Weight (kg):"));
        txtWeight = new JTextField();
        add(txtWeight);

        btnAdd = new JButton("Add Courier");
        btnBack = new JButton("Back");

        add(btnAdd);
        add(btnBack);

        btnAdd.addActionListener(this::addCourier);
        btnBack.addActionListener(this::handleBack);
    }

    private void addCourier() {
        try {
            String sender = txtSender.getText();
            String receiver = txtReceiver.getText();
            String address = txtAddress.getText();
            double weight = Double.parseDouble(txtWeight.getText());
            String date = LocalDate.now().toString();

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO couriers(sender_name,receiver_name,receiver_address,weight,status,date) VALUES (?,?,?,?,?,?)");
            ps.setString(1, sender);
            ps.setString(2, receiver);
            ps.setString(3, address);
            ps.setDouble(4, weight);
            ps.setString(5, "Created");
            ps.setString(6, date);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Courier Added Successfully!");
            txtSender.setText(""); txtReceiver.setText(""); txtAddress.setText(""); txtWeight.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void addCourier(ActionEvent e) {
        addCourier();
    }

    private void handleBack(ActionEvent e) {
        new MainMenu().setVisible(true);
        dispose();
    }
}
