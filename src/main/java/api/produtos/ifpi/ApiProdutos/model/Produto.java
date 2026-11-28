package api.produtos.ifpi.ApiProdutos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String categoria;
    private Double preco;
    private Boolean destaque;
    private Integer quantidade;
    private String marca;
    private String modelo;

    protected Produto() {}

    public Produto(String nome, String categoria, Double preco, Boolean destaque, Integer quantidade, String marca, String modelo) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.destaque = destaque;
        this.quantidade = quantidade;
        this.marca = marca;
        this.modelo = modelo;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public Double getPreco() { return preco; }
    public Boolean getDestaque() { return destaque; }
    public Integer getQuantidade() { return quantidade; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setPreco(Double preco) { this.preco = preco; }
    public void setDestaque(Boolean destaque) { this.destaque = destaque; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
}