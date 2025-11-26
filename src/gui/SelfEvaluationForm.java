package gui;

import model.Evaluation;
import util.EvaluationStorage;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SelfEvaluationForm extends JFrame {

    private JComboBox<String> kpiBox;
    private JComboBox<Integer> scoreBox;
    private JTextArea commentsArea;
    private String employeeId;

    public SelfEvaluationForm(String employeeId) {
        this.employeeId = employeeId;

        setTitle("Self Evaluation");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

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

        add(new JLabel());
        JButton saveBtn = new JButton("Save Evaluation");
        add(saveBtn);

        saveBtn.addActionListener(_ -> saveEvaluation());

        setVisible(true);
    }

    private void saveEvaluation() {
        String kpi = (String) kpiBox.getSelectedItem();
        int score = (int) scoreBox.getSelectedItem();
        String comments = commentsArea.getText().trim();
        String date = LocalDate.now().format(DateTimeFormatter.ISO_DATE);

        Evaluation ev = new Evaluation(employeeId, employeeId, kpi, score, comments, date);
        EvaluationStorage.addEvaluation(ev);

        JOptionPane.showMessageDialog(this, "Self Evaluation saved!");
        commentsArea.setText("");
        kpiBox.setSelectedIndex(0);
        scoreBox.setSelectedIndex(0);
    }
}
