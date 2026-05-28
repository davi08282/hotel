package com.davi.hotel.model;

public class Hospedes {

    // ATRIBUTOS
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    // CONSTRUTOR VAZIO
    public Hospedes() {

    }

    // CONSTRUTOR COMPLETO
    public Hospedes(int id, String name, String cpf, String phone, String email) {

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

    // GET ID
    public int getId() {
        return id;
    }

    // SET ID
    public void setId(int id) {
        this.id = id;
    }

    // GET NAME
    public String getName() {
        return nome;
    }

    // SET NAME
    public void setName(String name) {
        this.nome = name;
    }

    // GET CPF
    public String getCpf() {
        return cpf;
    }

    // SET CPF
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // GET PHONE
    public String getPhone() {
        return telefone;
    }

    // SET PHONE
    public void setPhone(String phone) {
        this.telefone = phone;
    }

    // GET EMAIL
    public String getEmail() {
        return email;
    }

    // SET EMAIL
    public void setEmail(String email) {
        this.email = email;
    }
}