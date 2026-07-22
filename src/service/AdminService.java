package service;

import data.DataStore;
import model.Admin;
import model.Complaint;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminService {
    private DataStore dataStore;
    private ComplaintService complaintService;

    public AdminService(DataStore dataStore, ComplaintService complaintService) {
        this.dataStore = dataStore;
        this.complaintService = complaintService;
    }

    public Admin loginAdmin(String username, String password) {
        Admin admin = dataStore.findAdminByUsername(username);
        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }

    public List<Complaint> viewAllComplaints() {
        return complaintService.getAllComplaints();
    }

    public boolean updateComplaintStatus(String complaintId, String status) {
        return complaintService.updateStatus(complaintId, status);
    }

    public Map<String, Integer> getSystemStats() {
        Map<String, Integer> stats = new HashMap<>();
        List<Complaint> allComplaints = dataStore.getComplaints();
        
        int totalUsers = dataStore.getUsers().size();
        int totalComplaints = allComplaints.size();
        int pending = 0;
        int underInvestigation = 0;
        int resolved = 0;
        int rejected = 0;

        for (Complaint c : allComplaints) {
            String status = c.getStatus();
            if ("Pending".equalsIgnoreCase(status)) pending++;
            else if ("Under Investigation".equalsIgnoreCase(status)) underInvestigation++;
            else if ("Resolved".equalsIgnoreCase(status)) resolved++;
            else if ("Rejected".equalsIgnoreCase(status)) rejected++;
        }

        stats.put("Total Users", totalUsers);
        stats.put("Total Complaints", totalComplaints);
        stats.put("Pending", pending);
        stats.put("Under Investigation", underInvestigation);
        stats.put("Resolved", resolved);
        stats.put("Rejected", rejected);

        return stats;
    }
}
