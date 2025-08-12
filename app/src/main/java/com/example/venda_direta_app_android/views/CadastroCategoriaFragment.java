package com.example.venda_direta_app_android.views;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.databinding.FragmentCadastroCategoriaBinding;
import com.example.venda_direta_app_android.listeners.IOnRequisicao;
import com.example.venda_direta_app_android.models.CategoriaProduto;
import com.example.venda_direta_app_android.webservice.CategoriaProdutoWebService;

public class CadastroCategoriaFragment extends VendaDiretaFragment implements View.OnClickListener {

    private FragmentCadastroCategoriaBinding binding;
    private int categoriaEditarId = 0;
    private final CategoriaProdutoWebService categoriaProdutoWebService = new CategoriaProdutoWebService();

    public CadastroCategoriaFragment() { }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentCadastroCategoriaBinding.inflate(inflater, container, false);

        if (this.categoriaEditarId == 0) {
            this.binding.btnSalvarCategoria.setText("Cadastrar");
        }

        // esconder o botão de adicionar no menu do topo
        this.binding.menuTopo.btnAdicionarMenuTopo.setVisibility(View.GONE);

        // mapear eventos
        this.binding.menuTopo.bntRetornar.setOnClickListener(this);
        this.binding.btnSalvarCategoria.setOnClickListener(this);

        return this.binding.getRoot();
    }

    private void retornar() {

    }

    private boolean validarCampos() {
        String nomeCategoria = this.binding.edtNomeCategoria.getText().toString();

        if (nomeCategoria.isBlank()) {
            super.apresentarAlertaErro("Informe o nome da categoria.");

            return false;
        }

        if (nomeCategoria.length() < 3) {
            super.apresentarAlertaErro("O nome da categoria deve possuir no mínimo 3 caracteres.");

            return false;
        }

        return true;
    }

    // cadastrar uma nova categoria no servidor
    private void cadastrarCategoria() {
        CategoriaProduto categoriaProduto = new CategoriaProduto();

        categoriaProduto.setNomeCategoria(
                this.binding.edtNomeCategoria.getText().toString().trim()
        );

        if (this.binding.rbStatusCategoriaAtivo.isChecked()) {
            categoriaProduto.setStatus(true);
        } else {
            categoriaProduto.setStatus(false);
        }

        // apresentar dados da categoria no logcat
        categoriaProduto.apresentar();

        // enviar a categoria para o servidor
        this.categoriaProdutoWebService.cadastrarCategoriaProduto(categoriaProduto, new IOnRequisicao<>() {
            @Override
            public void onRealizandoRequisicao() {
                Log.d("enviando_categoria", "Enviando categoria para o servidor...");
                // apresentar loader
                apresentarLoader("Enviando categoria de produto para o servidor, aguarde...");
            }

            @Override
            public void onErroRequisicao(String msgErro) {
                esconderLoader();

                apresentarAlertaErro(msgErro);
            }

            @Override
            public void onSucessoRequisicao(CategoriaProduto retorno) {
                esconderLoader();

                // apresentar alerta de sucesso e redirecionar o usuário para a listagem de categorias
                apresentarDialogSucessoSalvar("Categoria cadastrada com sucesso.", new CategoriasFragment());
            }
        });

    }

    // editar uma categoria já existente
    private void editarCategoria() {

    }

    private void salvar() {

        try {

            if (!this.validarCampos()) {

                return;
            }

            if (this.categoriaEditarId == 0) {
                // cadastrar categoria
                this.cadastrarCategoria();
            } else {
                // editar categoria
                this.editarCategoria();
            }

        } catch (Exception e) {
            Log.e("erro_salvar_categoria", e.getMessage());

            super.apresentarAlertaErro("Erro ao tentar-se realizar a operação, tente novamente.");
        }

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == this.binding.menuTopo.bntRetornar.getId()) {
            // clicou no botão para retornar a home
            this.retornar();
        } else if (v.getId() == this.binding.btnSalvarCategoria.getId()) {
            // clicou no botão para salvar a categoria
            this.salvar();
        }

    }

}