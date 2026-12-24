package edu.repository;

import edu.model.ChargeSheet;
import org.bson.types.ObjectId;

import java.util.Optional;

public class ChargeSheetRepository extends BaseRepository<ChargeSheet> {
    private static final String COLLECTION_NAME = "charge_sheets";

    public ChargeSheetRepository() {
        super(COLLECTION_NAME, ChargeSheet.class);
    }
    public Optional<ChargeSheet> findByCaseNumber(String caseNumber) {
        return findOneByField("caseNumber", caseNumber);
    }
}
