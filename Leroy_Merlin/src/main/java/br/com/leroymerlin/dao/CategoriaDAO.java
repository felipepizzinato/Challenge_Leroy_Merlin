package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import br.com.leroymerlin.model.Categoria;
import java.sql.*;
import java.util.*;
public class CategoriaDAO {
    private static final String TABLE = "tb_lm_categoria";
    private static final String SELECT = "SELECT id_categoria, nome, descricao FROM " + TABLE;
    private Categoria map(ResultSet rs) throws SQLException {
        Categoria item = new Categoria();
        item.setId(rs.getLong("id_categoria"));
        item.setNome(rs.getString("nome"));
        item.setDescricao(rs.getString("descricao"));
        return item;
    }
    private void bind(PreparedStatement ps, Categoria item, int offset) throws SQLException {
        ps.setObject(offset + 0, item.getNome());
        ps.setObject(offset + 1, item.getDescricao());
    }
    public List<Categoria> listar() throws SQLException {
        List<Categoria> result = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " ORDER BY id_categoria"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }
    public Categoria buscar(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE id_categoria = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        }
    }
    public Categoria cadastrar(Categoria item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            long id;
            try (PreparedStatement seq = c.prepareStatement("SELECT seq_lm_categoria.NEXTVAL FROM dual"); ResultSet rs = seq.executeQuery()) { rs.next(); id = rs.getLong(1); }
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + TABLE + " (id_categoria, nome, descricao) VALUES (?, ?, ?)")) {
                ps.setLong(1, id); bind(ps, item, 2); ps.executeUpdate();
            }
            item.setId(id); return item;
        }
    }
    public boolean atualizar(Long id, Categoria item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE " + TABLE + " SET nome = ?, descricao = ? WHERE id_categoria = ?")) {
            bind(ps, item, 1); ps.setLong(3, id); return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + TABLE + " WHERE id_categoria = ?")) {
            ps.setLong(1, id); return ps.executeUpdate() > 0;
        }
    }
}
