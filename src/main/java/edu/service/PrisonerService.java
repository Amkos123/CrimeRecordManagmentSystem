package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.bson.Document;
import java.util.List;
import java.util.Optional;

public class PrisonerService {
    public PrisonerRepository prisonerRepository;

    public PrisonerService(PrisonerRepository prisonerRepository) {
        this.prisonerRepository = prisonerRepository;
    }
    public boolean addPrisoner(String prisonerId, String name, ObjectId criminalRecordId, ObjectId chargeSheetId, String crime, String prison, String sentence, String status, String dateIncarcerated, String addedBy) {
        if(prisonerRepository.findByPrisonerId(prisonerId).isPresent());
        {
            System.out.println("Prisoner with ID " + prisonerId + " already exists.");
        }
        Prisoner prisoner = new Prisoner(prisonerId, name, criminalRecordId, chargeSheetId, crime, prison, sentence, status, dateIncarcerated, addedBy);
        prisonerRepository.save(prisoner);

        return true;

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
    public Optional<Prisoner> getPrisonerByCriminalRecordId(String criminalRecordId){
        return prisonerRepository.findOneByField("criminalRecordId", criminalRecordId);
    }
    public Optional<Prisoner> getPrisonerByChargeSheetId(String chargeSheetId){
        return prisonerRepository.findOneByField("chargeSheetId", chargeSheetId);
    }
    public boolean UpdatePrisoner(String prisonerId, String name, ObjectId criminalRecordId, ObjectId chargeSheetId, String crime, String prison, String sentence, String status, String dateIncarcerated, String addedBy){
    Optional<Prisoner> optionalPrisoner= prisonerRepository.findByPrisonerId(prisonerId);

    Bson updates=new Document("$set", new Document()
                .append("name",name)
                .append("criminalRecordId", criminalRecordId)
                .append("chargeSheetId", chargeSheetId)
                .append("crime", crime)
                .append("prison", prison)
                .append("sentence", sentence)
                .append("status", status)
                .append("dateIncarcerated", dateIncarcerated)
                .append("addedBy", addedBy));
    if(optionalPrisoner.isPresent())
    {
        prisonerRepository.update(optionalPrisoner.get().getId(), updates);
        System.out.println("Prisoner updated successfully");
        return true;
    }

        else {
        System.out.println("Prisoner not found");
        return false;
    }
}
}
