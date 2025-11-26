package gui;

import javax.swing.*;
import java.awt.*;
import gui.KPIForm;

@SuppressWarnings("unused")
public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard - Employee Performance System");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome, Admin!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 10, 10));

        JButton kpiButton = new JButton("Set KPI");
        JButton viewReportsButton = new JButton("View Reports");
        JButton manageUsersButton = new JButton("Manage Users");
        JButton logoutButton = new JButton("Logout");

        // <-- Add this action listener here -->
        kpiButton.addActionListener(_ -> new KPIForm());
        viewReportsButton.addActionListener(e -> new ReportsPage("Admin", "admin"));
        manageUsersButton.addActionListener(e -> new ManageUsersPage());


        buttonPanel.add(kpiButton);
        buttonPanel.add(viewReportsButton);
        buttonPanel.add(manageUsersButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.CENTER);

        logoutButton.addActionListener(_ -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }
}
