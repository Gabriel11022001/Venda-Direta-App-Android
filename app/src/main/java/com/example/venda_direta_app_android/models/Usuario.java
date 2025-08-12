package com.example.venda_direta_app_android.models;

public class Usuario {

    private Integer usuarioId;
    private String login;
    private String senha;
    private String status;
    private String nome;
    private String email;
    private String nivelAcesso;

    public Usuario() {}

    public Usuario(String login, String senha) {
        this.setLogin(login);
        this.setSenha(senha);
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Integer getUsuarioId() {

        return this.usuarioId;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getLogin() {

        return this.login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSenha() {

        return this.senha;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {

        return this.status;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {

        return this.nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {

        return this.email;
    }

    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }

    public String getNivelAcesso() {

        return this.nivelAcesso;
    }

}

