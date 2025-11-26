package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportsPage extends JFrame {

    public ReportsPage(String role, String username) {
        setTitle("Performance Reports");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"Employee ID", "Employee Name", "KPI Title", "Score", "Date"};

        // Example: filtered data based on role/username
        Object[][] data;
        if (role.equalsIgnoreCase("Admin")) {
            data = new Object[][] {
                {"E001", "John Doe", "Sales Target", 85, "2025-07-20"},
                {"E002", "Sarah Lee", "Customer Service", 90, "2025-07-19"},
                {"E003", "Ahmed Khan", "Project Delivery", 78, "2025-07-18"},
            };
        } else if (role.equalsIgnoreCase("Manager")) {
            // For demo, manager sees only two employees
            data = new Object[][] {
                {"E001", "John Doe", "Sales Target", 85, "2025-07-20"},
                {"E002", "Sarah Lee", "Customer Service", 90, "2025-07-19"},
            };
        } else {
            data = new Object[0][0]; // no data for others
        }

        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}


