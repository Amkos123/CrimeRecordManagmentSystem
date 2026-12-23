package edu.repository;
import edu.model.User;
import org.bson.Document;
import org.bson.conversions.Bson;
import java.util.Optional;
public class UserRepository extends BaseRepository<User> {
    private static final String COLLECTION_NAME = "users";
    public UserRepository() {
        super(COLLECTION_NAME, User.class);
    }
    public Optional<User> findByUsername(String username) {
        return findOneByField("username", username);
    }
    public void updatePasswordHash(String username, String newPasswordHash) {
        findByUsername(username).ifPresent(user -> {
            Bson updates = new Document("$set", new Document("passwordHash", newPasswordHash));
            update(user.getId(), updates);
        });
    }
    public void updateRoleAndStatus(String username, String role, boolean active) {
        findByUsername(username).ifPresent(user -> {
            Bson updates = new Document("$set", new Document("role", role).append("active", active));
            update(user.getId(), updates);
        });
    }
}