package com.example.venda_direta_app_android.views;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.adapter.EmailClienteAdapter;
import com.example.venda_direta_app_android.databinding.FragmentCadastroEmailClienteBinding;
import com.example.venda_direta_app_android.dialogs.DialogAdicionarEmailCliente;
import com.example.venda_direta_app_android.models.Cliente;
import com.example.venda_direta_app_android.models.Email;

public class CadastroEmailClienteFragment extends VendaDiretaFragment implements View.OnClickListener {

    private FragmentCadastroEmailClienteBinding binding;
    private EmailClienteAdapter emailClienteAdapter;
    private Cliente clienteSendoGerenciado;
    private Context contexto;
    private DialogAdicionarEmailCliente dialogAdicionarEmailCliente;

    public CadastroEmailClienteFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentCadastroEmailClienteBinding.inflate(inflater, container, false);

        this.contexto = container.getContext();

        // configurar o dialog de adicionar novo e-mail
        this.dialogAdicionarEmailCliente = new DialogAdicionarEmailCliente(
                this.contexto,
                email -> {
                    // validar duplicidade de e-mails

                    for (Email emailValidar : emailClienteAdapter.getEmails()) {

                        if (email.equals(emailValidar.getEmail())) {
                            apresentarAlertaErro("Esse e-mail já existe na listagem de e-mails.");

                            return;
                        }

                    }

                    Email novoEmail = new Email();

                    novoEmail.setEmail(email);
                    novoEmail.setEmailId(0);

                    emailClienteAdapter.adicionarEmail(novoEmail);
                });

        // definir o título da tela
        this.binding.tituloTela.txtTituloTela.setText("E-mails do Cliente");

        // mapear eventos de clique
        this.binding.menuTopo.bntRetornar.setOnClickListener(this);
        this.binding.menuTopo.btnAdicionarMenuTopo.setOnClickListener(this);
        this.binding.botaoProsseguir.btnProsseguir.setOnClickListener(this);
        this.binding.dadosBasicosClienteEsteira.setOnClickListener(this);
        this.binding.enderecoClienteEsteira.setOnClickListener(this);
        this.binding.telefonesClienteEsteira.setOnClickListener(this);

        // configurar o adapter e o listener para editar e-mail
        this.emailClienteAdapter = new EmailClienteAdapter(emailEditar -> {
            dialogEditarEmail(emailEditar);
        });

        // configurar RecyclerView
        this.binding.recyclerEmailsCliente.setLayoutManager(new LinearLayoutManager(this.contexto));
        this.binding.recyclerEmailsCliente.setAdapter(this.emailClienteAdapter);

        return this.binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();

        if (this.getArguments() != null) {

            if (this.getArguments().getParcelable("cliente_sendo_gerenciado") != null) {
                this.clienteSendoGerenciado = this.getArguments().getParcelable("cliente_sendo_gerenciado");

                this.emailClienteAdapter.setEmails(this.clienteSendoGerenciado.getEmails());
            }

        }

        if (this.emailClienteAdapter.getEmails().isEmpty()) {
            // apresentar texto informando que não foi informado nenhum e-mail
        } else {
            // apresentar RecyclerView com listagem dos e-mails informados até o momento
        }

    }

    /**
     * apresentar um dialog para o usuário editar o e-mail selecionado
     * @param emailEditar
     */
    private void dialogEditarEmail(Email emailEditar) {

    }

    // apresentar um dialog para o usuário adicionar um e-mail novo a listagem
    private void dialogAdicionarEmail() {
        this.dialogAdicionarEmailCliente.apresentar();
    }

    // retornar para a tela de endereço
    private void retornar() {

    }

    // prosseguir para a tela de telefones
    private void prosseguir() {

    }

    private boolean validarEmails() {
        boolean ok = true;

        return ok;
    }

    @Override
    public void onClick(View v) {

        if (v.getId() == this.binding.menuTopo.bntRetornar.getId()) {
            // clicou no botão para retornar para a tela de endereço do cliente
            this.retornar();
        }

        if (v.getId() == this.binding.menuTopo.btnAdicionarMenuTopo.getId()) {
            // clicou no botão para adicionar e-mail
            this.dialogAdicionarEmail();
        }

        if (v.getId() == this.binding.botaoProsseguir.btnProsseguir.getId()) {
            // clicou no botão para prosseguir para a tela de telefones
            this.prosseguir();
        }

        if (v.getId() == this.binding.dadosBasicosClienteEsteira.getId()) {
            // clicou no botão para retornar a tela de dados básicos
        }

        if (v.getId() == this.binding.enderecoClienteEsteira.getId()) {
            // clicou no botão para retornar para a tela de endereço do cliente
            this.retornar();
        }

        if (v.getId() == this.binding.telefonesClienteEsteira.getId()) {
            // clicou no botão para prosseguir para a tela de telefones
        }

    }

}