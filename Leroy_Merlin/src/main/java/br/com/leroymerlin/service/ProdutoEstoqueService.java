package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.ProdutoEstoqueDAO;
import br.com.leroymerlin.model.ProdutoEstoque;
import jakarta.ws.rs.*;
import java.sql.SQLException;
import java.util.List;
public class ProdutoEstoqueService {
    private final ProdutoEstoqueDAO dao = new ProdutoEstoqueDAO();
    private void validar(ProdutoEstoque item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getIdProduto() == null || item.getIdProduto() <= 0) throw new BadRequestException("Campo inválido: idProduto");
        if (item.getIdLocalizacao() == null || item.getIdLocalizacao() <= 0) throw new BadRequestException("Campo inválido: idLocalizacao");
        if (item.getPreco() == null || item.getPreco().signum() < 0 || item.getPreco().stripTrailingZeros().scale() > 2 || item.getPreco().compareTo(new java.math.BigDecimal("99999999.99")) > 0) throw new BadRequestException("Campo inválido: preco");
        if (item.getQuantidade() == null || item.getQuantidade() < 0 || item.getQuantidade() > 9999999999L) throw new BadRequestException("Campo inválido: quantidade");
    }
    public List<ProdutoEstoque> listar() throws SQLException { return dao.listar(); }
    public ProdutoEstoque buscar(Long id) throws SQLException {
        ProdutoEstoque item = dao.buscar(id); if (item == null) throw new NotFoundException("Registro não encontrado"); return item;
    }
    public ProdutoEstoque cadastrar(ProdutoEstoque item) throws SQLException { validar(item); return dao.cadastrar(item); }
    public ProdutoEstoque atualizar(Long id, ProdutoEstoque item) throws SQLException {
        validar(item); if (!dao.atualizar(id, item)) throw new NotFoundException("Registro não encontrado"); item.setId(id); return item;
    }
    public void excluir(Long id) throws SQLException { if (!dao.excluir(id)) throw new NotFoundException("Registro não encontrado"); }
}
