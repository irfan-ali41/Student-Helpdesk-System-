public abstract class HelpRequest {
    private int ticketId;
    private String studentName;
    private String issue;
    private String status;

    public HelpRequest(int ticketId, String studentName, String issue) {
        this.ticketId = ticketId;
        this.studentName = studentName;
        this.issue = issue;
        this.status = "Pending";
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getIssue() {
        return issue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract void displayDetails();
}
