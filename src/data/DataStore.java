package data;

import model.Admin;
import model.Complaint;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private List<User> users;
    private List<Complaint> complaints;
    private List<Admin> admins;

    public DataStore() {
        users = new ArrayList<>();
        complaints = new ArrayList<>();
        admins = new ArrayList<>();

        // Seed default Admin user
        admins.add(new Admin("admin", "admin123", "Chief Cyber Inspector"));
        
        // Seed sample user and complaint for testing/demo
        User sampleUser = new User("USR1001", "John Doe", "john@example.com", "pass123", "9876543210");
        users.add(sampleUser);

        Complaint sampleComplaint = new Complaint(
                "CMP1001",
                "USR1001",
                "John Doe",
                "Online Financial Fraud",
                "Mumbai, India",
                "Unauthorized withdrawal of $500 from bank account via phishing link."
        );
        complaints.add(sampleComplaint);
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Complaint> getComplaints() {
        return complaints;
    }

    public List<Admin> getAdmins() {
        return admins;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addComplaint(Complaint complaint) {
        complaints.add(complaint);
    }

    public User findUserByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public User findUserById(String userId) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }

    public Complaint findComplaintById(String complaintId) {
        for (Complaint c : complaints) {
            if (c.getComplaintId().equalsIgnoreCase(complaintId)) {
                return c;
            }
        }
        return null;
    }

    public Admin findAdminByUsername(String username) {
        for (Admin a : admins) {
            if (a.getUsername().equals(username)) {
                return a;
            }
        }
        return null;
    }
}
