package com.example.venda_direta_app_android.viewholder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.venda_direta_app_android.R;

public class EmailClienteViewHolder extends RecyclerView.ViewHolder {

    public TextView txtEmailCliente;
    public ImageView btnRemoverEmail, btnEditarEmail;

    public EmailClienteViewHolder(@NonNull View itemView) {
        super(itemView);

        this.txtEmailCliente = itemView.findViewById(R.id.txt_email_cliente);
        this.btnRemoverEmail = itemView.findViewById(R.id.btn_remover_email);
        this.btnEditarEmail = itemView.findViewById(R.id.btn_editar_email);
    }

}
