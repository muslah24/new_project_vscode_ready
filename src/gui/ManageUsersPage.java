package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageUsersPage extends JFrame {

    private DefaultTableModel userModel;
    private JTable userTable;

    public ManageUsersPage() {
        setTitle("Manage Users");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"User ID", "Username", "Role"};
        Object[][] data = {
            {"U001", "admin", "Admin"},
            {"U002", "manager", "Manager"},
            {"U003", "employee", "Employee"},
        };

        userModel = new DefaultTableModel(data, columns);
        userTable = new JTable(userModel);
        JScrollPane scrollPane = new JScrollPane(userTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton addButton = new JButton("Add User");
        JButton editButton = new JButton("Edit User");
        JButton deleteButton = new JButton("Delete User");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add user
        addButton.addActionListener(_ -> {
            UserForm form = new UserForm(this, "Add User", "", "", "Employee");
            form.setVisible(true);
            if (form.isSaved()) {
                userModel.addRow(new Object[]{form.getUserId(), form.getUsername(), form.getRole()});
            }
        });

        // Edit user
        editButton.addActionListener(_ -> {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a user to edit.");
                return;
            }
            String userId = (String) userModel.getValueAt(selectedRow, 0);
            String username = (String) userModel.getValueAt(selectedRow, 1);
            String role = (String) userModel.getValueAt(selectedRow, 2);

            UserForm form = new UserForm(this, "Edit User", userId, username, role);
            form.setVisible(true);

            if (form.isSaved()) {
                userModel.setValueAt(form.getUserId(), selectedRow, 0);
                userModel.setValueAt(form.getUsername(), selectedRow, 1);
                userModel.setValueAt(form.getRole(), selectedRow, 2);
            }
        });

        // Delete user
        deleteButton.addActionListener(_ -> {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a user to delete.");
                return;
            }
            String username = (String) userModel.getValueAt(selectedRow, 1);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete user '" + username + "'?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                userModel.removeRow(selectedRow);
                JOptionPane.showMessageDialog(this, "User '" + username + "' deleted.");
            }
        });

        setVisible(true);
    }
}
