package br.com.jpa.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "carro")
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String modelo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "acessorio_principal_id", unique = true)
    private Acessorio acessorioPrincipal;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "carro_acessorio",
        joinColumns = @JoinColumn(name = "carro_id"),
        inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private Set<Acessorio> acessorios = new HashSet<>();

    public Carro() {}

    public Carro(String modelo) {
        this.modelo = modelo;
    }

    public void adicionarAcessorio(Acessorio acessorio) {
        acessorios.add(acessorio);
    }

    public Long getId() { return id; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }
    public Acessorio getAcessorioPrincipal() { return acessorioPrincipal; }
    public void setAcessorioPrincipal(Acessorio acessorioPrincipal) { this.acessorioPrincipal = acessorioPrincipal; }
    public Set<Acessorio> getAcessorios() { return acessorios; }
}
