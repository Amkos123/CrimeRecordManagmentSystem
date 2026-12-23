package edu.repository;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import edu.MongoDBConnection;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static com.mongodb.client.model.Filters.eq;
public abstract class BaseRepository<T> {
    protected final MongoCollection<T> collection;
    protected final MongoDatabase database;
    public BaseRepository(String collectionName, Class<T> clazz) {
        this.database = MongoDBConnection.getDatabase();
        this.collection = database.getCollection(collectionName, clazz);
        System.out.println("Initialized repository for collection: " +
                collectionName);
    }
    public void save(T entity) {
        collection.insertOne(entity);
    }
    public Optional<T> findById(ObjectId id) {
        return Optional.ofNullable(collection.find(eq("_id", id)).first());
    }
    public List<T> findAll() {
        return collection.find().into(new ArrayList<>());
    }
    public void update(ObjectId id, Bson updates) {
        collection.updateOne(eq("_id", id), updates);
    }
    public void deleteById(ObjectId id) {
        collection.deleteOne(eq("_id", id));
    }
    public Optional<T> findOneByField(String fieldName, Object value) {
        return Optional.ofNullable(collection.find(eq(fieldName, value)).first());
    }
    public List<T> findByField(String fieldName, Object value) {
        return collection.find(eq(fieldName, value)).into(new ArrayList<>());
    }
}
