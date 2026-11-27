package br.com.leroymerlin.resource;

import br.com.leroymerlin.dao.ProdutoDAO;
import br.com.leroymerlin.model.Produto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoResource {
    private final ProdutoDAO dao = new ProdutoDAO();

    @GET
    public List<Produto> listar() throws SQLException {
        return dao.listar();
    }

    @GET @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) throws SQLException {
        Produto item = dao.buscar(id);
        return item == null ? Response.status(404).build() : Response.ok(item).build();
    }

    @POST
    public Response cadastrar(Produto item) throws SQLException {
        validar(item);
        item.setId(null);
        dao.cadastrar(item);
        return Response.status(201).entity(item).build();
    }

    @PUT @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Produto item) throws SQLException {
        validar(item);
        item.setId(id);
        return dao.atualizar(id, item) ? Response.ok(item).build() : Response.status(404).build();
    }

    @DELETE @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) throws SQLException {
        return dao.excluir(id) ? Response.noContent().build() : Response.status(404).build();
    }

    private void validar(Produto item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getNome() == null || item.getNome().isBlank() || item.getNome().length() > 150) throw new BadRequestException("Campo inválido: nome");
        if (item.getDescricao() != null && item.getDescricao().length() > 500) throw new BadRequestException("Campo inválido: descricao");
        if (item.getIdCategoria() == null || item.getIdCategoria() <= 0) throw new BadRequestException("Campo inválido: idCategoria");
    }
}
