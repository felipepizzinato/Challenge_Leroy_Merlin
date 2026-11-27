package br.com.leroymerlin.resource;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.Map;

@Provider
public class SqlExceptionMapper
        implements ExceptionMapper<SQLException> {

    @Override
    public Response toResponse(SQLException exception) {

        System.err.println("Código: " + exception.getErrorCode());
        System.err.println("Mensagem: " + exception.getMessage());
        System.err.println("SQLState: " + exception.getSQLState());

        exception.printStackTrace();

        return Response.status(500)
                .entity(Map.of("erro", "Erro no banco de dados"))
                .build();
    }
}