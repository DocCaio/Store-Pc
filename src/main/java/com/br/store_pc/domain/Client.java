package com.br.store_pc.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;



@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false , unique = true, length = 14)
    private String cpf;

    protected  Client() {
    }

    public Client(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public Long getId() {return id;}
    public String getName() {return nome;}
    public String getCpf() {return cpf;}

    public void setName(String nome) {this.nome = nome;}
    public void setCpf(String cpf) {this.cpf = cpf;}


}
