package edu.service;
import edu.model.CriminalRecord;
import edu.repository.CriminalRecordRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CriminalRecordService {
    private final CriminalRecordRepository criminalRecordRepository;

    public CriminalRecordService() {
        this.criminalRecordRepository = new CriminalRecordRepository();
    }

    public CriminalRecord addRecord(String recordId, String name, String crime,
                                    int sentenceYears, String gender,
                                    String nationality, String bailStatus,
                                    String jailTerm) {

        CriminalRecord record = new CriminalRecord(recordId, name, crime, sentenceYears, gender, nationality, bailStatus, jailTerm);

        criminalRecordRepository.save(record);
        return record;
    }

   public List<CriminalRecord> getAllRecords() {
        return criminalRecordRepository.findAll();
    }

   public Optional<CriminalRecord> findRecordByAppId(String recordId) {
        return criminalRecordRepository.findByRecordId(recordId);
    }

   public Optional<CriminalRecord> findRecordByObjectId(String objectId) {
        return criminalRecordRepository.findById(new ObjectId(objectId));
    }

   public boolean updateRecord(String recordId, String name, String crime,
                         int sentenceYears, String gender,
                         String nationality, String bailStatus,
                         String jailTerm) {

       Optional<CriminalRecord> optionalRecord = criminalRecordRepository.findByRecordId(recordId);

       Bson updates = new Document("$set", new Document()
                .append("name", name)
                .append("crime", crime)
                .append("sentenceYears", sentenceYears)
                .append("gender", gender)
                .append("nationality", nationality)
                .append("bailStatus", bailStatus)
                .append("jailTerm", jailTerm));

       if (optionalRecord.isPresent()) {
            criminalRecordRepository.update(optionalRecord.get().getId(), updates);
            System.out.println("Updated record with recordId: " + recordId);
            return true;
       } else {
            System.out.println("Record with recordId: " + recordId + " not found.");
            return false;
       }

   }

   public boolean deleteRecordByAppId(String recordId) {
        Optional<CriminalRecord> optionalRecord = criminalRecordRepository.findByRecordId(recordId);
        if (optionalRecord.isPresent()) {
            criminalRecordRepository.deleteById(optionalRecord.get().getId());
            System.out.println("Deleted record with recordId: " + recordId);
            return true;
        } else {
            System.out.println("Record with recordId: " + recordId + " not found.");
            return false;
        }
   }

   public boolean deleteRecord(String objectId) {
       Optional<CriminalRecord> optionalRecord = criminalRecordRepository.findById(new ObjectId(objectId));
       if (optionalRecord.isPresent()) {
           criminalRecordRepository.deleteById(optionalRecord.get().getId());
           System.out.println("Deleted record with ObjectId: " + objectId);
           return true;
       } else {
           System.out.println("Record with ObjectId: " + objectId + " not found.");
           return false;
       }
   }

}
