package br.com.leroymerlin.dao;
import br.com.leroymerlin.factory.ConnectionFactory;
import java.sql.*;
import java.util.*;
public class ConsultaDAO {
    public List<Map<String,Object>> porFilial(long id, String busca) throws SQLException {
        String sql = "SELECT e.id_estoque, p.id_produto, p.nome produto, p.descricao, c.nome categoria, f.nome filial, l.corredor, l.prateleira, e.preco, e.quantidade FROM tb_lm_produto_estoque e JOIN tb_lm_produto p ON p.id_produto=e.id_produto JOIN tb_lm_categoria c ON c.id_categoria=p.id_categoria JOIN tb_lm_localizacao l ON l.id_localizacao=e.id_localizacao JOIN tb_lm_filial f ON f.id_filial=l.id_filial WHERE f.id_filial=? AND LOWER(p.nome) LIKE ? ORDER BY p.nome, l.corredor, l.prateleira";
        List<Map<String,Object>> list = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1,id); ps.setString(2,"%" + busca.toLowerCase(Locale.ROOT) + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String,Object> row = new LinkedHashMap<>();
                    row.put("idEstoque",rs.getLong("id_estoque")); row.put("idProduto",rs.getLong("id_produto"));
                    for (String col : List.of("produto","descricao","categoria","filial","prateleira")) row.put(col,rs.getString(col));
                    row.put("corredor",rs.getInt("corredor")); row.put("preco",rs.getBigDecimal("preco")); row.put("quantidade",rs.getLong("quantidade")); list.add(row);
                }
            }
        }
        return list;
    }
}
