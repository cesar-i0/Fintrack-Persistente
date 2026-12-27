package br.org.irede.fintrack.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="tb_transacao")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="O título é obrigatório")
    @Size(max=100)
    @Column(name="titulo",nullable = false)
    private String titulo;

    @Column(name="valor",nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private Tipo tipo = Tipo.RECEITA;

    @Column(name="descricao",columnDefinition = "TEXT")
    private String descricao;

    @Column(name="t_data",nullable = false)
    private LocalDate data;

    // O LAZY apenas recebe a chave estrangeira sem pegar os dados do usuário
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="usuario_id", nullable = false)
    private Usuario usuario;

    @JsonIgnore
    @ManyToMany
    @JoinTable(name="transacao_etiqueta",
            joinColumns = @JoinColumn(name="id_transacao"),
            inverseJoinColumns = @JoinColumn(name="id_etiqueta"))
    private Set<Etiqueta> etiquetas = new HashSet<>();

    public Transacao() {}

    public Transacao(String titulo, BigDecimal valor, Tipo tipo, String descricao, LocalDate data) {
        this.valor = valor;
        this.titulo = titulo;
        this.tipo = tipo;
        this.descricao = descricao;
        this.data = data;
    }

    public void addEtiqueta(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
        etiqueta.getTransacoes().add(this);
    }

    public void removeEtiqueta(Etiqueta etiqueta) {
        etiquetas.remove(etiqueta);
        etiqueta.getTransacoes().remove(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Set<Etiqueta> getEtiquetas() {
        return etiquetas;
    }

    public void setEtiquetas(Set<Etiqueta> etiquetas) {
        this.etiquetas = etiquetas;
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "id=" + id +
                ", valor=" + valor +
                ", titulo='" + titulo + '\'' +
                ", tipo=" + tipo +
                ", descricao='" + descricao + '\'' +
                ", data=" + data +
                '}';
    }
}
