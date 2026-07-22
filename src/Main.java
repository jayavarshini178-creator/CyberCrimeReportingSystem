import data.DataStore;
import model.Admin;
import model.Complaint;
import model.User;
import service.AdminService;
import service.ComplaintService;
import service.UserService;
import util.InputValidator;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static DataStore dataStore = new DataStore();
    private static UserService userService = new UserService(dataStore);
    private static ComplaintService complaintService = new ComplaintService(dataStore);
    private static AdminService adminService = new AdminService(dataStore, complaintService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMainMenu();
            System.out.print("Enter choice (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleUserRegistration();
                    break;
                case "2":
                    handleUserLogin();
                    break;
                case "3":
                    handleAdminLogin();
                    break;
                case "4":
                    displayHelpAndInfo();
                    break;
                case "5":
                    running = false;
                    System.out.println("\n================================================================================");
                    System.out.println("   Thank you for using the Cyber Crime Reporting System. Stay safe online!");
                    System.out.println("================================================================================\n");
                    break;
                default:
                    System.out.println("\n[!] Invalid selection. Please enter a number between 1 and 5.\n");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("================================================================================");
        System.out.println("                 CYBER CRIME REPORTING SYSTEM (CCRS)                           ");
        System.out.println("================================================================================");
        System.out.println(" 1. Register New User Account");
        System.out.println(" 2. User Login");
        System.out.println(" 3. Admin Login");
        System.out.println(" 4. Cyber Crime Safety & Portal Info");
        System.out.println(" 5. Exit System");
        System.out.println("================================================================================");
    }

    // =========================================================================
    // USER FLOWS
    // =========================================================================

    private static void handleUserRegistration() {
        System.out.println("\n--- [ USER REGISTRATION ] ---");
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Password (min 4 chars): ");
        String password = scanner.nextLine().trim();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();

        String result = userService.registerUser(name, email, password, phone);
        System.out.println("\n" + result + "\n");
    }

    private static void handleUserLogin() {
        System.out.println("\n--- [ USER LOGIN ] ---");
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();

        User user = userService.loginUser(email, password);
        if (user != null) {
            System.out.println("\n[+] Login successful! Welcome back, " + user.getName() + ".\n");
            runUserDashboard(user);
        } else {
            System.out.println("\n[!] Invalid email or password. Please try again.\n");
        }
    }

    private static void runUserDashboard(User user) {
        boolean inUserMenu = true;
        while (inUserMenu) {
            System.out.println("================================================================================");
            System.out.println("                    USER DASHBOARD | Welcome, " + user.getName());
            System.out.println("================================================================================");
            System.out.println(" 1. File a New Cyber Crime Complaint");
            System.out.println(" 2. View My Filed Complaints");
            System.out.println(" 3. Search Complaint by ID / Keyword");
            System.out.println(" 4. Withdraw/Delete Pending Complaint");
            System.out.println(" 5. View My Account Profile");
            System.out.println(" 6. Logout to Main Menu");
            System.out.println("================================================================================");
            System.out.print("Enter choice (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    fileComplaintFlow(user);
                    break;
                case "2":
                    viewUserComplaintsFlow(user);
                    break;
                case "3":
                    searchComplaintFlow();
                    break;
                case "4":
                    withdrawComplaintFlow(user);
                    break;
                case "5":
                    displayUserProfile(user);
                    break;
                case "6":
                    inUserMenu = false;
                    System.out.println("\n[+] Logged out successfully.\n");
                    break;
                default:
                    System.out.println("\n[!] Invalid selection. Enter 1-6.\n");
            }
        }
    }

    private static void fileComplaintFlow(User user) {
        System.out.println("\n--- [ FILE NEW COMPLAINT ] ---");
        System.out.println("Select Crime Type:");
        System.out.println(" 1. Online Financial Fraud / Scams");
        System.out.println(" 2. Identity Theft & Impersonation");
        System.out.println(" 3. Cyber Stalking / Harassment");
        System.out.println(" 4. Hacking & Unauthorized Access");
        System.out.println(" 5. Phishing / Malicious Software");
        System.out.println(" 6. Other Cyber Crime");
        System.out.print("Select type (1-6): ");
        String typeChoice = scanner.nextLine().trim();

        String crimeType;
        switch (typeChoice) {
            case "1": crimeType = "Online Financial Fraud / Scams"; break;
            case "2": crimeType = "Identity Theft & Impersonation"; break;
            case "3": crimeType = "Cyber Stalking / Harassment"; break;
            case "4": crimeType = "Hacking & Unauthorized Access"; break;
            case "5": crimeType = "Phishing / Malicious Software"; break;
            default: crimeType = "Other Cyber Crime"; break;
        }

        System.out.print("Enter Incident Location / Website URL / Platform: ");
        String location = scanner.nextLine().trim();

        System.out.print("Enter Detailed Description of the Incident: ");
        String description = scanner.nextLine().trim();

        Complaint complaint = complaintService.fileComplaint(user, crimeType, location, description);
        if (complaint != null) {
            System.out.println("\n[+] Complaint filed successfully!");
            System.out.println("[+] Generated Complaint ID: " + complaint.getComplaintId());
            System.out.println("[+] Current Status: " + complaint.getStatus() + "\n");
        } else {
            System.out.println("\n[!] Failed to file complaint. Please ensure all fields are filled.\n");
        }
    }

    private static void viewUserComplaintsFlow(User user) {
        System.out.println("\n--- [ MY FILED COMPLAINTS ] ---");
        List<Complaint> complaints = complaintService.getComplaintsByUser(user.getUserId());
        if (complaints.isEmpty()) {
            System.out.println("No complaints filed yet.\n");
        } else {
            for (Complaint c : complaints) {
                System.out.println(c);
            }
            System.out.println();
        }
    }

    private static void withdrawComplaintFlow(User user) {
        System.out.println("\n--- [ WITHDRAW COMPLAINT ] ---");
        System.out.print("Enter Complaint ID to withdraw: ");
        String complaintId = scanner.nextLine().trim();

        boolean success = complaintService.deleteComplaint(complaintId, user.getUserId());
        if (success) {
            System.out.println("\n[+] Complaint " + complaintId + " has been successfully withdrawn.\n");
        } else {
            System.out.println("\n[!] Unable to withdraw complaint. Ensure the ID is correct and status is 'Pending'.\n");
        }
    }

    private static void displayUserProfile(User user) {
        System.out.println("\n--- [ USER PROFILE ] ---");
        System.out.println(" User ID  : " + user.getUserId());
        System.out.println(" Name     : " + user.getName());
        System.out.println(" Email    : " + user.getEmail());
        System.out.println(" Phone    : " + user.getPhone());
        System.out.println("-------------------------\n");
    }

    // =========================================================================
    // ADMIN FLOWS
    // =========================================================================

    private static void handleAdminLogin() {
        System.out.println("\n--- [ ADMIN LOGIN ] ---");
        System.out.print("Enter Admin Username (default: admin): ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter Admin Password (default: admin123): ");
        String password = scanner.nextLine().trim();

        Admin admin = adminService.loginAdmin(username, password);
        if (admin != null) {
            System.out.println("\n[+] Admin authentication successful! Welcome, " + admin.getName() + ".\n");
            runAdminDashboard(admin);
        } else {
            System.out.println("\n[!] Invalid admin credentials.\n");
        }
    }

    private static void runAdminDashboard(Admin admin) {
        boolean inAdminMenu = true;
        while (inAdminMenu) {
            System.out.println("================================================================================");
            System.out.println("                   ADMIN DASHBOARD | Logged in as: " + admin.getName());
            System.out.println("================================================================================");
            System.out.println(" 1. View All Complaints");
            System.out.println(" 2. Update Complaint Investigation Status");
            System.out.println(" 3. Search Complaint by ID / Keyword");
            System.out.println(" 4. View System Summary Statistics");
            System.out.println(" 5. Logout to Main Menu");
            System.out.println("================================================================================");
            System.out.print("Enter choice (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewAllComplaintsAdmin();
                    break;
                case "2":
                    updateComplaintStatusAdmin();
                    break;
                case "3":
                    searchComplaintFlow();
                    break;
                case "4":
                    viewSystemStatsAdmin();
                    break;
                case "5":
                    inAdminMenu = false;
                    System.out.println("\n[+] Admin logged out successfully.\n");
                    break;
                default:
                    System.out.println("\n[!] Invalid selection. Enter 1-5.\n");
            }
        }
    }

    private static void viewAllComplaintsAdmin() {
        System.out.println("\n--- [ ALL FILED COMPLAINTS ] ---");
        List<Complaint> complaints = adminService.viewAllComplaints();
        if (complaints.isEmpty()) {
            System.out.println("No complaints in system.\n");
        } else {
            for (Complaint c : complaints) {
                System.out.println(c);
            }
            System.out.println();
        }
    }

    private static void updateComplaintStatusAdmin() {
        System.out.println("\n--- [ UPDATE COMPLAINT STATUS ] ---");
        System.out.print("Enter Complaint ID to update: ");
        String complaintId = scanner.nextLine().trim();

        Complaint complaint = complaintService.getComplaintById(complaintId);
        if (complaint == null) {
            System.out.println("\n[!] Complaint ID not found.\n");
            return;
        }

        System.out.println("Current Status: " + complaint.getStatus());
        System.out.println("Select New Status:");
        System.out.println(" 1. Pending");
        System.out.println(" 2. Under Investigation");
        System.out.println(" 3. Resolved");
        System.out.println(" 4. Rejected");
        System.out.print("Choice (1-4): ");
        String choice = scanner.nextLine().trim();

        String newStatus;
        switch (choice) {
            case "1": newStatus = "Pending"; break;
            case "2": newStatus = "Under Investigation"; break;
            case "3": newStatus = "Resolved"; break;
            case "4": newStatus = "Rejected"; break;
            default:
                System.out.println("\n[!] Invalid status option.\n");
                return;
        }

        boolean updated = adminService.updateComplaintStatus(complaintId, newStatus);
        if (updated) {
            System.out.println("\n[+] Status for Complaint " + complaintId + " updated to: " + newStatus + "\n");
        } else {
            System.out.println("\n[!] Failed to update status.\n");
        }
    }

    private static void viewSystemStatsAdmin() {
        System.out.println("\n--- [ SYSTEM OVERVIEW & STATISTICS ] ---");
        Map<String, Integer> stats = adminService.getSystemStats();
        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.printf(" %-22s : %d\n", entry.getKey(), entry.getValue());
        }
        System.out.println("-----------------------------------------\n");
    }

    // =========================================================================
    // COMMON HELPERS
    // =========================================================================

    private static void searchComplaintFlow() {
        System.out.println("\n--- [ SEARCH COMPLAINTS ] ---");
        System.out.print("Enter Search Term (ID / Crime Type / Keyword / User Name): ");
        String keyword = scanner.nextLine().trim();

        List<Complaint> results = complaintService.searchComplaints(keyword);
        if (results.isEmpty()) {
            System.out.println("\nNo complaints matching '" + keyword + "' found.\n");
        } else {
            System.out.println("\n[+] Found " + results.size() + " matching complaint(s):");
            for (Complaint c : results) {
                System.out.println(c);
            }
            System.out.println();
        }
    }

    private static void displayHelpAndInfo() {
        System.out.println("\n================================================================================");
        System.out.println("               ABOUT CYBER CRIME REPORTING SYSTEM (CCRS)                       ");
        System.out.println("================================================================================");
        System.out.println(" The Cyber Crime Reporting System provides a digital console platform to report,");
        System.out.println(" track, and investigate cybercrimes.");
        System.out.println();
        System.out.println(" Key Features:");
        System.out.println("   - Secure User Registration & Authentication");
        System.out.println("   - Simple Complaint Filing with Categories & Instant Tracking IDs");
        System.out.println("   - User Dashboard to Monitor Complaint Progress");
        System.out.println("   - Admin Portal to Manage & Update Investigation Statuses");
        System.out.println("   - In-Memory Data Storage using Java Collections");
        System.out.println();
        System.out.println(" Admin Default Credentials:");
        System.out.println("   Username : admin");
        System.out.println("   Password : admin123");
        System.out.println("================================================================================\n");
    }
}