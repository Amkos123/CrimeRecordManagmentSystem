package edu.service;

import edu.model.Complaint;
import edu.repository.ComplaintRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ComplaintService {
    private final ComplaintRepository complaintRepository;

    public ComplaintService() {
        this.complaintRepository = new ComplaintRepository();
    }

    public void addComplaint(String title, String category, String location, String date, String status, String description, String reportedBy) {
        if(complaintRepository.findOneByField("title", title).isPresent()) {
            System.out.println("Complaint with title: " + title + " already exists.");
        return;}
        Complaint complaint = new Complaint(title, category, location, date, status, description, reportedBy);
        complaintRepository.save(complaint);

    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(ObjectId objectId) {
        return complaintRepository.findById(objectId);
    }

    public List<Complaint> getComplaintsByReporter(String reportedBy) {
        return complaintRepository.findByField("reportedBy", reportedBy);
    }

    public boolean updateComplaint(ObjectId objectId, String title, String category, String location, String date, String status, String description, String reportedBy) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(objectId);

        Bson updates = new Document("$set", new Document()
                .append("title", title)
                .append("category", category)
                .append("location", location)
                .append("date", date)
                .append("status", status)
                .append("description", description)
                .append("reportedBy", reportedBy));

        if (optionalComplaint.isPresent()) {
            complaintRepository.update(optionalComplaint.get().getId(), updates);
            System.out.println("Updated complaint with objectId: " + objectId);
            return true;
        } else {
            System.out.println("Complaint with objectId: " + objectId + " not found.");
            return false;
        }
    }

    public boolean deleteComplaint(ObjectId objectId) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(objectId);
        if (optionalComplaint.isPresent()) {
            complaintRepository.deleteById(optionalComplaint.get().getId());
            System.out.println("Deleted complaint with objectId: " + objectId);
            return true;
        } else {
            System.out.println("Complaint with objectId: " + objectId + " not found.");
            return false;
        }
    }
}
