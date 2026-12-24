package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.bson.Document;
import java.util.List;
import java.util.Optional;

public class PrisonerService {
    private final PrisonerRepository prisonerRepository;

    public PrisonerService() {
        this.prisonerRepository = new PrisonerRepository();
    }

    public void addPrisoner(String prisonerId, String name, ObjectId criminalRecordId, ObjectId chargeSheetId, String crime, String prison, String sentence, String status, String dateIncarcerated, String addedBy) {
        if (prisonerRepository.findByPrisonerId(prisonerId).isPresent()) {
            System.out.println("Prisoner with ID " + prisonerId + " already exists.");
            return;
        }

        Prisoner prisoner = new Prisoner(prisonerId, name, criminalRecordId, chargeSheetId, crime, prison, sentence, status, dateIncarcerated, addedBy);
        prisonerRepository.save(prisoner);
    }

    public List<Prisoner> getAllPrisoners() {
        return prisonerRepository.findAll();
    }

    public Optional<Prisoner> getPrisonerByAppId(String prisonerId) {
        return prisonerRepository.findByPrisonerId(prisonerId);
    }

    public Optional<Prisoner> getPrisonerByObjectId(ObjectId objectId) {
        return prisonerRepository.findById(objectId);

    }

    public List<Prisoner> getPrisonersByCriminalRecordId(ObjectId criminalRecordId) {
        return prisonerRepository.findByField("criminalRecordId", criminalRecordId);
    }

    public List<Prisoner> getPrisonersByChargeSheetId(ObjectId chargeSheetId) {
        return prisonerRepository.findByField("chargeSheetId", chargeSheetId);
    }

    public boolean UpdatePrisoner(String prisonerId, String name, ObjectId criminalRecordId, ObjectId chargeSheetId, String crime, String prison, String sentence, String status, String dateIncarcerated, String addedBy) {
        Optional<Prisoner> optionalPrisoner = prisonerRepository.findByPrisonerId(prisonerId);

        Bson updates = new Document("$set", new Document()
                .append("name", name)
                .append("criminalRecordId", criminalRecordId)
                .append("chargeSheetId", chargeSheetId)
                .append("crime", crime)
                .append("prison", prison)
                .append("sentence", sentence)
                .append("status", status)
                .append("dateIncarcerated", dateIncarcerated)
                .append("addedBy", addedBy));
        if (optionalPrisoner.isPresent()) {
            prisonerRepository.update(optionalPrisoner.get().getId(), updates);
            System.out.println("Prisoner updated successfully");
            return true;
        } else {
            System.out.println("Prisoner not found");
            return false;
        }
    }

    public boolean deletePrisonerByAppId(String prisonerId) {
        Optional<Prisoner> optionalPrisoner = prisonerRepository.findByPrisonerId(prisonerId);
        if (optionalPrisoner.isPresent()) {
            prisonerRepository.deleteById(optionalPrisoner.get().getId());
            System.out.println("Prisoner deleted successfully");
            return true;
        } else {
            System.out.println("Prisoner not found");
            return false;
        }
    }

    public boolean deletePrisonerById(ObjectId id) {
        Optional<Prisoner> optionalPrisoner = prisonerRepository.findById(id);
        if (optionalPrisoner.isPresent()) {
            prisonerRepository.deleteById(id);
            System.out.println("Prisoner deleted successfully");
            return true;
        } else {
            System.out.println("Prisoner not found");
            return false;
        }
    }
}
