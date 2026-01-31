package com.example.complaint.tracker;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("*") // Allow frontend calls from Live Server
@RequestMapping("/complaints")
public class ComplaintController {

    private ComplaintManager manager = new ComplaintManager();

    // GET all complaints
    @GetMapping
    public List<Complaint> getAll() {
        return manager.getAllComplaints();
    }

    // POST a new complaint
    @PostMapping
    public Complaint addComplaint(@RequestBody Complaint c) {
        manager.addComplaint(c.getTitle(), c.getDescription(), c.getCategory(), c.getPriority(), c.getReporter());
        return manager.getAllComplaints().get(manager.getAllComplaints().size() - 1);
    }

    // PUT to update status or assign
    @PutMapping("/{id}/status")
    public Complaint updateStatus(@PathVariable String id, @RequestParam String status) {
        manager.updateStatus(id, status);
        return manager.getAllComplaints().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    @PutMapping("/{id}/assign")
    public Complaint assign(@PathVariable String id, @RequestParam String admin) {
        manager.assignComplaint(id, admin);
        return manager.getAllComplaints().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }
}