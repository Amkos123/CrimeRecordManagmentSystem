package edu.service;

import edu.model.ChargeSheet;
import edu.repository.ChargeSheetRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ChargeSheetService {
    private final ChargeSheetRepository chargeSheetRepository;

    public ChargeSheetService() {
        this.chargeSheetRepository = new ChargeSheetRepository();
    }

    public boolean addChargeSheet(String caseNumber, ObjectId criminalRecordId, String criminalName,
                                  String crimeTitle, String charges, String dateFiled,
                                  String status, String filedBy) {
        if (chargeSheetRepository.findByCaseNumber(caseNumber).isPresent()) {
            System.out.println("Charge sheet with case number: " + caseNumber + " already exists.");
            return false;
        }
        ChargeSheet chargeSheet = new ChargeSheet(caseNumber, criminalRecordId, criminalName, crimeTitle, charges, dateFiled, status, filedBy);
        chargeSheetRepository.save(chargeSheet);
        return true;
    }

    public List<ChargeSheet> getAllChargeSheets() {
        return chargeSheetRepository.findAll();
    }

    public Optional<ChargeSheet> getChargeSheetByObjectId(String objectId) {
        return chargeSheetRepository.findById(new ObjectId(objectId));
    }

    public Optional<ChargeSheet> getChargeSheetByCaseNumber(String caseNumber) {
        return chargeSheetRepository.findByCaseNumber(caseNumber);
    }

    public Optional<ChargeSheet> getChargeSheetByCriminalRecordId(String criminalRecordId) {
        return chargeSheetRepository.findOneByField("criminalRecordId", new ObjectId(criminalRecordId));
    }

    public boolean updateChargeSheet(String caseNumber, ObjectId criminalRecordId, String criminalName,
                                      String crimeTitle, String charges, String dateFiled,
                                      String status, String filedBy) {
        Optional<ChargeSheet> optionalChargeSheet = chargeSheetRepository.findByCaseNumber(caseNumber);
        Bson updates = new Document("$set", new Document()
                .append("criminalRecordId", criminalRecordId)
                .append("criminalName", criminalName)
                .append("crimeTitle", crimeTitle)
                .append("charges", charges)
                .append("dateFiled", dateFiled)
                .append("status", status)
                .append("filedBy", filedBy));

        if (optionalChargeSheet.isPresent()) {
            chargeSheetRepository.update(optionalChargeSheet.get().getId(), updates);
            System.out.println("Updated charge sheet with case number: " + caseNumber);
            return true;
        } else {
            System.out.println("Charge sheet with case number: " + caseNumber + " not found.");
            return false;
        }
    }

    public boolean deleteChargeSheet(String caseNumber) {
        Optional<ChargeSheet> optionalChargeSheet = chargeSheetRepository.findByCaseNumber(caseNumber);
        if (optionalChargeSheet.isPresent()) {
            chargeSheetRepository.deleteById(optionalChargeSheet.get().getId());
            System.out.println("Deleted charge sheet with case number: " + caseNumber);
            return true;
        } else {
            System.out.println("Charge sheet with case number: " + caseNumber + " not found.");
            return false;
        }
    }

    public boolean deleteChargeSheetByCaseNumber(String caseNumber) {
        Optional<ChargeSheet> optionalChargeSheet = chargeSheetRepository.findByCaseNumber(caseNumber);
        if (optionalChargeSheet.isPresent()) {
            chargeSheetRepository.deleteById(optionalChargeSheet.get().getId());
            System.out.println("Deleted charge sheet with case number: " + caseNumber);
            return true;
        } else {
            System.out.println("Charge sheet with case number: " + caseNumber + " not found.");
            return false;
        }
    }
}
