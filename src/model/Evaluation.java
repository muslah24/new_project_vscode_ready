package model;

public class Evaluation {
    private String employeeId;
    private String employeeName;
    private String kpiTitle;
    private int score;
    private String comments; // new field
    private String date;

    public Evaluation() {}

    public Evaluation(String employeeId, String employeeName, String kpiTitle, int score, String comments, String date) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.kpiTitle = kpiTitle;
        this.score = score;
        this.comments = comments;
        this.date = date;
    }

    // getters
    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getKpiTitle() { return kpiTitle; }
    public int getScore() { return score; }
    public String getComments() { return comments; }
    public String getDate() { return date; }
}
