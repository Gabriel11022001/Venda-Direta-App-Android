package com.example.venda_direta_app_android.views;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.dialogs.DialogSucessoSalvar;
import com.example.venda_direta_app_android.listeners.IOnRedirecionar;
import com.example.venda_direta_app_android.loader.Loader;

public class VendaDiretaFragment extends Fragment {

    private DialogSucessoSalvar dialogSucessoSalvar;
    private Loader loader;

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
        this.loader = new Loader();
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
        AlertDialog.Builder builder = new AlertDialog.Builder(this.getContext());

        builder.setCancelable(false);
        builder.setTitle("Atenção!");
        builder.setMessage(mensagemErro);

        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        AlertDialog alertDialog = builder.create();

        alertDialog.show();
    }

    // apresentar um loader de carregamento
    protected void apresentarLoader(String mensagemLoader) {
        String mensagemApresentar = mensagemLoader.isEmpty() ? "Carregando, aguarde..." : mensagemLoader;

        this.loader.setTxtMensagemLoader(mensagemApresentar);

        this.loader.show(this.getActivity().getSupportFragmentManager(), "LoaderDialog");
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