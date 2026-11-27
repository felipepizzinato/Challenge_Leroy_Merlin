package br.com.leroymerlin.resource;

import br.com.leroymerlin.dao.ConsultaDAO;
import br.com.leroymerlin.dao.FilialDAO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Path("/filiais/{id}/produtos")
@Produces(MediaType.APPLICATION_JSON)
public class ConsultaResource {
    private final ConsultaDAO dao = new ConsultaDAO();
    private final FilialDAO filiais = new FilialDAO();

    @GET
    public List<Map<String, Object>> listar(@PathParam("id") long id,
                                            @QueryParam("busca") String busca) throws SQLException {
        if (filiais.buscar(id) == null) throw new NotFoundException("Filial não encontrada");
        return dao.porFilial(id, busca == null ? "" : busca.trim());
    }
}
