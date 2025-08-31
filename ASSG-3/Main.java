import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        while (running) {
            System.out.println("\n📚 Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search by ID");
            System.out.println("6. Search by Name");
            System.out.println("7. Show Statistics");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = scanner.nextLine();

                    System.out.print("Enter Year: ");
                    int year = scanner.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = scanner.nextDouble();
                    scanner.nextLine();

                    Student s = new Student(id, name, branch, year, marks);
                    manager.addStudent(s);
                    break;

                case 2:
                    manager.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    String updateId = scanner.nextLine();
                    manager.updateStudent(updateId, scanner);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    String deleteId = scanner.nextLine();
                    manager.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.print("Enter ID to search: ");
                    String searchId = scanner.nextLine();
                    manager.searchById(searchId);
                    break;

                case 6:
                    System.out.print("Enter name to search: ");
                    String searchName = scanner.nextLine();
                    manager.searchByName(searchName);
                    break;

                case 7:
                    manager.showStatistics();
                    break;

                case 8:
                    running = false;
                    System.out.println("👋 Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid option.");
            }
        }

        scanner.close();
    }
}
