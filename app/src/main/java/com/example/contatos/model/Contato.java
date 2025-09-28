package com.example.contatos.model;

public class Contato {
    private int id;
    private String nome;
    private String sobreNome;
    private String empresa;
    private String telefone;
    private String email;

    public Contato(int id, String nome, String sobreNome, String empresa, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.sobreNome = sobreNome;
        this.empresa = empresa;
        this.telefone = telefone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public String getEmpresa() {
        return empresa;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }
}
