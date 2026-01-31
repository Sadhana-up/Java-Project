package com.example.complaint.tracker;

public class Complaint {
     private String id;
    private String title;
    private String description;
    private String category;
    private String priority;
    private String status;      // Open, In Progress, Resolved
    private String reporter;
    private String assignedTo;

    public Complaint(String id, String title, String description, String category,
                     String priority, String status, String reporter, String assignedTo) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.reporter = reporter;
        this.assignedTo = assignedTo;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getReporter() { return reporter; }
    public String getAssignedTo() { return assignedTo; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + priority + " | " + status + " | Reporter: " + reporter + " | AssignedTo: " + assignedTo;
    }
}
