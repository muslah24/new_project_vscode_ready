package gui;

import javax.swing.*;
import java.awt.*;

public class ManagerDashboard extends JFrame {

    public ManagerDashboard() {
        setTitle("Manager Dashboard - Employee Performance System");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome, Manager!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        JButton evaluateButton = new JButton("Evaluate Employees");
        JButton viewReportsButton = new JButton("View Reports");
        JButton teamKPIButton = new JButton("Team KPIs");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(evaluateButton);
        buttonPanel.add(viewReportsButton);
        buttonPanel.add(teamKPIButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Button actions
        evaluateButton.addActionListener(_ -> new EvaluateEmployeesForm());


        viewReportsButton.addActionListener(_ -> {
            new ReportsPage("manager", "manager");
        });

        teamKPIButton.addActionListener(_ -> {
            new TeamKPIsPage();
        });

        logoutButton.addActionListener(_ -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }
}
