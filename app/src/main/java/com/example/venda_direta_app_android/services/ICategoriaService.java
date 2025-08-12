package com.example.venda_direta_app_android.services;

import com.example.venda_direta_app_android.models.CategoriaProduto;
import com.example.venda_direta_app_android.utils.Resposta;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ICategoriaService {

    // cadastrar categoria
    @POST("categorias/cadastrar")
    Call<Resposta<CategoriaProduto>> cadastrarCategoriaProduto(@Body CategoriaProduto categoriaProdutoCadastrar);

}
