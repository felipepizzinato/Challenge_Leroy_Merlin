package br.com.leroymerlin.model;
import java.math.BigDecimal;
public class ProdutoEstoque {
    private Long id;
    private Long idProduto;
    private Long idLocalizacao;
    private BigDecimal preco;
    private Long quantidade;

    public ProdutoEstoque() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdProduto() { return idProduto; }
    public void setIdProduto(Long idProduto) { this.idProduto = idProduto; }
    public Long getIdLocalizacao() { return idLocalizacao; }
    public void setIdLocalizacao(Long idLocalizacao) { this.idLocalizacao = idLocalizacao; }
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    public Long getQuantidade() { return quantidade; }
    public void setQuantidade(Long quantidade) { this.quantidade = quantidade; }
}
