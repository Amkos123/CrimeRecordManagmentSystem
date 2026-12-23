package edu.service;
import edu.model.CrimeType;
import edu.repository.CrimeRepository;
import edu.model.Crime;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import java.util.List;
import java.util.Optional;

public class CrimeService {
    private final CrimeRepository crimeRepository;
    public CrimeService() {
        this.crimeRepository = new CrimeRepository();
    }

    public Crime addCrime(String crimeId, String title, CrimeType type, String location, String date, String status, Integer XCoordinate, Integer YCoordinate) {
        Crime crime = new Crime(crimeId, title, type, location, date, status, XCoordinate, YCoordinate);

        crimeRepository.save(crime);
        return crime;
    }
    public List<Crime> getAllCrimes() {
        return crimeRepository.findAll();
    }
    public Optional<Crime> getCrimeByAppId(String crimeId) {
        return crimeRepository.findByCrimeId(crimeId);
    }

    public Optional<Crime> getCrimeByObjectId(String objectId) {
        return crimeRepository.findById(new ObjectId(objectId));
    }

    public Optional<Crime> getCrimeByType(CrimeType type) {
        return crimeRepository.findOneByField("type", type);
    }

    public boolean updateCrime(String crimeId, String title, CrimeType type, String location, String date, String status, Integer XCoordinate, Integer YCoordinate) {
        Optional<Crime> optionalCrime = crimeRepository.findByCrimeId(crimeId);

        Bson updates = new Document("$set", new Document()
                .append("title", title)
                .append("type", type)
                .append("location", location)
                .append("date", date)
                .append("status", status)
                .append("XCordinate", XCoordinate)
                .append("YCordinate", YCoordinate));

        if (optionalCrime.isPresent()) {
            crimeRepository.update(optionalCrime.get().getId(), updates);
            System.out.println("Updated crime with crimeId: " + crimeId);
            return true;
        } else {
            System.out.println("Crime with crimeId: " + crimeId + " not found.");
            return false;
        }
    }

    public boolean deleteCrime(String crimeId) {
        Optional<Crime> optionalCrime = crimeRepository.findById(new ObjectId(crimeId));
        if (optionalCrime.isPresent()) {
            crimeRepository.deleteById(optionalCrime.get().getId());
            System.out.println("Deleted crime with objectId: " + crimeId);
            return true;
        } else {
            System.out.println("Crime with objectId: " + crimeId + " not found.");
            return false;
        }
    }

    public boolean deleteCrimeByAppId(String crimeId) {
        Optional<Crime> optionalCrime = crimeRepository.findByCrimeId(crimeId);
        if (optionalCrime.isPresent()) {
            crimeRepository.deleteById(optionalCrime.get().getId());
            System.out.println("Deleted crime with crimeId: " + crimeId);
            return true;
        } else {
            System.out.println("Crime with crimeId: " + crimeId + " not found.");
            return false;
        }
    }

}

