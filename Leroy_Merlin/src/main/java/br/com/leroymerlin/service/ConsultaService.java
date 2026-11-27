package br.com.leroymerlin.service;
import br.com.leroymerlin.dao.ConsultaDAO;
import java.sql.SQLException;
import java.util.*;
public class ConsultaService {
    private final ConsultaDAO dao = new ConsultaDAO();
    public List<Map<String,Object>> porFilial(long id,String busca) throws SQLException {
        new FilialService().buscar(id);
        return dao.porFilial(id,busca == null ? "" : busca.trim());
    }
}
