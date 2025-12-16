package dam.saruman.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import dam.saruman.entity.Enemigo;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Este repositorio permite gestionar la conexion y las operaciones CRUD
 * con la base de datos de MongoDB
 */
public class EnemyRepository {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017/";
    private static final String DATABASE_NAME = "mydb";
    private static final String COLLECTION_NAME = "enemigos";

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public EnemyRepository() {
        connect();
    }

    /**
     * Establece la conexión con MongoDB
     */
    private void connect() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            collection = database.getCollection(COLLECTION_NAME);
            System.out.println("Conexión a MongoDB establecida correctamente");
        } catch (Exception e) {
            System.err.println("Error al conectar con MongoDB: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtiene todos los enemigos de la colección
     * @return Lista de todos los enemigos
     */
    public List<Enemigo> getAllEnemigos() {
        List<Enemigo> enemigos = new ArrayList<>();
        try {
            for (Document doc : collection.find()) {
                Enemigo enemigo = new Enemigo();
                enemigo.setId(doc.getObjectId("_id").toString());
                enemigo.setNombre(doc.getString("nombre"));
                enemigo.setGenero(doc.getString("genero"));
                enemigo.setPais_origen(doc.getString("pais_origen"));
                enemigo.setNivel_amenaza(doc.getInteger("nivel_amenaza", 0));
                enemigo.setActivo(doc.getBoolean("activo", false));
                enemigo.set_class(doc.getString("_class"));
                enemigos.add(enemigo);
            }
        } catch (Exception e) {
            System.err.println("Error al obtener enemigos: " + e.getMessage());
            e.printStackTrace();
        }
        return enemigos;
    }

    /**
     * Cierra la conexión con MongoDB
     */
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Conexión a MongoDB cerrada");
        }
    }
}
