package com.example.venda_direta_app_android.utils;

import com.example.venda_direta_app_android.services.ICategoriaService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public abstract class WebService {

    private String url_base;
    private Retrofit retrofit;

    public WebService() {
        // obter a url base
        this.url_base = "http://192.168.1.4:8080/api/index.php/";

        // configurar o retrofit
        this.retrofit = new Retrofit.Builder()
                .baseUrl(this.url_base)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    // obter o service para realizar operações para categoria de produto no servidor
    protected ICategoriaService getCategoriaService() {

        return this.retrofit.create(ICategoriaService.class);
    }

}
