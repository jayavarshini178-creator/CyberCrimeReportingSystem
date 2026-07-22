package service;

import data.DataStore;
import model.Complaint;
import model.User;
import util.IDGenerator;
import util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class ComplaintService {
    private DataStore dataStore;

    public ComplaintService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public Complaint fileComplaint(User user, String crimeType, String location, String description) {
        if (user == null) {
            return null;
        }
        if (!InputValidator.isNotEmpty(crimeType) || !InputValidator.isNotEmpty(location) || !InputValidator.isNotEmpty(description)) {
            return null;
        }

        String complaintId = IDGenerator.generateComplaintId();
        Complaint complaint = new Complaint(
                complaintId,
                user.getUserId(),
                user.getName(),
                crimeType.trim(),
                location.trim(),
                description.trim()
        );

        dataStore.addComplaint(complaint);
        return complaint;
    }

    public List<Complaint> getComplaintsByUser(String userId) {
        List<Complaint> userComplaints = new ArrayList<>();
        for (Complaint c : dataStore.getComplaints()) {
            if (c.getUserId().equalsIgnoreCase(userId)) {
                userComplaints.add(c);
            }
        }
        return userComplaints;
    }

    public List<Complaint> getAllComplaints() {
        return dataStore.getComplaints();
    }

    public Complaint getComplaintById(String complaintId) {
        return dataStore.findComplaintById(complaintId);
    }

    public List<Complaint> searchComplaints(String keyword) {
        List<Complaint> matches = new ArrayList<>();
        if (!InputValidator.isNotEmpty(keyword)) return matches;
        String query = keyword.toLowerCase().trim();

        for (Complaint c : dataStore.getComplaints()) {
            if (c.getComplaintId().toLowerCase().contains(query) ||
                c.getCrimeType().toLowerCase().contains(query) ||
                c.getDescription().toLowerCase().contains(query) ||
                c.getLocation().toLowerCase().contains(query) ||
                c.getUserName().toLowerCase().contains(query)) {
                matches.add(c);
            }
        }
        return matches;
    }

    public boolean deleteComplaint(String complaintId, String userId) {
        Complaint complaint = dataStore.findComplaintById(complaintId);
        if (complaint != null && complaint.getUserId().equalsIgnoreCase(userId)) {
            if ("Pending".equalsIgnoreCase(complaint.getStatus())) {
                return dataStore.getComplaints().remove(complaint);
            }
        }
        return false;
    }

    public boolean updateStatus(String complaintId, String newStatus) {
        Complaint complaint = dataStore.findComplaintById(complaintId);
        if (complaint != null) {
            complaint.setStatus(newStatus);
            return true;
        }
        return false;
    }
}
