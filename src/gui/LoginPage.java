package gui;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;

    public LoginPage() {
        setTitle("Employee Performance System - Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Components
        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JLabel roleLabel = new JLabel("Select Role:");
        String[] roles = {"Admin", "Manager", "Employee"};
        roleBox = new JComboBox<>(roles);

        JButton loginButton = new JButton("Login");

        // Add components to frame
        add(userLabel);
        add(usernameField);

        add(passLabel);
        add(passwordField);

        add(roleLabel);
        add(roleBox);

        add(new JLabel()); // empty cell
        add(loginButton);

        // Button action
        loginButton.addActionListener(_ -> handleLogin());

        setVisible(true);
    }

    private void handleLogin() {
    String username = usernameField.getText().trim();
    String password = String.valueOf(passwordField.getPassword()).trim();
    String role = ((String) roleBox.getSelectedItem()).trim();

    System.out.println("Username: '" + username + "'");
    System.out.println("Password: '" + password + "'");
    System.out.println("Role: '" + role + "'");

    if (username.equals("admin") && password.equals("admin123") && role.equalsIgnoreCase("Admin")) {
        JOptionPane.showMessageDialog(this, "Welcome Admin!");
        new AdminDashboard(); // open admin window
        dispose(); // close login window
        // Open admin dashboard here
    } else if (username.equals("manager") && password.equals("manager123") && role.equalsIgnoreCase("Manager")) {
        JOptionPane.showMessageDialog(this, "Welcome Manager!");
        new ManagerDashboard();
        dispose();
        // Open manager dashboard here
    } else if (username.equals("employee") && password.equals("employee123") && role.equalsIgnoreCase("Employee")) {
        JOptionPane.showMessageDialog(this, "Welcome Employee!");
        new EmployeeDashboard(username); // open employee dashboard
        dispose();
        // Open employee dashboard here
    } else {
        JOptionPane.showMessageDialog(this, "Invalid credentials or role.", "Login Failed", JOptionPane.ERROR_MESSAGE);
    }
}


    // Entry point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
