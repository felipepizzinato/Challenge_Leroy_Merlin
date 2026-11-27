package br.com.leroymerlin;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;
@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
public class MyResource {
    @GET public Map<String,String> health() { return Map.of("status", "ok"); }
}
