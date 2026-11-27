package br.com.leroymerlin.resource;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;
import java.util.Map;
@Provider
public class HttpExceptionMapper implements ExceptionMapper<WebApplicationException> {
    public Response toResponse(WebApplicationException ex) {
        int status = ex.getResponse().getStatus();
        return Response.fromResponse(ex.getResponse()).type(MediaType.APPLICATION_JSON).entity(Map.of("erro", status >= 500 ? "Erro interno" : ex.getMessage() == null ? "Requisição inválida" : ex.getMessage())).build();
    }
}
