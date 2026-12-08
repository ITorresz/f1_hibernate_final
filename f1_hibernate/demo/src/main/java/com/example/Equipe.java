package com.example;



import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipe")
public class Equipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code")
    private Integer code;
    @Column(name = "nome")
    private String nome;
    @Column(name = "fornecedormotor", length = 50)
    private String fornecedormotor;

    @ManyToOne
    @JoinColumn(name = "codpais")
    private Pais pais;

    public Equipe(){}

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFornecedormotor() {
        return fornecedormotor;
    }

    public void setFornecedormotor(String fornecedormotor) {
        this.fornecedormotor = fornecedormotor;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    
}
