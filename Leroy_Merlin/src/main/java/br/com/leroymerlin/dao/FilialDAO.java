package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import br.com.leroymerlin.model.Filial;
import java.sql.*;
import java.util.*;
public class FilialDAO {
    private static final String TABLE = "tb_lm_filial";
    private static final String SELECT = "SELECT id_filial, nome, endereco, cidade, estado FROM " + TABLE;
    private Filial map(ResultSet rs) throws SQLException {
        Filial item = new Filial();
        item.setId(rs.getLong("id_filial"));
        item.setNome(rs.getString("nome"));
        item.setEndereco(rs.getString("endereco"));
        item.setCidade(rs.getString("cidade"));
        item.setEstado(rs.getString("estado"));
        return item;
    }
    private void bind(PreparedStatement ps, Filial item, int offset) throws SQLException {
        ps.setObject(offset + 0, item.getNome());
        ps.setObject(offset + 1, item.getEndereco());
        ps.setObject(offset + 2, item.getCidade());
        ps.setObject(offset + 3, item.getEstado());
    }
    public List<Filial> listar() throws SQLException {
        List<Filial> result = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " ORDER BY id_filial"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }
    public Filial buscar(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE id_filial = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        }
    }
    public Filial cadastrar(Filial item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            long id;
            try (PreparedStatement seq = c.prepareStatement("SELECT seq_lm_filial.NEXTVAL FROM dual"); ResultSet rs = seq.executeQuery()) { rs.next(); id = rs.getLong(1); }
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + TABLE + " (id_filial, nome, endereco, cidade, estado) VALUES (?, ?, ?, ?, ?)")) {
                ps.setLong(1, id); bind(ps, item, 2); ps.executeUpdate();
            }
            item.setId(id); return item;
        }
    }
    public boolean atualizar(Long id, Filial item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE " + TABLE + " SET nome = ?, endereco = ?, cidade = ?, estado = ? WHERE id_filial = ?")) {
            bind(ps, item, 1); ps.setLong(5, id); return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + TABLE + " WHERE id_filial = ?")) {
            ps.setLong(1, id); return ps.executeUpdate() > 0;
        }
    }
}
