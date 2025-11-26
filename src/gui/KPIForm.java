package gui;

import javax.swing.*;
import java.awt.*;

public class KPIForm extends JFrame {

    public KPIForm() {
        setTitle("Set KPI - Admin Panel");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // closes only this window

        JLabel titleLabel = new JLabel("KPI Title:");
        JTextField titleField = new JTextField();

        JLabel descLabel = new JLabel("Description:");
        JTextField descField = new JTextField();

        JLabel deptLabel = new JLabel("Department:");
        String[] departments = {"Sales", "HR", "IT", "Finance"};
        JComboBox<String> deptBox = new JComboBox<>(departments);

        JButton saveButton = new JButton("Save");

        // Add to frame
        add(titleLabel); add(titleField);
        add(descLabel); add(descField);
        add(deptLabel); add(deptBox);
        add(new JLabel()); add(saveButton);

        // Save action
        saveButton.addActionListener(_ -> {
            String title = titleField.getText().trim();
            String desc = descField.getText().trim();
            String dept = (String) deptBox.getSelectedItem();

            if (title.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
            } else {
                JOptionPane.showMessageDialog(this, "KPI saved for " + dept + " department!");
                dispose(); // Close the form
            }
        });

        setVisible(true);
    }
}
