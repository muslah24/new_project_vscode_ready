package gui;

import model.Evaluation;
import util.EvaluationStorage;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EvaluateEmployeesForm extends JFrame {

    private JTextField employeeIdField;
    private JTextField employeeNameField;
    private JComboBox<String> kpiBox;
    private JComboBox<Integer> scoreBox;
    private JTextArea commentsArea;

     // Default constructor (optional)
    public EvaluateEmployeesForm() {
        initializeComponents();
    }

    // NEW constructor with employee ID and Name
    public EvaluateEmployeesForm(String empId, String empName) {
        initializeComponents();
        employeeIdField.setText(empId);
        employeeIdField.setEditable(false); // prevent editing
        employeeNameField.setText(empName);
        employeeNameField.setEditable(false);
    }
    // Common UI initialization method
    private void initializeComponents() {
        setTitle("Evaluate Employees");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Components
        add(new JLabel("Employee ID:"));
        employeeIdField = new JTextField();
        add(employeeIdField);

        add(new JLabel("Employee Name:"));
        employeeNameField = new JTextField();
        add(employeeNameField);

        add(new JLabel("KPI Title:"));
        String[] kpis = {"Sales Target", "Customer Service", "Project Delivery", "Quality Assurance"};
        kpiBox = new JComboBox<>(kpis);
        add(kpiBox);

        add(new JLabel("Score (1-5):"));
        Integer[] scores = {1, 2, 3, 4, 5};
        scoreBox = new JComboBox<>(scores);
        add(scoreBox);

        add(new JLabel("Comments:"));
        commentsArea = new JTextArea(3, 20);
        add(new JScrollPane(commentsArea));

        add(new JLabel()); // empty cell

        JButton saveButton = new JButton("Save Evaluation");
        add(saveButton);

        saveButton.addActionListener(_ -> saveEvaluation());

        setVisible(true);
    }

    private void saveEvaluation() {
    String empId = employeeIdField.getText().trim();
    String empName = employeeNameField.getText().trim();
    String kpiTitle = (String) kpiBox.getSelectedItem();
    int score = (int) scoreBox.getSelectedItem();
    String comments = commentsArea.getText().trim();  // get from text area

    if (empId.isEmpty() || empName.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill Employee ID and Name.", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Current date
    String date = LocalDate.now().format(DateTimeFormatter.ISO_DATE);

    // Assuming you add 'comments' field to Evaluation class (if not, skip it)
    Evaluation evaluation = new Evaluation(empId, empName, kpiTitle, score, comments, date);

    EvaluationStorage.addEvaluation(evaluation);

    JOptionPane.showMessageDialog(this, "Evaluation saved successfully!");

    // Clear form
    employeeIdField.setText("");
    employeeNameField.setText("");
    kpiBox.setSelectedIndex(0);
    scoreBox.setSelectedIndex(0);
    commentsArea.setText("");
}

}
