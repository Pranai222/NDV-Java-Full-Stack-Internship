import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    // Database connection details
    private final String url = "jdbc:mysql://sql12.freesqldatabase.com:3306/sql12781504";
    private final String user = "sql12781504";
    private final String password = "nKhJ8VJX2Z";

    private Connection conn;

    // Constructor: Establish connection
    public ContactManager() {
        try {
            // Load MySQL JDBC driver (important!)
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to the database successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found. " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("❌ Connection failed: " + e.getMessage());
        }
    }

    // Add a new contact
    public void addContact(Contact contact) {
        String sql = "INSERT INTO contacts (name, phone_number, email, address) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, contact.getName());
            stmt.setString(2, contact.getPhoneNumber());
            stmt.setString(3, contact.getEmail());
            stmt.setString(4, contact.getAddress());
            stmt.executeUpdate();
            System.out.println("✅ Contact added successfully.");
        } catch (SQLException e) {
            System.err.println("❌ Error adding contact: " + e.getMessage());
        }
    }

    // View all contacts
    public List<Contact> getAllContacts() {
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts ORDER BY id DESC";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                contacts.add(new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error retrieving contacts: " + e.getMessage());
        }
        return contacts;
    }

    // Update contact by ID
    public void updateContact(int id, Contact updatedContact) {
        String sql = "UPDATE contacts SET name=?, phone_number=?, email=?, address=? WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, updatedContact.getName());
            stmt.setString(2, updatedContact.getPhoneNumber());
            stmt.setString(3, updatedContact.getEmail());
            stmt.setString(4, updatedContact.getAddress());
            stmt.setInt(5, id);
            int rows = stmt.executeUpdate();
            System.out.println(rows > 0 ? "✅ Contact updated." : "⚠️ Contact not found.");
        } catch (SQLException e) {
            System.err.println("❌ Error updating contact: " + e.getMessage());
        }
    }

    // Delete contact by ID
    public void deleteContact(int id) {
        String sql = "DELETE FROM contacts WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            System.out.println(rows > 0 ? "✅ Contact deleted." : "⚠️ Contact not found.");
        } catch (SQLException e) {
            System.err.println("❌ Error deleting contact: " + e.getMessage());
        }
    }

    // Search contact by name or phone number
    public List<Contact> searchContacts(String keyword) {
        List<Contact> results = new ArrayList<>();
        String sql = "SELECT * FROM contacts WHERE name LIKE ? OR phone_number LIKE ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                results.add(new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            System.err.println("❌ Search failed: " + e.getMessage());
        }
        return results;
    }
}
