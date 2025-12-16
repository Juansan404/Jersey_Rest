package dam.saruman.controller;

import dam.saruman.entity.Enemigo;
import dam.saruman.repository.EnemyRepository;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/enemigos")
public class EnemyController {

    private EnemyRepository repository;

    public EnemyController() {
        this.repository = new EnemyRepository();
    }

    /**
     * Endpoint GET que devuelve la colección completa de enemigos desde MongoDB
     * @return Lista JSON con todos los enemigos
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Enemigo> getAllEnemigos() {
        return repository.getAllEnemigos();
    }
}
