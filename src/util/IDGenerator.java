package util;

public class IDGenerator {
    private static int userCounter = 1002;
    private static int complaintCounter = 1002;

    public static synchronized String generateUserId() {
        return "USR" + (userCounter++);
    }

    public static synchronized String generateComplaintId() {
        return "CMP" + (complaintCounter++);
    }
}
