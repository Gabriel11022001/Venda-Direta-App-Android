package com.example.venda_direta_app_android.views;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.venda_direta_app_android.R;

public class SplashActivity extends AppCompatActivity {

    private final int tempoRedirecionarUsuarioTelaLogin = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        this.redirecionarTelaLogin();
    }

    private void redirecionarTelaLogin() {

        Handler handler = new Handler();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(intent);

                finish();
            }
        }, this.tempoRedirecionarUsuarioTelaLogin);

    }

}