package br.com.projeto.model;

public class Usuario {
    private Integer id;
    private String nome;
    private String email;

    public Usuario(){}

    public Usuario( String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Integer getId() {
        return id;
    }
}
