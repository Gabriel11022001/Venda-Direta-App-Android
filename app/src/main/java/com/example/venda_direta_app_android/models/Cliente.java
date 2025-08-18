package com.example.venda_direta_app_android.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Model implements Parcelable {

    @SerializedName("cliente_id")
    private int clienteId;
    @SerializedName("nome_completo")
    private String nomeCompleto;
    private String cpf;
    @SerializedName("data_nascimento")
    private String dataNascimento;
    private Boolean status;
    @SerializedName("usuario_id")
    private int usuarioId;
    @SerializedName("emails")
    private List<Email> emails;
    @SerializedName("telefones")
    private List<Telefone> telefones;
    @SerializedName("endereco")
    private Endereco endereco;

    public Cliente() {
        this.emails = new ArrayList<>();
        this.telefones = new ArrayList<>();
    }

    protected Cliente(Parcel in) {
        clienteId = in.readInt();
        nomeCompleto = in.readString();
        cpf = in.readString();
        dataNascimento = in.readString();
        byte tmpStatus = in.readByte();
        status = tmpStatus == 0 ? null : tmpStatus == 1;
        usuarioId = in.readInt();
    }

    public static final Creator<Cliente> CREATOR = new Creator<Cliente>() {
        @Override
        public Cliente createFromParcel(Parcel in) {
            return new Cliente(in);
        }

        @Override
        public Cliente[] newArray(int size) {
            return new Cliente[size];
        }
    };

    @Override
    public int describeContents() {

        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(clienteId);
        dest.writeString(nomeCompleto);
        dest.writeString(cpf);
        dest.writeString(dataNascimento);
        dest.writeByte((byte) (status == null ? 0 : status ? 1 : 2));
        dest.writeInt(usuarioId);
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getClienteId() {

        return this.clienteId;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getNomeCompleto() {

        return this.nomeCompleto;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCpf() {

        return this.cpf;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getDataNascimento() {

        return this.dataNascimento;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean getStatus() {

        return this.status;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getUsuarioId() {

        return this.usuarioId;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Endereco getEndereco() {

        return this.endereco;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public List<Telefone> getTelefones() {

        return this.telefones;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    public List<Email> getEmails() {

        return this.emails;
    }

    @Override
    public void apresentar() {
        Log.d("nome_cliente_apresentar", this.getNomeCompleto());
        Log.d("cpf_cliente_apresentar", this.getCpf());
    }

}
