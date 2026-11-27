package br.com.leroymerlin.resource;

import br.com.leroymerlin.dao.ProdutoEstoqueDAO;
import br.com.leroymerlin.model.ProdutoEstoque;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;

@Path("/estoques")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoEstoqueResource {
    private final ProdutoEstoqueDAO dao = new ProdutoEstoqueDAO();

    @GET
    public List<ProdutoEstoque> listar() throws SQLException {
        return dao.listar();
    }

    @GET @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) throws SQLException {
        ProdutoEstoque item = dao.buscar(id);
        return item == null ? Response.status(404).build() : Response.ok(item).build();
    }

    @POST
    public Response cadastrar(ProdutoEstoque item) throws SQLException {
        validar(item);
        item.setId(null);
        dao.cadastrar(item);
        return Response.status(201).entity(item).build();
    }

    @PUT @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, ProdutoEstoque item) throws SQLException {
        validar(item);
        item.setId(id);
        return dao.atualizar(id, item) ? Response.ok(item).build() : Response.status(404).build();
    }

    @DELETE @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) throws SQLException {
        return dao.excluir(id) ? Response.noContent().build() : Response.status(404).build();
    }

    private void validar(ProdutoEstoque item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getIdProduto() == null || item.getIdProduto() <= 0) throw new BadRequestException("Campo inválido: idProduto");
        if (item.getIdLocalizacao() == null || item.getIdLocalizacao() <= 0) throw new BadRequestException("Campo inválido: idLocalizacao");
        if (item.getPreco() == null || item.getPreco().signum() < 0 || item.getPreco().stripTrailingZeros().scale() > 2 || item.getPreco().compareTo(new java.math.BigDecimal("99999999.99")) > 0) throw new BadRequestException("Campo inválido: preco");
        if (item.getQuantidade() == null || item.getQuantidade() < 0 || item.getQuantidade() > 9999999999L) throw new BadRequestException("Campo inválido: quantidade");
    }
}
