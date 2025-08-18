package com.example.venda_direta_app_android.utils;

import android.content.Context;
import android.widget.EditText;

import com.example.venda_direta_app_android.R;

public class DesabilitaCampo {

    // desabilitar campo
    public static void desabilitar(EditText edtCampo, Context contexto) {
        edtCampo.setEnabled(false);

        edtCampo.setBackground(contexto.getDrawable(R.drawable.fundo_input_desabilitado));
    }

}
