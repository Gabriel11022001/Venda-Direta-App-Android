package com.example.venda_direta_app_android.views;

import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.databinding.FragmentCategoriasBinding;

public class CategoriasFragment extends VendaDiretaFragment {

    private FragmentCategoriasBinding binding;

    public CategoriasFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentCategoriasBinding.inflate(inflater, container, false);

        // redirecionar o usuário para a tela de cadastro de categoria
        this.binding.menuTopo.btnAdicionarMenuTopo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                VendaDiretaFragment cadastroCategoriaFragment = new CadastroCategoriaFragment();

                redirecionar(cadastroCategoriaFragment, null);
            }
        });

        return binding.getRoot();
    }

}