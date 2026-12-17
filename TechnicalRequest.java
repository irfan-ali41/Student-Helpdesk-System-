public class TechnicalRequest extends HelpRequest {

    public TechnicalRequest(int id, String name, String issue) {
        super(id, name, issue);
    }

    @Override
    public void displayDetails() {
        System.out.println("\nRequest Type: Technical");
        System.out.println("Ticket ID: " + getTicketId());
        System.out.println("Student Name: " + getStudentName());
        System.out.println("Issue: " + getIssue());
        System.out.println("Status: " + getStatus());
    }
}
