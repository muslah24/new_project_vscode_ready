package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeePortfolio extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton evaluateButton;

    public EmployeePortfolio() {
        setTitle("Employee Portfolio");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"Employee ID", "Employee Name", "Department"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        tableModel.addRow(new Object[]{"E001", "Alice", "Sales"});
        tableModel.addRow(new Object[]{"E002", "Bob", "Marketing"});
        tableModel.addRow(new Object[]{"E003", "Charlie", "IT"});

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        evaluateButton = new JButton("Evaluate Employee");
        add(evaluateButton, BorderLayout.SOUTH);

        evaluateButton.addActionListener(_ -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an employee!");
            } else {
                String empId = tableModel.getValueAt(selectedRow, 0).toString();
                String empName = tableModel.getValueAt(selectedRow, 1).toString();
                new EvaluateEmployeesForm(empId, empName).setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeePortfolio().setVisible(true));
    }
}

