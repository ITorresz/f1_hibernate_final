package com.example;
import jakarta.persistence.*;

@Entity
@Table(name = "pais")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codpais")
     private Integer codpais;
    @Column(name = "nomepais")
    private String nomepais;
    @Column(name = "contimente") 
    private String contimente;

    public Pais(){}//construtor

    public Integer getCodpais() {
        return codpais;
    }

    public void setCodpais(Integer codpais) {
        this.codpais = codpais;
    }

    public String getNomepais() {
        return nomepais;
    }

    public void setNomepais(String nomepais) {
        this.nomepais = nomepais;
    }

    public String getContinente() {
        return contimente;
    }

    public void setContinente(String continente) {
        this.contimente = continente;
    }
    @Override
    public String toString(){
        return this.nomepais;
    }
}