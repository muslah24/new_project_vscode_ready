package gui;

import model.Evaluation;
import util.EvaluationStorage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

public class TeamKPIsPage extends JFrame {

    public TeamKPIsPage() {
        setTitle("Team KPIs Summary");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"KPI Title", "Average Score", "Employees Evaluated", "Status"};

        // Load evaluations from storage
        List<Evaluation> evaluations = EvaluationStorage.loadEvaluations();

        // Group evaluations by KPI Title
        Map<String, List<Evaluation>> groupedByKpi = new HashMap<>();
        for (Evaluation eval : evaluations) {
            groupedByKpi.computeIfAbsent(eval.getKpiTitle(), _ -> new ArrayList<>()).add(eval);
        }

        // Prepare data for table
        Object[][] tableData = new Object[groupedByKpi.size()][4];
        int index = 0;
        for (Map.Entry<String, List<Evaluation>> entry : groupedByKpi.entrySet()) {
            String kpiTitle = entry.getKey();
            List<Evaluation> kpiEvals = entry.getValue();

            // Calculate average score
            double avgScore = kpiEvals.stream().mapToInt(Evaluation::getScore).average().orElse(0);

            // Count unique employees evaluated
            long uniqueEmployees = kpiEvals.stream()
                    .map(Evaluation::getEmployeeId)
                    .distinct()
                    .count();

            // Determine status
            String status = avgScore >= 4.0 ? "Good" : "Needs Improvement";

            tableData[index][0] = kpiTitle;
            tableData[index][1] = String.format("%.2f", avgScore);
            tableData[index][2] = uniqueEmployees;
            tableData[index][3] = status;

            index++;
        }

        DefaultTableModel model = new DefaultTableModel(tableData, columns) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // make table read-only
            }
        };

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}

