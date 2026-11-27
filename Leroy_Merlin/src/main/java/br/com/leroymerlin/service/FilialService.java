package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.FilialDAO;
import br.com.leroymerlin.model.Filial;
import jakarta.ws.rs.*;
import java.sql.SQLException;
import java.util.List;
public class FilialService {
    private final FilialDAO dao = new FilialDAO();
    private void validar(Filial item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getNome() == null || item.getNome().isBlank() || item.getNome().length() > 100) throw new BadRequestException("Campo inválido: nome");
        if (item.getEndereco() == null || item.getEndereco().isBlank() || item.getEndereco().length() > 255) throw new BadRequestException("Campo inválido: endereco");
        if (item.getCidade() == null || item.getCidade().isBlank() || item.getCidade().length() > 100) throw new BadRequestException("Campo inválido: cidade");
        if (item.getEstado() == null || !item.getEstado().matches("[A-Z]{2}")) throw new BadRequestException("Campo inválido: estado");
    }
    public List<Filial> listar() throws SQLException { return dao.listar(); }
    public Filial buscar(Long id) throws SQLException {
        Filial item = dao.buscar(id); if (item == null) throw new NotFoundException("Registro não encontrado"); return item;
    }
    public Filial cadastrar(Filial item) throws SQLException { validar(item); return dao.cadastrar(item); }
    public Filial atualizar(Long id, Filial item) throws SQLException {
        validar(item); if (!dao.atualizar(id, item)) throw new NotFoundException("Registro não encontrado"); item.setId(id); return item;
    }
    public void excluir(Long id) throws SQLException { if (!dao.excluir(id)) throw new NotFoundException("Registro não encontrado"); }
}
