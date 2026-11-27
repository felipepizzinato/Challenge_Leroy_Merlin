package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import br.com.leroymerlin.model.Localizacao;
import java.sql.*;
import java.util.*;
public class LocalizacaoDAO {
    private static final String TABLE = "tb_lm_localizacao";
    private static final String SELECT = "SELECT id_localizacao, id_filial, corredor, prateleira FROM " + TABLE;
    private Localizacao map(ResultSet rs) throws SQLException {
        Localizacao item = new Localizacao();
        item.setId(rs.getLong("id_localizacao"));
        item.setIdFilial(rs.getLong("id_filial"));
        item.setCorredor(rs.getInt("corredor"));
        item.setPrateleira(rs.getString("prateleira"));
        return item;
    }
    private void bind(PreparedStatement ps, Localizacao item, int offset) throws SQLException {
        ps.setObject(offset + 0, item.getIdFilial());
        ps.setObject(offset + 1, item.getCorredor());
        ps.setObject(offset + 2, item.getPrateleira());
    }
    public List<Localizacao> listar() throws SQLException {
        List<Localizacao> result = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " ORDER BY id_localizacao"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }
    public Localizacao buscar(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE id_localizacao = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        }
    }
    public Localizacao cadastrar(Localizacao item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            long id;
            try (PreparedStatement seq = c.prepareStatement("SELECT seq_lm_localizacao.NEXTVAL FROM dual"); ResultSet rs = seq.executeQuery()) { rs.next(); id = rs.getLong(1); }
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + TABLE + " (id_localizacao, id_filial, corredor, prateleira) VALUES (?, ?, ?, ?)")) {
                ps.setLong(1, id); bind(ps, item, 2); ps.executeUpdate();
            }
            item.setId(id); return item;
        }
    }
    public boolean atualizar(Long id, Localizacao item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE " + TABLE + " SET id_filial = ?, corredor = ?, prateleira = ? WHERE id_localizacao = ?")) {
            bind(ps, item, 1); ps.setLong(4, id); return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + TABLE + " WHERE id_localizacao = ?")) {
            ps.setLong(1, id); return ps.executeUpdate() > 0;
        }
    }
}
