public class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private boolean isAdmin;

    public User(String userId, String name, String email, String password, String phone, boolean isAdmin) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.isAdmin = isAdmin;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public boolean isAdmin() { return isAdmin; }

    @Override
    public String toString() {
        return String.format("User ID: %-10s | Name: %-20s | Email: %-25s | Phone: %-15s",
                userId, name, email, phone);
    }
}
