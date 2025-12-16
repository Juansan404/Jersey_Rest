package dam.saruman;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Cliente que utiliza un pool de hilos (ExecutorService) para realizar
 * multiples peticiones simultaneas al servidor Jersey
 * **/
public class ClientApp {

    private static final String BASE_URL = "http://localhost:8080/api";
    private static final int NUM_THREADS = 5; // Número de hilos en el pool
    private static final int NUM_REQUESTS = 10; // Número total de peticiones a realizar

    public static void main(String[] args) {
        // Crear el cliente Jersey
        Client client = ClientBuilder.newClient();
        WebTarget target = client.target(BASE_URL).path("enemigos");

        // Crear el pool de hilos
        ExecutorService executorService = Executors.newFixedThreadPool(NUM_THREADS);

        System.out.println("Iniciando " + NUM_REQUESTS + " peticiones con un pool de " + NUM_THREADS + " hilos...\n");

        // Enviar múltiples peticiones simultáneas
        for (int i = 0; i < NUM_REQUESTS; i++) {
            final int requestNumber = i + 1;
            executorService.submit(() -> {
                try {
                    long startTime = System.currentTimeMillis();

                    // Realizar la petición GET al endpoint /enemigos
                    String response = target.request(MediaType.APPLICATION_JSON).get(String.class);

                    long endTime = System.currentTimeMillis();
                    long duration = endTime - startTime;

                    // Mostrar resultado
                    System.out.println("Petición #" + requestNumber +
                                     " [Thread: " + Thread.currentThread().getName() +
                                     "] - Tiempo: " + duration + "ms");
                    System.out.println("Respuesta: " + response.substring(0, Math.min(200, response.length())) + "...\n");

                } catch (Exception e) {
                    System.err.println("Error en petición #" + requestNumber + ": " + e.getMessage());
                }
            });
        }

        // Apagar el ExecutorService de forma ordenada
        executorService.shutdown();
        try {
            // Esperar a que todas las tareas terminen (máximo 60 segundos)
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
            System.out.println("\nTodas las peticiones completadas.");
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            System.err.println("Error al esperar la finalización de las tareas: " + e.getMessage());
        }

        // Cerrar el cliente
        client.close();
    }
}
