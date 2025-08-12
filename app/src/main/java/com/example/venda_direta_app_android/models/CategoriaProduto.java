package com.example.venda_direta_app_android.models;

import android.util.Log;

import com.google.gson.annotations.SerializedName;

public class CategoriaProduto extends Model {

    @SerializedName("categoria_id")
    private int categoriaId;
    @SerializedName("nome")
    private String nomeCategoria;
    @SerializedName("status")
    private boolean status;

    public CategoriaProduto() {}

    public CategoriaProduto(String nomeCategoria, Boolean status) {
        this.setNomeCategoria(nomeCategoria);
        this.setStatus(status);
    }

    public CategoriaProduto(int categoriaId, String nomeCategoria, Boolean status) {
        this.setCategoriaId(categoriaId);
        this.setNomeCategoria(nomeCategoria);
        this.setStatus(status);
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public int getCategoriaId() {

        return this.categoriaId;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public String getNomeCategoria() {

        return this.nomeCategoria;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public boolean getStatus() {

        return this.status;
    }

    @Override
    public void apresentar() {
        Log.d("categoria_id", String.valueOf(this.getCategoriaId()));
        Log.d("nome_categoria", this.getNomeCategoria());
        Log.d("status_categoria", this.getStatus() ? "ativo" : "inativo");
    }

}
