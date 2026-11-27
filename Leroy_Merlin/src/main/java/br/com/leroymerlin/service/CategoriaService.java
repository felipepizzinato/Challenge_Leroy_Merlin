package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.CategoriaDAO;
import br.com.leroymerlin.model.Categoria;
import jakarta.ws.rs.*;
import java.sql.SQLException;
import java.util.List;
public class CategoriaService {
    private final CategoriaDAO dao = new CategoriaDAO();
    private void validar(Categoria item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getNome() == null || item.getNome().isBlank() || item.getNome().length() > 100) throw new BadRequestException("Campo inválido: nome");
        if (item.getDescricao() != null && item.getDescricao().length() > 255) throw new BadRequestException("Campo inválido: descricao");
    }
    public List<Categoria> listar() throws SQLException { return dao.listar(); }
    public Categoria buscar(Long id) throws SQLException {
        Categoria item = dao.buscar(id); if (item == null) throw new NotFoundException("Registro não encontrado"); return item;
    }
    public Categoria cadastrar(Categoria item) throws SQLException { validar(item); return dao.cadastrar(item); }
    public Categoria atualizar(Long id, Categoria item) throws SQLException {
        validar(item); if (!dao.atualizar(id, item)) throw new NotFoundException("Registro não encontrado"); item.setId(id); return item;
    }
    public void excluir(Long id) throws SQLException { if (!dao.excluir(id)) throw new NotFoundException("Registro não encontrado"); }
}
