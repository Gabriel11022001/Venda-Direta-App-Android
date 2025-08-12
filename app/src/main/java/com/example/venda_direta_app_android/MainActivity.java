package com.example.venda_direta_app_android;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.venda_direta_app_android.databinding.ActivityMainBinding;
import com.example.venda_direta_app_android.views.HomeFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        this.binding = ActivityMainBinding.inflate(this.getLayoutInflater());

        setContentView(this.binding.getRoot());

        this.controlarFragmentInicial();
    }

    /**
     * quando o usuário acessar a activity home, redirecionar o mesmo
     * para o fragmento HomeFragment
     */
    private void controlarFragmentInicial() {
        HomeFragment homeFragment = new HomeFragment();

        this.getSupportFragmentManager()
                .beginTransaction()
                .replace(this.binding.fragmentContainerVendaDireta.getId(), homeFragment)
                .addToBackStack(null)
                .commit();
    }

}