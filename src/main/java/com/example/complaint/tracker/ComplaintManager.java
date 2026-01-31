package com.example.complaint.tracker;

import java.util.ArrayList;
import java.util.List;

public class ComplaintManager {
    private List<Complaint> complaints;
    private static int idCounter = 1;

    public ComplaintManager() {
        complaints = new ArrayList<>();
    }

    // Generate unique ID
    public static String generateID() {
        return "C" + String.format("%03d", idCounter++);
    }

    // Add a complaint
    public void addComplaint(String title, String description, String category, String priority, String reporter) {
        Complaint c = new Complaint(generateID(), title, description, category, priority, "Open", reporter, "");
        complaints.add(c);
    }

    // Get all complaints
    public List<Complaint> getAllComplaints() {
        return complaints;
    }

    // Assign complaint to admin
    public boolean assignComplaint(String id, String adminName) {
        for (Complaint c : complaints) {
            if (c.getId().equals(id)) {
                c.setAssignedTo(adminName);
                return true;
            }
        }
        return false;
    }

    // Update status
    public boolean updateStatus(String id, String newStatus) {
        for (Complaint c : complaints) {
            if (c.getId().equals(id)) {
                c.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    // Get complaints by reporter 
    public List<Complaint> getByReporter(String reporter) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints) {
            if (c.getReporter().equalsIgnoreCase(reporter)) {
                result.add(c);
            }
        }
        return result;
    }

    // Optional: print all complaints (for console testing)
    public void printAll() {
        for (Complaint c : complaints) {
            System.out.println(c);
        }
    }


    
}

