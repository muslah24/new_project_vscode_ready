package gui;

import javax.swing.*;
import java.awt.*;

public class UserForm extends JDialog {

    private JTextField idField;
    private JTextField usernameField;
    private JComboBox<String> roleBox;
    private boolean saved = false;

    public UserForm(JFrame parent, String title, String userId, String username, String role) {
        super(parent, title, true);
        setSize(300, 220);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("User ID:"));
        idField = new JTextField(userId != null ? userId : "");
        add(idField);

        add(new JLabel("Username:"));
        usernameField = new JTextField(username != null ? username : "");
        add(usernameField);

        add(new JLabel("Role:"));
        String[] roles = {"Admin", "Manager", "Employee"};
        roleBox = new JComboBox<>(roles);
        if (role != null) {
            roleBox.setSelectedItem(role);
        }
        add(roleBox);

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        add(saveButton);
        add(cancelButton);

        saveButton.addActionListener(_ -> {
            if (idField.getText().trim().isEmpty() || usernameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }
            saved = true;
            setVisible(false);
        });

        cancelButton.addActionListener(_ -> {
            saved = false;
            setVisible(false);
        });
    }

    public boolean isSaved() {
        return saved;
    }

    public String getUserId() {
        return idField.getText().trim();
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getRole() {
        return (String) roleBox.getSelectedItem();
    }
}

