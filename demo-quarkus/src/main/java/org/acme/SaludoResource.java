package org.acme;

// Importamos todo lo necesario
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Collections;
import java.util.Map;

@Path("/api/saludo")
public class SaludoResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, String> hello() {
        return Collections.singletonMap("mensaje", "Hola comunidad y "
                + "asistentes JCONFGT2025 desde Quarkus!");
    }
}