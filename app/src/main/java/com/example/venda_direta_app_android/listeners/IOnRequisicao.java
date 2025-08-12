package com.example.venda_direta_app_android.listeners;

public interface IOnRequisicao<T> {

    void onRealizandoRequisicao();

    void onErroRequisicao(String msgErro);

    void onSucessoRequisicao(T retorno);

}

