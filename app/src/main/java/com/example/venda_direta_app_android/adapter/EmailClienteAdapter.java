package com.example.venda_direta_app_android.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.listeners.IOnEditar;
import com.example.venda_direta_app_android.models.Email;
import com.example.venda_direta_app_android.viewholder.EmailClienteViewHolder;

import java.util.ArrayList;
import java.util.List;

public class EmailClienteAdapter extends RecyclerView.Adapter<EmailClienteViewHolder> {

    private List<Email> emails = new ArrayList<>();
    private IOnEditar<Email> onEditarEmail;

    public EmailClienteAdapter(IOnEditar<Email> onEditarEmail) {
        this.onEditarEmail = onEditarEmail;
    }

    @NonNull
    @Override
    public EmailClienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.email_cliente_adapter, parent, false);
        EmailClienteViewHolder emailClienteViewHolder = new EmailClienteViewHolder(view);

        return emailClienteViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull EmailClienteViewHolder holder, int position) {
        Email email = this.emails.get(position);

        holder.txtEmailCliente.setText(email.getEmail());

        // remover e-mail
        holder.btnRemoverEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removerEmail(email);
            }
        });

        // editar e-mail
        holder.btnEditarEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onEditarEmail.onEditar(email);
            }
        });
    }

    @Override
    public int getItemCount() {

        return this.emails.size();
    }

    // adiconar o e-mail na listagem
    public void adicionarEmail(Email emailAdicionar) {
        Log.d("adicionar_email", "Adicionando o e-mail: " + emailAdicionar.getEmail());

        this.emails.add(emailAdicionar);

        notifyDataSetChanged();
    }

    // remover o e-mail selecionado
    public void removerEmail(Email emailRemover) {
        int posicaoEmailRemover = 0;

        for (int i = 0; i < this.emails.size(); i++) {

            if (emailRemover.getEmail().equals(this.emails.get(i).getEmail())) {
                posicaoEmailRemover = i;
            }

        }

        this.emails.remove(posicaoEmailRemover);

        notifyDataSetChanged();
    }

    public List<Email> getEmails() {

        return this.emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;

        notifyDataSetChanged();
    }

}
