package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Courier Management System");
        setSize(400, 300);
        setLayout(new GridLayout(3, 1, 10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnAdd = new JButton("Add Courier");
        JButton btnView = new JButton("View Couriers");
        JButton btnExit = new JButton("Exit");

        add(btnAdd);
        add(btnView);
        add(btnExit);

        btnAdd.addActionListener(this::onAdd);

        btnView.addActionListener(this::onView);

        btnExit.addActionListener(this::onExit);
    }

    private void onAdd(ActionEvent e) {
        new AddCourierFrame().setVisible(true);
        dispose();
    }

    private void onView(ActionEvent e) {
        new ViewCourierFrame().setVisible(true);
        dispose();
    }

    private void onExit(ActionEvent e) {
        System.exit(0);
    }
}