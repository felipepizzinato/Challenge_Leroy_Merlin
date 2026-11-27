package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import br.com.leroymerlin.model.Produto;
import java.sql.*;
import java.util.*;
public class ProdutoDAO {
    private static final String TABLE = "tb_lm_produto";
    private static final String SELECT = "SELECT id_produto, nome, descricao, id_categoria FROM " + TABLE;
    private Produto map(ResultSet rs) throws SQLException {
        Produto item = new Produto();
        item.setId(rs.getLong("id_produto"));
        item.setNome(rs.getString("nome"));
        item.setDescricao(rs.getString("descricao"));
        item.setIdCategoria(rs.getLong("id_categoria"));
        return item;
    }
    private void bind(PreparedStatement ps, Produto item, int offset) throws SQLException {
        ps.setObject(offset + 0, item.getNome());
        ps.setObject(offset + 1, item.getDescricao());
        ps.setObject(offset + 2, item.getIdCategoria());
    }
    public List<Produto> listar() throws SQLException {
        List<Produto> result = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " ORDER BY id_produto"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }
    public Produto buscar(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE id_produto = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        }
    }
    public Produto cadastrar(Produto item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            long id;
            try (PreparedStatement seq = c.prepareStatement("SELECT seq_lm_produto.NEXTVAL FROM dual"); ResultSet rs = seq.executeQuery()) { rs.next(); id = rs.getLong(1); }
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + TABLE + " (id_produto, nome, descricao, id_categoria) VALUES (?, ?, ?, ?)")) {
                ps.setLong(1, id); bind(ps, item, 2); ps.executeUpdate();
            }
            item.setId(id); return item;
        }
    }
    public boolean atualizar(Long id, Produto item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE " + TABLE + " SET nome = ?, descricao = ?, id_categoria = ? WHERE id_produto = ?")) {
            bind(ps, item, 1); ps.setLong(4, id); return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + TABLE + " WHERE id_produto = ?")) {
            ps.setLong(1, id); return ps.executeUpdate() > 0;
        }
    }
}
