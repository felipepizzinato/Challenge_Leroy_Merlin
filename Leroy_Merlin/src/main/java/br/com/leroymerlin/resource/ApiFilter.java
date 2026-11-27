package br.com.leroymerlin.resource;
import jakarta.ws.rs.container.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
@Provider @PreMatching
public class ApiFilter implements ContainerRequestFilter, ContainerResponseFilter {
    public void filter(ContainerRequestContext req) {
        String method = req.getMethod();
        if ("OPTIONS".equals(method)) { req.abortWith(Response.noContent().build()); return; }
        if ("GET".equals(method) || "HEAD".equals(method)) return;
        String key = System.getenv("ADMIN_API_KEY"), supplied = req.getHeaderString("X-Admin-Key");
        if (key == null || key.isBlank() || supplied == null || !MessageDigest.isEqual(key.getBytes(StandardCharsets.UTF_8), supplied.getBytes(StandardCharsets.UTF_8))) {
            req.abortWith(Response.status(401).type(MediaType.APPLICATION_JSON).entity(Map.of("erro", "Chave administrativa inválida ou não configurada")).build());
        }
    }
    public void filter(ContainerRequestContext req, ContainerResponseContext res) {
        String origin = req.getHeaderString("Origin");
        String allowed = System.getenv().getOrDefault("CORS_ORIGIN", "http://localhost:5173");
        if (origin != null && origin.equals(allowed)) {
            res.getHeaders().putSingle("Access-Control-Allow-Origin", origin);
            res.getHeaders().putSingle("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            res.getHeaders().putSingle("Access-Control-Allow-Headers", "Content-Type, X-Admin-Key");
            res.getHeaders().add("Vary", "Origin");
        }
    }
}
