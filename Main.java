import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HelpRequest[] requests = new HelpRequest[50];
        int total = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT HELPDESK SYSTEM =====");
            System.out.println("1. Submit Academic Request");
            System.out.println("2. Submit Technical Request");
            System.out.println("3. View All Requests");
            System.out.println("4. Update Request Status");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                case 2: {
                    if (total == requests.length) {
                        System.out.println("Helpdesk is full.");
                        break;
                    }

                    System.out.print("Enter student name: ");
                    String name = input.nextLine();
                    System.out.print("Enter your issue: ");
                    String issue = input.nextLine();

                    if (choice == 1) {
                        requests[total] = new AcademicRequest(total + 1, name, issue);
                    } else {
                        requests[total] = new TechnicalRequest(total + 1, name, issue);
                    }

                    total++;
                    System.out.println("Your request has been submitted.");
                    break;
                }

                case 3: {
                    if (total == 0) {
                        System.out.println("No requests are available.");
                    } else {
                        for (int i = 0; i < total; i++) {
                            requests[i].displayDetails();
                        }
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter ticket ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    boolean found = false;

                    for (int i = 0; i < total; i++) {
                        if (requests[i].getTicketId() == id) {
                            System.out.print("Enter new status: ");
                            String status = input.nextLine();
                            requests[i].setStatus(status);
                            System.out.println("Request status updated.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Ticket ID not found.");
                    }
                    break;
                }

                case 5:
                    System.out.println("Thank you for using Student Helpdesk.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        input.close();
    }
}
