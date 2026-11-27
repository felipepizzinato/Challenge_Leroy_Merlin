package br.com.leroymerlin.resource;

import br.com.leroymerlin.dao.CategoriaDAO;
import br.com.leroymerlin.model.Categoria;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaResource {
    private final CategoriaDAO dao = new CategoriaDAO();

    @GET
    public List<Categoria> listar() throws SQLException {
        return dao.listar();
    }

    @GET @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) throws SQLException {
        Categoria item = dao.buscar(id);
        return item == null ? Response.status(404).build() : Response.ok(item).build();
    }

    @POST
    public Response cadastrar(Categoria item) throws SQLException {
        validar(item);
        item.setId(null);
        dao.cadastrar(item);
        return Response.status(201).entity(item).build();
    }

    @PUT @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Categoria item) throws SQLException {
        validar(item);
        item.setId(id);
        return dao.atualizar(id, item) ? Response.ok(item).build() : Response.status(404).build();
    }

    @DELETE @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) throws SQLException {
        return dao.excluir(id) ? Response.noContent().build() : Response.status(404).build();
    }

    private void validar(Categoria item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getNome() == null || item.getNome().isBlank() || item.getNome().length() > 100) throw new BadRequestException("Campo inválido: nome");
        if (item.getDescricao() != null && item.getDescricao().length() > 255) throw new BadRequestException("Campo inválido: descricao");
    }
}
