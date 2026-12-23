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

    public boolean addComplaint(String title, String category, String location, String date, String status, String description, String reportedBy) {
        if(complaintRepository.findOneByField("title", title).isPresent()) {
            System.out.println("Complaint with title: " + title + " already exists.");
            return false;
        }
        Complaint complaint = new Complaint(title, category, location, date, status, description, reportedBy);
        complaintRepository.save(complaint);
        return true;
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(String objectId) {
        return complaintRepository.findById(new ObjectId(objectId));
    }

    public Optional<Complaint> getComplaintByReporter(String reportedBy) {
        return complaintRepository.findOneByField("reportedBy", reportedBy);
    }

    public boolean updateComplaint(String objectId, String title, String category, String location, String date, String status, String description, String reportedBy) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(new ObjectId(objectId));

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

    public boolean deleteComplaint(String objectId) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(new ObjectId(objectId));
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
