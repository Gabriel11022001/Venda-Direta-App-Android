package com.example.venda_direta_app_android.views;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.dialogs.DialogSucessoSalvar;
import com.example.venda_direta_app_android.listeners.IOnRedirecionar;

public class VendaDiretaFragment extends Fragment {

    private DialogSucessoSalvar dialogSucessoSalvar;

    public VendaDiretaFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_venda_direta, container, false);
    }

    @Override
    public void onResume() {
        super.onResume();

        this.dialogSucessoSalvar = new DialogSucessoSalvar(this.getContext());
    }

    /**
     * redirecionar usuário de
     * um fragment para outro
     */
    protected void redirecionar(VendaDiretaFragment fragmentRedirecionar, Bundle parametros) {

        if (parametros != null) {
            fragmentRedirecionar.setArguments(parametros);
        }

        if (this.getActivity() != null) {

            this.getActivity()
                    .getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container_venda_direta, fragmentRedirecionar)
                    .addToBackStack(null)
                    .commit();

        }

    }

    // apresentar alerta de erro para o usuário
    protected void apresentarAlertaErro(String mensagemErro) {

    }

    // apresentar um loader de carregamento
    protected void apresentarLoader(String mensagemLoader) {
        String mensagemApresentar = mensagemLoader.isEmpty() ? "Carregando, aguarde..." : mensagemLoader;
    }

    // esconder o loader de carregamento
    protected void esconderLoader() {

    }

    // apresenta dialog de sucesso ao salvar
    protected void apresentarDialogSucessoSalvar(String mensagem, VendaDiretaFragment fragmentRetornar) {

        this.dialogSucessoSalvar.apresentar(mensagem, new IOnRedirecionar() {
            @Override
            public void onRedirecionar() {
                redirecionar(fragmentRetornar, null);
            }
        });

    }

}