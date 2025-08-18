package com.example.venda_direta_app_android.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

public class Endereco implements Parcelable {

    @SerializedName("endereco_id")
    private int enderecoId;
    private String cep;
    private String complemento;
    private String logradouro;
    private String cidade;
    private String bairro;
    private String uf;
    private String numero;

    public Endereco() { }

    public Endereco(
            String cep,
            String logradouro,
            String complemento,
            String cidade,
            String bairro,
            String uf,
            String numero
    ) {

    }

    public Endereco(
            int enderecoId,
            String cep,
            String logradouro,
            String complemento,
            String cidade,
            String bairro,
            String uf,
            String numero
    ) {

    }

    protected Endereco(Parcel in) {
        enderecoId = in.readInt();
        cep = in.readString();
        complemento = in.readString();
        logradouro = in.readString();
        cidade = in.readString();
        bairro = in.readString();
        uf = in.readString();
        numero = in.readString();
    }

    public static final Creator<Endereco> CREATOR = new Creator<Endereco>() {
        @Override
        public Endereco createFromParcel(Parcel in) {
            return new Endereco(in);
        }

        @Override
        public Endereco[] newArray(int size) {
            return new Endereco[size];
        }
    };

    public void setEnderecoId(int enderecoId) {
        this.enderecoId = enderecoId;
    }

    public int getEnderecoId() {

        return this.enderecoId;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCep() {

        return this.cep;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getLogradouro() {

        return this.logradouro;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getComplemento() {

        return this.complemento;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCidade() {

        return this.cidade;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getBairro() {

        return this.bairro;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getUf() {

        return this.uf;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNumero() {

        return this.numero;
    }

    @Override
    public int describeContents() {

        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(enderecoId);
        dest.writeString(cep);
        dest.writeString(complemento);
        dest.writeString(logradouro);
        dest.writeString(cidade);
        dest.writeString(bairro);
        dest.writeString(uf);
        dest.writeString(numero);
    }

}
