package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.ProdutoDAO;
import br.com.leroymerlin.model.Produto;
import jakarta.ws.rs.*;
import java.sql.SQLException;
import java.util.List;
public class ProdutoService {
    private final ProdutoDAO dao = new ProdutoDAO();
    private void validar(Produto item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getNome() == null || item.getNome().isBlank() || item.getNome().length() > 150) throw new BadRequestException("Campo inválido: nome");
        if (item.getDescricao() != null && item.getDescricao().length() > 500) throw new BadRequestException("Campo inválido: descricao");
        if (item.getIdCategoria() == null || item.getIdCategoria() <= 0) throw new BadRequestException("Campo inválido: idCategoria");
    }
    public List<Produto> listar() throws SQLException { return dao.listar(); }
    public Produto buscar(Long id) throws SQLException {
        Produto item = dao.buscar(id); if (item == null) throw new NotFoundException("Registro não encontrado"); return item;
    }
    public Produto cadastrar(Produto item) throws SQLException { validar(item); return dao.cadastrar(item); }
    public Produto atualizar(Long id, Produto item) throws SQLException {
        validar(item); if (!dao.atualizar(id, item)) throw new NotFoundException("Registro não encontrado"); item.setId(id); return item;
    }
    public void excluir(Long id) throws SQLException { if (!dao.excluir(id)) throw new NotFoundException("Registro não encontrado"); }
}
