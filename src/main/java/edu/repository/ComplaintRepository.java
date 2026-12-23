package edu.repository;

import edu.model.Complaint;

public class ComplaintRepository extends BaseRepository<Complaint> {
    private static final String COLLECTION_NAME = "complaints";
    public ComplaintRepository() {
        super(COLLECTION_NAME, Complaint.class);
    }
    
}
