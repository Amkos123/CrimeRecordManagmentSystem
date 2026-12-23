package edu.repository;

import edu.model.CriminalRecord;

import java.util.Optional;

public class CriminalRecordRepository extends BaseRepository<edu.model.CriminalRecord> {
    private static final String COLLECTION_NAME = "criminal_records";

    public CriminalRecordRepository() {
        super(COLLECTION_NAME, edu.model.CriminalRecord.class);
    }
    public Optional<CriminalRecord> findByRecordId(String recordId) {
       return findOneByField("recordId", recordId);
    }
}
