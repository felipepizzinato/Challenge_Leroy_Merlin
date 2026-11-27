package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import br.com.leroymerlin.model.ProdutoEstoque;
import java.sql.*;
import java.util.*;
public class ProdutoEstoqueDAO {
    private static final String TABLE = "tb_lm_produto_estoque";
    private static final String SELECT = "SELECT id_estoque, id_produto, id_localizacao, preco, quantidade FROM " + TABLE;
    private ProdutoEstoque map(ResultSet rs) throws SQLException {
        ProdutoEstoque item = new ProdutoEstoque();
        item.setId(rs.getLong("id_estoque"));
        item.setIdProduto(rs.getLong("id_produto"));
        item.setIdLocalizacao(rs.getLong("id_localizacao"));
        item.setPreco(rs.getBigDecimal("preco"));
        item.setQuantidade(rs.getLong("quantidade"));
        return item;
    }
    private void bind(PreparedStatement ps, ProdutoEstoque item, int offset) throws SQLException {
        ps.setObject(offset + 0, item.getIdProduto());
        ps.setObject(offset + 1, item.getIdLocalizacao());
        ps.setObject(offset + 2, item.getPreco());
        ps.setObject(offset + 3, item.getQuantidade());
    }
    public List<ProdutoEstoque> listar() throws SQLException {
        List<ProdutoEstoque> result = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " ORDER BY id_estoque"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }
    public ProdutoEstoque buscar(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE id_estoque = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        }
    }
    public ProdutoEstoque cadastrar(ProdutoEstoque item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            long id;
            try (PreparedStatement seq = c.prepareStatement("SELECT seq_lm_produto_estoque.NEXTVAL FROM dual"); ResultSet rs = seq.executeQuery()) { rs.next(); id = rs.getLong(1); }
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + TABLE + " (id_estoque, id_produto, id_localizacao, preco, quantidade) VALUES (?, ?, ?, ?, ?)")) {
                ps.setLong(1, id); bind(ps, item, 2); ps.executeUpdate();
            }
            item.setId(id); return item;
        }
    }
    public boolean atualizar(Long id, ProdutoEstoque item) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE " + TABLE + " SET id_produto = ?, id_localizacao = ?, preco = ?, quantidade = ? WHERE id_estoque = ?")) {
            bind(ps, item, 1); ps.setLong(5, id); return ps.executeUpdate() > 0;
        }
    }
    public boolean excluir(Long id) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + TABLE + " WHERE id_estoque = ?")) {
            ps.setLong(1, id); return ps.executeUpdate() > 0;
        }
    }
}
