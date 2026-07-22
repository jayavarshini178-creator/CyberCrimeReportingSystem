import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Complaint {
    private String complaintId;
    private String userId;
    private String userName;
    private String crimeType;
    private String location;
    private String description;
    private String status; // "Pending", "Under Investigation", "Resolved", "Rejected"
    private String timestamp;

    public Complaint(String complaintId, String userId, String userName, String crimeType, String location, String description) {
        this.complaintId = complaintId;
        this.userId = userId;
        this.userName = userName;
        this.crimeType = crimeType;
        this.location = location;
        this.description = description;
        this.status = "Pending";
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = dtf.format(LocalDateTime.now());
    }

    public String getComplaintId() { return complaintId; }
    public String getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getCrimeType() { return crimeType; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format(
            "--------------------------------------------------------------------------------\n" +
            " Complaint ID : %s\n" +
            " Filed By     : %s (User ID: %s)\n" +
            " Crime Type   : %s\n" +
            " Location     : %s\n" +
            " Date & Time  : %s\n" +
            " Status       : %s\n" +
            " Description  : %s\n" +
            "--------------------------------------------------------------------------------",
            complaintId, userName, userId, crimeType, location, timestamp, status, description
        );
    }
}
