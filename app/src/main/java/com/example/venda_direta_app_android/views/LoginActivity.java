package com.example.venda_direta_app_android.views;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.example.venda_direta_app_android.MainActivity;
import com.example.venda_direta_app_android.R;
import com.example.venda_direta_app_android.models.Usuario;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edtLogin;
    private EditText edtSenha;
    private AppCompatButton btnEntrar;
    private LinearLayout loaderLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // mapear elementos de interface
        this.edtLogin = this.findViewById(R.id.edt_login);
        this.edtSenha = this.findViewById(R.id.edt_senha);
        this.btnEntrar = this.findViewById(R.id.btn_entrar);
        this.loaderLogin = this.findViewById(R.id.loader_login);

        this.btnEntrar.setOnClickListener(this);
    }

    // apresentar uma SnackBar com o erro informado
    private void apresentarAlertaErro(String erro) {

    }

    private Boolean validarCampos() {
        Boolean ok = true;

        String login = this.edtLogin.getText().toString();
        String senha = this.edtSenha.getText().toString();

        if (login.isEmpty()) {
            ok = false;
            this.apresentarAlertaErro("Informe o login.");
        } else if (senha.isEmpty()) {
            ok = false;
            this.apresentarAlertaErro("Informe a senha.");
        }

        return ok;
    }

    // realizar login no servidor
    private void login() {

        try {

            if (this.validarCampos()) {
                String login = this.edtLogin.getText().toString().trim();
                String senha = this.edtSenha.getText().toString().trim();

                Usuario usuario = new Usuario(login, senha);

                startActivity(new Intent(this, MainActivity.class));
                finish();
            }

        } catch (Exception e) {
            Log.e("erro_login", e.getMessage());
            e.printStackTrace();
        }

    }

    private void apresentarLoader() {
        this.loaderLogin.setVisibility(View.VISIBLE);

        this.controlarHabilitarDesabilitarCampos(false);
    }

    private void esconderLoader() {
        this.loaderLogin.setVisibility(View.GONE);

        this.controlarHabilitarDesabilitarCampos(true);
    }

    private void controlarHabilitarDesabilitarCampos(boolean habilitar) {

        if (habilitar) {
            // habilitar os campos e o botão de login
            this.edtLogin.setEnabled(true);
            this.edtSenha.setEnabled(true);
            this.btnEntrar.setEnabled(true);
        } else {
            // desabilitar os campos e o botão de login
            this.edtLogin.setEnabled(false);
            this.edtSenha.setEnabled(false);
            this.btnEntrar.setEnabled(false);
        }

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.btn_entrar) {
            // realizar login
            this.login();
        }

    }

}