public class Contact {
    private int id;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;

    // Constructor without ID (for inserting new contacts)
    public Contact(String name, String phoneNumber, String email, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // Constructor with ID (for reading from DB)
    public Contact(int id, String name, String phoneNumber, String email, String address) {
        this(name, phoneNumber, email, address);
        this.id = id;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Phone: %s | Email: %s | Address: %s",
                id, name, phoneNumber, email, address);
    }
}
