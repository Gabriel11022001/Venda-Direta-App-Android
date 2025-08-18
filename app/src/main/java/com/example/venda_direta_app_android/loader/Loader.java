package com.example.venda_direta_app_android.loader;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.venda_direta_app_android.R;

public class Loader extends DialogFragment {

    private TextView txtMensagemLoader;
    private String mensagem;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View loader = inflater.inflate(R.layout.loader, container, false);

        this.txtMensagemLoader = loader.findViewById(R.id.txt_mensagem_loader);

        return loader;
    }

    @Override
    public void onStart() {
        super.onStart();

        if (this.getDialog() != null) {
            // definir o loader como não cancelável
            this.getDialog().setCancelable(false);

            // fazer com que o dialog ocupe todo o tamanho da tela
            this.getDialog()
                    .getWindow()
                    .setLayout(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                    );

            // definir a cor de fundo do dialog
            this.getDialog()
                    .getWindow()
                    .setBackgroundDrawableResource(R.color.azul_fundo_loader);
        }

        this.txtMensagemLoader.setText(this.mensagem);
    }

    public void setTxtMensagemLoader(String mensagemLoader) {
        this.mensagem = mensagemLoader;
    }

}
