package br.com.leroymerlin.model;
import java.math.BigDecimal;
public class Localizacao {
    private Long id;
    private Long idFilial;
    private Integer corredor;
    private String prateleira;

    public Localizacao() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdFilial() { return idFilial; }
    public void setIdFilial(Long idFilial) { this.idFilial = idFilial; }
    public Integer getCorredor() { return corredor; }
    public void setCorredor(Integer corredor) { this.corredor = corredor; }
    public String getPrateleira() { return prateleira; }
    public void setPrateleira(String prateleira) { this.prateleira = prateleira; }
}
