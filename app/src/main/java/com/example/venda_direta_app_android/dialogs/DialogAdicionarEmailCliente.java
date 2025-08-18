package com.example.venda_direta_app_android.dialogs;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatButton;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.listeners.IOnAdicionarEmailNovo;

public class DialogAdicionarEmailCliente {

    private EditText edtEmailCliente;
    private AppCompatButton btnAdicionarEmail;
    private TextView txtErroAdicionarEmail;
    private AlertDialog alertDialogAdicionarEmail;

    public DialogAdicionarEmailCliente(Context context, IOnAdicionarEmailNovo onAdicionarEmailNovo) {
        LayoutInflater layoutInflater = LayoutInflater.from(context);

        View view = layoutInflater.inflate(R.layout.dialog_adicionar_email, null, false);

        this.edtEmailCliente = view.findViewById(R.id.edt_email);
        this.btnAdicionarEmail = view.findViewById(R.id.bnt_adicionar_email_listagem);
        this.txtErroAdicionarEmail = view.findViewById(R.id.txt_erro);

        AlertDialog.Builder builder = new AlertDialog.Builder(context);

        builder.setCancelable(false);
        builder.setView(view);

        this.alertDialogAdicionarEmail = builder.create();

        // adicionar e-mail novo
        this.btnAdicionarEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                txtErroAdicionarEmail.setVisibility(View.GONE);
                String email = edtEmailCliente.getText().toString();

                if (email.isBlank()) {
                    txtErroAdicionarEmail.setVisibility(View.VISIBLE);
                    txtErroAdicionarEmail.setText("Informe o e-mail.");
                } else {
                    // fechar o dialog
                    fechar();

                    onAdicionarEmailNovo.onAdicionarEmailNovo(email);
                }

            }
        });
    }

    private void fechar() {
        this.txtErroAdicionarEmail.setVisibility(View.GONE);
        this.edtEmailCliente.setText("");
        this.alertDialogAdicionarEmail.dismiss();
    }

    public void apresentar() {
        this.edtEmailCliente.setText("");
        this.txtErroAdicionarEmail.setVisibility(View.GONE);
        this.alertDialogAdicionarEmail.show();
    }

}
