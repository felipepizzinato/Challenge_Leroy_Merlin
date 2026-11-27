package br.com.leroymerlin.resource;

import br.com.leroymerlin.dao.LocalizacaoDAO;
import br.com.leroymerlin.model.Localizacao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;

@Path("/localizacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LocalizacaoResource {
    private final LocalizacaoDAO dao = new LocalizacaoDAO();

    @GET
    public List<Localizacao> listar() throws SQLException {
        return dao.listar();
    }

    @GET @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) throws SQLException {
        Localizacao item = dao.buscar(id);
        return item == null ? Response.status(404).build() : Response.ok(item).build();
    }

    @POST
    public Response cadastrar(Localizacao item) throws SQLException {
        validar(item);
        item.setId(null);
        dao.cadastrar(item);
        return Response.status(201).entity(item).build();
    }

    @PUT @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Localizacao item) throws SQLException {
        validar(item);
        item.setId(id);
        return dao.atualizar(id, item) ? Response.ok(item).build() : Response.status(404).build();
    }

    @DELETE @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) throws SQLException {
        return dao.excluir(id) ? Response.noContent().build() : Response.status(404).build();
    }

    private void validar(Localizacao item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getIdFilial() == null || item.getIdFilial() <= 0) throw new BadRequestException("Campo inválido: idFilial");
        if (item.getCorredor() == null || item.getCorredor() <= 0 || item.getCorredor() > 99999) throw new BadRequestException("Campo inválido: corredor");
        if (item.getPrateleira() == null || item.getPrateleira().isBlank() || item.getPrateleira().length() > 20) throw new BadRequestException("Campo inválido: prateleira");
    }
}
