package edu.repository;

import edu.model.Crime;

import java.util.Optional;

public class CrimeRepository extends  BaseRepository<edu.model.Crime> {
    private static final String COLLECTION_NAME = "crimes";

    public CrimeRepository() {
        super(COLLECTION_NAME, edu.model.Crime.class);
    }
    public Optional<Crime> findByCrimeId(String crimeId){
        return findOneByField("crimeId", crimeId);
    }
}
