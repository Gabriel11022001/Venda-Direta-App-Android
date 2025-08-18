package com.example.venda_direta_app_android.views;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.databinding.FragmentCadastroCategoriaBinding;
import com.example.venda_direta_app_android.databinding.FragmentCadastroClienteBinding;
import com.example.venda_direta_app_android.models.Cliente;
import com.example.venda_direta_app_android.utils.DesabilitaCampo;
import com.example.venda_direta_app_android.utils.ValidaCpf;
import com.example.venda_direta_app_android.utils.ValidaDataNascimento;

import java.util.ArrayList;

public class CadastroClienteFragment extends VendaDiretaFragment implements View.OnClickListener {

    private int idClienteEditar = 0;
    private FragmentCadastroClienteBinding binding;
    private Context contexto;
    private Cliente clienteSendoGerenciado;

    public CadastroClienteFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentCadastroClienteBinding.inflate(inflater, container, false);

        this.contexto = container.getContext();

        if (this.getArguments() != null) {
            this.idClienteEditar = this.getArguments().getInt("id_cliente_editar");
        }

        // definir o título da tela
        if (this.idClienteEditar == 0) {
            this.binding.tituloTela.txtTituloTela.setText("Cadastro de Cliente");
        } else {
            this.binding.tituloTela.txtTituloTela.setText("Edição de Cliente");
        }

        // desabilitar o campo de cpf
        if (this.idClienteEditar != 0) {
            DesabilitaCampo.desabilitar(this.binding.edtCpf, this.contexto);
        }

        // esconder o botão de adicionar do menu do topo
        this.binding.menuTopo.btnAdicionarMenuTopo.setVisibility(View.GONE);

        if (this.getArguments() != null) {

            if (this.getArguments().getParcelable("cliente_sendo_gerenciado") != null) {
                this.clienteSendoGerenciado = this.getArguments()
                        .getParcelable("cliente_sendo_gerenciado", Cliente.class);
            }

        }

        // mapear eventos de clique
        this.binding.menuTopo.bntRetornar.setOnClickListener(this);
        this.binding.botaoProsseguir.btnProsseguir.setOnClickListener(this);
        this.binding.enderecoClienteEsteira.setOnClickListener(this);
        this.binding.telefonesClienteEsteira.setOnClickListener(this);
        this.binding.emailsClienteEsteira.setOnClickListener(this);

        return this.binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();

        preencherCamposDadosClienteSendoGerenciado();
    }

    private void preencherCamposDadosClienteSendoGerenciado() {

        if (this.clienteSendoGerenciado != null) {
            this.binding.edtNomeCompleto.setText(this.clienteSendoGerenciado.getNomeCompleto().trim());
            this.binding.edtCpf.setText(this.clienteSendoGerenciado.getCpf().trim());
            this.binding.edtDataNascimento.setText(this.clienteSendoGerenciado.getDataNascimento().trim());

            if (this.clienteSendoGerenciado.getStatus()) {
                this.binding.rbClienteAtivo.setChecked(true);
                this.binding.rbClienteInativo.setChecked(false);
            } else {
                this.binding.rbClienteAtivo.setChecked(false);
                this.binding.rbClienteInativo.setChecked(true);
            }

        }

    }

    private void retornar() {

    }

    private void prosseguir() {

        try {

            if (this.validarDados()) {

                // validar se existe outro cliente cadastrado com o mesmo cpf

                if (this.clienteSendoGerenciado == null) {
                    this.clienteSendoGerenciado = new Cliente();
                    this.clienteSendoGerenciado.setEmails(new ArrayList<>());
                    this.clienteSendoGerenciado.setTelefones(new ArrayList<>());
                    this.clienteSendoGerenciado.setEndereco(null);
                }

                this.clienteSendoGerenciado.setNomeCompleto(this.binding.edtNomeCompleto.getText().toString());
                this.clienteSendoGerenciado.setCpf(this.binding.edtCpf.getText().toString());
                this.clienteSendoGerenciado.setDataNascimento(this.binding.edtDataNascimento.getText().toString());
                this.clienteSendoGerenciado.setStatus(this.binding.rbClienteAtivo.isChecked());

                if (this.idClienteEditar != 0) {
                    this.clienteSendoGerenciado.setClienteId(this.idClienteEditar);
                } else {
                    this.clienteSendoGerenciado.setClienteId(0);
                }

                Bundle parametros = new Bundle();

                parametros.putParcelable("cliente_sendo_gerenciado", clienteSendoGerenciado);

                // acessar a tela de cadastro de endereço
                VendaDiretaFragment fragmentCadastroEndereco = new CadastroEnderecoFragment();

                super.redirecionar(fragmentCadastroEndereco, parametros);
            }

        } catch (Exception e) {
            Log.e("erro_prosseguir", e.getMessage());

            super.apresentarAlertaErro("Erro: " + e.getMessage());
        }

    }

    /**
     * validar o nome completo, cpf e data de nascimento do cliente
     */
    private boolean validarDados() {
        boolean ok = true;

        String nomeCompletoCliente   = this.binding.edtNomeCompleto.getText().toString();
        String cpfCliente            = this.binding.edtCpf.getText().toString();
        String dataNascimentoCliente = this.binding.edtDataNascimento.getText().toString();

        if (nomeCompletoCliente.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe o nome completo do cliente.");
        } else if (nomeCompletoCliente.length() < 3) {
            ok = false;

            super.apresentarAlertaErro("O nome completo do cliente deve possuir no mínimo 3 caractares.");
        } else if (cpfCliente.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe o cpf do cliente.");
        } else if (!ValidaCpf.validarCpf(cpfCliente)) {
            ok = false;

            super.apresentarAlertaErro("O cpf " + cpfCliente + " é inválido.");
        } else if (dataNascimentoCliente.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe a data de nascimento do cliente.");
        } else if (!ValidaDataNascimento.validarDataNascimento(dataNascimentoCliente)) {
            ok = false;

            super.apresentarAlertaErro("Data de nascimento inválida.");
        }

        return ok;
    }

    // transitar para outra tela na esteira do cadastro do cliente
    private void transitar(VendaDiretaFragment fragment, Bundle dadosTransitar) {

        try {

            if (this.validarDados()) {

                // validar se existe outro cliente no servidor com o mesmo cpf

            }

        } catch (Exception e) {
            Log.e("erro_transitar", e.getMessage());

            super.apresentarAlertaErro("Erro ao tentar-se transitar para outra tela.");
        }

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == this.binding.menuTopo.bntRetornar.getId()) {
            // clicou no botão de retornar
            this.retornar();
        } else if (v.getId() == this.binding.botaoProsseguir.btnProsseguir.getId()) {
            // clicou no botão para prosseguir
            this.prosseguir();
        } else if (v.getId() == this.binding.enderecoClienteEsteira.getId()) {
            // clicou no botão para prosseguir para a tela de endereço
            this.prosseguir();
        } else if (v.getId() == this.binding.emailsClienteEsteira.getId()) {
            // clicou no botão para ir para a tela de e-mails
        } else if (v.getId() == this.binding.telefonesClienteEsteira.getId()) {
            // clicou no botão para ir para a tela de telefones
        }

    }

}