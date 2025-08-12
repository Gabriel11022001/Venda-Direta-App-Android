package com.example.venda_direta_app_android.dialogs;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;

import com.example.venda_direta_app_android.databinding.DialogSucessoSalvarBinding;
import com.example.venda_direta_app_android.listeners.IOnRedirecionar;

public class DialogSucessoSalvar {

    private DialogSucessoSalvarBinding dialogSucessoSalvarBinding;
    private AlertDialog dialog;

    public DialogSucessoSalvar(Context contexto) {
        LayoutInflater layoutInflater = LayoutInflater.from(contexto);

        this.dialogSucessoSalvarBinding = DialogSucessoSalvarBinding.inflate(layoutInflater);

        AlertDialog.Builder builder = new AlertDialog.Builder(contexto);

        builder.setView(this.dialogSucessoSalvarBinding.getRoot());
        builder.setCancelable(false);

        this.dialog = builder.create();
    }

    // apresentar o dialog de sucesso
    public void apresentar(String mensagem, IOnRedirecionar onRedirecionar) {
        this.dialogSucessoSalvarBinding.txtMensagemSucesso.setText(mensagem);

        this.dialogSucessoSalvarBinding.btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                esconder();
                onRedirecionar.onRedirecionar();
            }
        });

        this.dialog.show();
    }

    public void esconder() {
        this.dialog.dismiss();
    }

}
