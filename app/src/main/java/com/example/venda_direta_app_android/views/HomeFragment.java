package com.example.venda_direta_app_android.views;

import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.databinding.FragmentHomeBinding;

public class HomeFragment extends VendaDiretaFragment implements View.OnClickListener {

    private FragmentHomeBinding binding;

    public HomeFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentHomeBinding.inflate(inflater, container, false);

        // mapear eventos de click nos cards de redirecionamento
        this.binding.cardCategorias.setOnClickListener(this);
        this.binding.cardProdutos.setOnClickListener(this);
        this.binding.cardClientes.setOnClickListener(this);
        this.binding.cardVendas.setOnClickListener(this);
        this.binding.cardVendaDireta.setOnClickListener(this);

        return binding.getRoot();
    }

    @Override
    public void onClick(View v) {
        VendaDiretaFragment fragmentRedirecionar = null;

        if (v.getId() == this.binding.cardCategorias.getId()) {
            // redirecionar para a tela de gestão de categorias
            fragmentRedirecionar = new CategoriasFragment();
        } else if (v.getId() == this.binding.cardProdutos.getId()) {
            // redirecionar para a tela de gestão de produtos
        } else if (v.getId() == this.binding.cardClientes.getId()) {
            // redirecionar para a tela de gestão de clientes
            fragmentRedirecionar = new CadastroClienteFragment();
        } else if (v.getId() == this.binding.cardVendas.getId()) {
            // redirecionar para a tela de gestão de vendas
        } else if (v.getId() == this.binding.cardVendaDireta.getId()) {
            // redirecionar para a tela de venda direta
        }

        if (fragmentRedirecionar != null) {
            super.redirecionar(fragmentRedirecionar, null);
        }

    }

}