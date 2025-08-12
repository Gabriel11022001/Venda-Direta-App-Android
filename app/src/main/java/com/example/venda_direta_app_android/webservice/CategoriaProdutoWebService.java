package com.example.venda_direta_app_android.webservice;

import android.util.Log;

import com.example.venda_direta_app_android.listeners.IOnRequisicao;
import com.example.venda_direta_app_android.models.CategoriaProduto;
import com.example.venda_direta_app_android.services.ICategoriaService;
import com.example.venda_direta_app_android.utils.Resposta;
import com.example.venda_direta_app_android.utils.WebService;

import okhttp3.OkHttp;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CategoriaProdutoWebService extends WebService {

    private final ICategoriaService categoriaService;

    public CategoriaProdutoWebService() {
        super();

        this.categoriaService = super.getCategoriaService();
    }

    // cadastrar categoria do produto no servidor
    public void cadastrarCategoriaProduto(CategoriaProduto categoriaProdutoCadastrar, IOnRequisicao<CategoriaProduto> requisicao) {

        try {

            this.categoriaService.cadastrarCategoriaProduto(categoriaProdutoCadastrar)
                    .enqueue(new Callback<>() {
                        @Override
                        public void onResponse(Call<Resposta<CategoriaProduto>> call, Response<Resposta<CategoriaProduto>> response) {

                            if (response.isSuccessful()) {
                                String msg = response.body().msg;

                                if (msg.equals("Categoria cadastrada com sucesso.")) {
                                    // categoria cadastrada com sucesso

                                    requisicao.onSucessoRequisicao(response.body().dados);
                                } else {
                                    // erro no cadastro da categoria

                                    requisicao.onErroRequisicao(msg);
                                }

                            } else {
                                // erro ao tentar-se cadastrar a categoria no servidor
                                Log.e("erro_cadastrar_categoria", "código: " + response.code());
                                requisicao.onErroRequisicao("Erro ao tentar-se cadastrar a categoria, tente novamente: " + response.code());
                            }

                        }

                        @Override
                        public void onFailure(Call<Resposta<CategoriaProduto>> call, Throwable t) {
                            // ocorreu um erro no servidor ao tentar-se cadastrar a categoria
                            Log.e("erro_cadastrar_categoria", t.getMessage());

                            requisicao.onErroRequisicao("Erro ao tentar-se cadastrar a categoria, tente novamente");
                        }
                    });

        } catch (Exception e) {
            Log.e("erro_cadastrar_categoria", e.getMessage());
            e.printStackTrace();

            requisicao.onErroRequisicao("Erro ao tentar-se cadastrar a categoria, tente novamente.");
        }

    }

}
