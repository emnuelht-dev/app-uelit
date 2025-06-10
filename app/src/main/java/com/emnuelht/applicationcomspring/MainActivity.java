package com.emnuelht.applicationcomspring;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.emnuelht.applicationcomspring.Activity.Home;
import com.emnuelht.applicationcomspring.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.loginButtonEntrar.setOnClickListener(view -> {
            String email = binding.loginEmail.getText().toString();
            String password = binding.loginPassword.getText().toString();

            System.out.println(email);
            System.out.println(password);
            if (email.equals("emanuel@gmail.com") && password.equals("dev")) {
                startActivity(new Intent(this, Home.class));
            } else {
                System.out.println("login ou senha invalida!");
            }
        });

//        RequestLogin requestLogin = ApiClient.getClient().create(RequestLogin.class);
//
//        requestLogin.getResponse().enqueue(new Callback<List<LoginResponse>>() {
//            @Override
//            public void onResponse(Call<List<LoginResponse>> call, Response<List<LoginResponse>> response) {
//                System.out.println(response);
//                binding.teste.setText(response.toString());
//            }
//
//            @Override
//            public void onFailure(Call<List<LoginResponse>> call, Throwable t) {
//                Log.e("API", "Falha na requisição: " + t.getMessage());
//            }
//        });

//        String texto = "text via command";
//        binding.teste.setText(texto);
    }
}