package studying.pack.mongodb_practice.domain;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

//Com Spring Data Jpa Mongo nao preciso de anotacao nenhuma.
//Se fosse com Jpa generico precisaria de @Entity, @Table, @Embeddable e outras coisas.
@Document(collection = "vendas")
public class Venda {

    private String id;
    private String cliente;
    private String produto;
    private Double valor;
    private String status;
    private Integer visualizacoes;

    @CreatedDate
    private LocalDateTime criadoEm;

    public Venda(String id, String cliente, String produto, Double valor, String status, Integer visualizacoes, LocalDateTime criadoEm) {
        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.valor = valor;
        this.status = status;
        this.visualizacoes = visualizacoes;
        this.criadoEm = criadoEm;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getVisualizacoes() {
        return visualizacoes;
    }

    public void setVisualizacoes(Integer visualizacoes) {
        this.visualizacoes = visualizacoes;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }
}
