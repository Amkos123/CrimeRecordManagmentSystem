package edu;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;
public class App {
    public static void main(String[] args) {
        MongoDatabase db = MongoDBConnection.getDatabase();
        db.getCollection("test").insertOne(new Document("poruka", "Veza radi"));
        long broj = db.getCollection("test").countDocuments();
        System.out.println("Dokumenata u kolekciji 'test': " + broj);
        String hash = PasswordUtil.hashPassword("1234");
        System.out.println("Hash: " + hash);
        System.out.println("Tacna lozinka: " + PasswordUtil.checkPassword("1234",
                hash));
        System.out.println("Netacna lozinka: " + PasswordUtil.checkPassword("4321",
                hash));
        db.getCollection("test").drop();
        MongoDBConnection.closeConnection();
    }
}

