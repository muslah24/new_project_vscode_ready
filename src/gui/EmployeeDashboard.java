package gui;

import model.Evaluation;
import util.EvaluationStorage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeDashboard extends JFrame {

    private String employeeId;

    public EmployeeDashboard(String employeeId) {
        this.employeeId = employeeId;

        setTitle("Employee Dashboard - " + employeeId);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        JButton viewKpiBtn = new JButton("View My KPIs");
        JButton selfEvalBtn = new JButton("Self Evaluation");
        JButton viewReportBtn = new JButton("View My Reports");
        JButton logoutBtn = new JButton("Logout");

        add(viewKpiBtn);
        add(selfEvalBtn);
        add(viewReportBtn);
        add(logoutBtn);

        // Show KPI summary
        viewKpiBtn.addActionListener(_ -> showMyKpis());

        // Let employee add self-evaluation
        selfEvalBtn.addActionListener(_ -> openSelfEvaluationForm());

        // Show all past reports
        viewReportBtn.addActionListener(_ -> showMyReports());

        // Logout
        logoutBtn.addActionListener(_ -> {
            new LoginPage().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private void showMyKpis() {
        List<Evaluation> all = EvaluationStorage.loadEvaluations();
        List<Evaluation> mine = all.stream()
                .filter(ev -> ev.getEmployeeId().equals(employeeId))
                .toList();

        if (mine.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No KPIs found for you yet.");
            return;
        }

        StringBuilder sb = new StringBuilder("Your KPIs:\n");
        for (Evaluation ev : mine) {
            sb.append(ev.getKpiTitle()).append(" - Score: ").append(ev.getScore()).append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void openSelfEvaluationForm() {
        new SelfEvaluationForm(employeeId).setVisible(true);
    }

    private void showMyReports() {
        List<Evaluation> all = EvaluationStorage.loadEvaluations();
        List<Evaluation> mine = all.stream()
                .filter(ev -> ev.getEmployeeId().equals(employeeId))
                .toList();

        if (mine.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No reports found.");
            return;
        }

        // Table view
        JFrame reportFrame = new JFrame("My Reports");
        reportFrame.setSize(600, 400);
        reportFrame.setLocationRelativeTo(null);

        String[] columns = {"Date", "KPI", "Score", "Comments"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Evaluation ev : mine) {
            model.addRow(new Object[]{ev.getDate(), ev.getKpiTitle(), ev.getScore(), ev.getComments()});
        }

        JTable table = new JTable(model);
        reportFrame.add(new JScrollPane(table));

        reportFrame.setVisible(true);
    }
}
