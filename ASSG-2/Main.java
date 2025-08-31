import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Contact Book ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contacts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    if (!phone.matches("\\d+")) {
                        System.out.println("Invalid phone number!");
                        break;
                    }

                    if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                        System.out.println("Invalid email format!");
                        break;
                    }

                    manager.addContact(new Contact(name, phone, email, address));
                }

                case 2 -> {
                    List<Contact> contacts = manager.getAllContacts();
                    contacts.forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("Enter Contact ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    System.out.print("New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("New Email: ");
                    String email = sc.nextLine();
                    System.out.print("New Address: ");
                    String address = sc.nextLine();

                    manager.updateContact(id, new Contact(name, phone, email, address));
                }

                case 4 -> {
                    System.out.print("Enter Contact ID to delete: ");
                    int id = sc.nextInt();
                    manager.deleteContact(id);
                }

                case 5 -> {
                    System.out.print("Search by name or phone: ");
                    String keyword = sc.nextLine();
                    List<Contact> results = manager.searchContacts(keyword);
                    results.forEach(System.out::println);
                }

                case 6 -> {
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
