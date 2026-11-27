package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.LocalizacaoDAO;
import br.com.leroymerlin.model.Localizacao;
import jakarta.ws.rs.*;
import java.sql.SQLException;
import java.util.List;
public class LocalizacaoService {
    private final LocalizacaoDAO dao = new LocalizacaoDAO();
    private void validar(Localizacao item) {
        if (item == null) throw new BadRequestException("Corpo obrigatório");
        if (item.getIdFilial() == null || item.getIdFilial() <= 0) throw new BadRequestException("Campo inválido: idFilial");
        if (item.getCorredor() == null || item.getCorredor() <= 0 || item.getCorredor() > 99999) throw new BadRequestException("Campo inválido: corredor");
        if (item.getPrateleira() == null || item.getPrateleira().isBlank() || item.getPrateleira().length() > 20) throw new BadRequestException("Campo inválido: prateleira");
    }
    public List<Localizacao> listar() throws SQLException { return dao.listar(); }
    public Localizacao buscar(Long id) throws SQLException {
        Localizacao item = dao.buscar(id); if (item == null) throw new NotFoundException("Registro não encontrado"); return item;
    }
    public Localizacao cadastrar(Localizacao item) throws SQLException { validar(item); return dao.cadastrar(item); }
    public Localizacao atualizar(Long id, Localizacao item) throws SQLException {
        validar(item); if (!dao.atualizar(id, item)) throw new NotFoundException("Registro não encontrado"); item.setId(id); return item;
    }
    public void excluir(Long id) throws SQLException { if (!dao.excluir(id)) throw new NotFoundException("Registro não encontrado"); }
}
