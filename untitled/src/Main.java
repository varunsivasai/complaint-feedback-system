import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Complaint> list = new ArrayList<>();

        while (true) {
            System.out.println("\nEnter 1. Raise complaint");
            System.out.println("Enter 2. View all complaints");
            System.out.println("Enter 3. Update status of complaint");
            System.out.println("Enter 4. Exit");
            System.out.print("Enter choice: ");
            int n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    Complaint x = new Complaint();
                    System.out.print("Enter your username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter your problem: ");
                    String problem = sc.nextLine();
                    System.out.print("Enter your phone number: ");
                    String phonenumber = sc.nextLine();
                    x.setUsername(username);
                    x.setProblem(problem);
                    x.setPhno(phonenumber);
                    list.add(x);
                    System.out.println("Complaint raised successfully!");
                    break;

                case 2:
                    if (!list.isEmpty()) {
                        for (Complaint c : list) {
                            System.out.println("\nName: " + c.getUsername());
                            System.out.println("Phone: " + c.getPhno());
                            System.out.println("Status: " + c.getStatus());
                            System.out.println("Problem: " + c.getProblem());
                        }
                    } else {
                        System.out.println("No complaints found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter username to update: ");
                    String selectCustomer = sc.nextLine();
                    int flag = 0;
                    if (!list.isEmpty()) {
                        for (Complaint c : list) {
                            if (c.getUsername().equalsIgnoreCase(selectCustomer)) {
                                System.out.print("Enter new status: ");
                                String updateStatus = sc.nextLine();
                                c.setStatus(updateStatus);
                                flag = 1;
                                System.out.println("Status updated successfully!");

                                break;
                            }
                        }
                    }
                    if (flag == 0) {
                        System.out.println("User not found.");
                    }
                    break;

                case 4:
                    System.out.println("Closing the application...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}
