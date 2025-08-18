package com.example.venda_direta_app_android.models;

import com.google.gson.annotations.SerializedName;

public class Telefone {

    @SerializedName("telefone_id")
    private int telefoneId;
    private String telefone;
    private boolean principal;

    public Telefone() {}

    public Telefone(String telefone, boolean principal) {

    }

    public Telefone(int telefoneId, String telefone, boolean principal) {

    }

    public void setTelefoneId(int telefoneId) {
        this.telefoneId = telefoneId;
    }

    public int getTelefoneId() {

        return this.telefoneId;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTelefone() {

        return this.telefone;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
    }

    public Boolean getPrincipal() {

        return this.principal;
    }

}
