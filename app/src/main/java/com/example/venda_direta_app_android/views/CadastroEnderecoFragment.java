package com.example.venda_direta_app_android.views;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.databinding.FragmentCadastroEnderecoBinding;
import com.example.venda_direta_app_android.models.Cliente;
import com.example.venda_direta_app_android.models.Endereco;
import com.example.venda_direta_app_android.utils.ValidaCep;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CadastroEnderecoFragment extends VendaDiretaFragment implements View.OnClickListener {

    private Context contexto;
    private FragmentCadastroEnderecoBinding binding;
    private Cliente clienteSendoGerenciado;
    private List<String> estados = new ArrayList<>();

    public CadastroEnderecoFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.binding = FragmentCadastroEnderecoBinding.inflate(inflater, container, false);

        this.contexto = container.getContext();

        if (this.getArguments() != null) {

            if (this.getArguments().getParcelable("cliente_sendo_gerenciado") != null) {
                this.clienteSendoGerenciado = this.getArguments()
                        .getParcelable("cliente_sendo_gerenciado", Cliente.class);

                this.clienteSendoGerenciado.apresentar();
            }

        }

        this.binding.tituloTela.txtTituloTela.setText("Cadastro de Endereço");

        // esconder o botão de adicionar no menu do topo
        this.binding.menuTopo.btnAdicionarMenuTopo.setVisibility(View.GONE);

        // configurar spinner com as ufs
        this.configurarSpinnerUnidadesFederativas();

        // mapear eventos de clique
        this.binding.botaoProsseguir.btnProsseguir.setOnClickListener(this);
        this.binding.menuTopo.bntRetornar.setOnClickListener(this);
        this.binding.dadosBasicosClienteEsteira.setOnClickListener(this);
        this.binding.emailsClienteEsteira.setOnClickListener(this);
        this.binding.telefonesClienteEsteira.setOnClickListener(this);

        return this.binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();

        if (this.clienteSendoGerenciado != null) {

            if (this.clienteSendoGerenciado.getEndereco() != null) {
                // preencher os campos do endereço com os dados informados até agora
                this.binding.edtCepEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getCep());
                this.binding.edtLogradouroEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getLogradouro());
                this.binding.edtComplementoEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getComplemento());
                this.binding.edtCidadeEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getCidade());
                this.binding.edtBairroEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getBairro());
                this.binding.edtNumeroEnderecoCliente.setText(this.clienteSendoGerenciado.getEndereco().getNumero());

                int posicaoEstadoSelecionado = 0;

                if (!this.clienteSendoGerenciado.getEndereco().getUf().isBlank()) {

                    for (int i = 0; i < this.estados.size(); i++) {

                        if (this.clienteSendoGerenciado.getEndereco().getUf().equals(
                                this.estados.get(i)
                        )) {
                            posicaoEstadoSelecionado = i;
                        }

                    }

                }

                this.binding.spnEstadoEnderecoCliente.setSelection(posicaoEstadoSelecionado);
            }

        }

    }

    private void configurarSpinnerUnidadesFederativas() {
        // definindo os estados
        estados.add("Acre");
        estados.add("Alagoas");
        estados.add("Amapá");
        estados.add("Amazonas");
        estados.add("Bahia");
        estados.add("Ceará");
        estados.add("Distrito Federal");
        estados.add("Espírito Santo");
        estados.add("Goiás");
        estados.add("Maranhão");
        estados.add("Mato Grosso");
        estados.add("Mato Grosso do Sul");
        estados.add("Minas Gerais");
        estados.add("Pará");
        estados.add("Paraíba");
        estados.add("Paraná");
        estados.add("Pernambuco");
        estados.add("Piauí");
        estados.add("Rio de Janeiro");
        estados.add("Rio Grande do Norte");
        estados.add("Rio Grande do Sul");
        estados.add("Rondônia");
        estados.add("Roraima");
        estados.add("Santa Catarina");
        estados.add("São Paulo");
        estados.add("Sergipe");
        estados.add("Tocantins");

        ArrayAdapter<String> adapterEstadosBrasil = new ArrayAdapter<>(
                this.contexto,
                android.R.layout.simple_spinner_dropdown_item,
                this.estados
        );

        this.binding.spnEstadoEnderecoCliente.setAdapter(adapterEstadosBrasil);

        for (int i = 0; i < this.estados.size(); i++) {

            if (this.estados.get(i).equals("São Paulo")) {
                // por padrão, começar com são paulo marcado
                this.binding.spnEstadoEnderecoCliente.setSelection(i);
            }

        }

    }

    // retornar para a tela de dados básicos do cliente
    private void retornar() {

        if (this.clienteSendoGerenciado != null && this.clienteSendoGerenciado.getEndereco() == null) {
            this.clienteSendoGerenciado.setEndereco(new Endereco());
        }

        Endereco endereco = this.clienteSendoGerenciado.getEndereco();

        endereco.setCep(this.binding.edtCepEnderecoCliente.getText().toString());
        endereco.setLogradouro(this.binding.edtLogradouroEnderecoCliente.getText().toString());
        endereco.setComplemento(this.binding.edtComplementoEnderecoCliente.getText().toString());
        endereco.setCidade(this.binding.edtCidadeEnderecoCliente.getText().toString());
        endereco.setBairro(this.binding.edtBairroEnderecoCliente.getText().toString());
        endereco.setNumero(this.binding.edtNumeroEnderecoCliente.getText().toString());
        endereco.setUf(this.binding.spnEstadoEnderecoCliente.getSelectedItem().toString());

        Bundle argumentos = new Bundle();

        argumentos.putParcelable("cliente_sendo_gerenciado", this.clienteSendoGerenciado);

        super.redirecionar(new CadastroClienteFragment(), argumentos);
    }

    private Boolean validarCampos() {
        boolean ok = true;

        String cep        = this.binding.edtCepEnderecoCliente.getText().toString();
        String logradouro = this.binding.edtLogradouroEnderecoCliente.getText().toString();
        String cidade     = this.binding.edtCidadeEnderecoCliente.getText().toString();
        String bairro     = this.binding.edtBairroEnderecoCliente.getText().toString();
        String numero     = this.binding.edtNumeroEnderecoCliente.getText().toString();

        if (cep.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe o cep.");
        } else if (!ValidaCep.validar(cep)) {
            ok = false;

            super.apresentarAlertaErro("Cep inválido.");
        } else if (logradouro.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe o logradouro.");
        } else if (cidade.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe a cidade.");
        } else if (bairro.isBlank()) {
            ok = false;

            super.apresentarAlertaErro("Informe o bairro.");
        } else if (!numero.isBlank() && !ValidaCep.validar(numero)) {
            ok = false;

            super.apresentarAlertaErro("Número inválido.");
        }

        return ok;
    }

    // prosseguir para a tela de cadastro de e-mails
    private void prosseguir() {

        try {

            if (this.validarCampos()) {

                if (this.clienteSendoGerenciado.getEndereco() == null) {
                    this.clienteSendoGerenciado.setEndereco(new Endereco());
                }

                Endereco endereco = this.clienteSendoGerenciado.getEndereco();

                endereco.setCep(this.binding.edtCepEnderecoCliente.getText().toString());
                endereco.setLogradouro(this.binding.edtLogradouroEnderecoCliente.getText().toString());
                endereco.setComplemento(this.binding.edtComplementoEnderecoCliente.getText().toString());
                endereco.setCidade(this.binding.edtCidadeEnderecoCliente.getText().toString());
                endereco.setBairro(this.binding.edtBairroEnderecoCliente.getText().toString());
                endereco.setNumero(this.binding.edtNumeroEnderecoCliente.getText().toString());
                endereco.setUf(this.binding.spnEstadoEnderecoCliente.getSelectedItem().toString());

                Bundle argumentos = new Bundle();

                argumentos.putParcelable("cliente_sendo_gerenciado", this.clienteSendoGerenciado);

                super.redirecionar(new CadastroEmailClienteFragment(), argumentos);
            }

        } catch (Exception e) {
            Log.e("erro_endereco", e.getMessage());

            super.apresentarAlertaErro("Erro ao tentar-se prosseguir com o endereço, tente novamente.");
        }

    }

    // prosseguir para a tela de cadastro de telefones
    private void prosseguirTelaCadastroTelefones() {

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == this.binding.menuTopo.bntRetornar.getId()) {
            // clicou no botão de retornar
            this.retornar();
        } else if (v.getId() == this.binding.botaoProsseguir.btnProsseguir.getId()) {
            // clicou no botão para prosseguir
            this.prosseguir();
        } else if (v.getId() == this.binding.dadosBasicosClienteEsteira.getId()) {
            // clicou no botão para retornar para a tela de dados básicos
            this.retornar();
        } else if (v.getId() == this.binding.emailsClienteEsteira.getId()) {
            // clicou no botão para prosseguir para a tela de e-mails
            this.prosseguir();
        } else if (v.getId() == this.binding.telefonesClienteEsteira.getId()) {
            // clicou no botão para prosseguir para a tela de telefones
            this.prosseguirTelaCadastroTelefones();
        }

    }

}