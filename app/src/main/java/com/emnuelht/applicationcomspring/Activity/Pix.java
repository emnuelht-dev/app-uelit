package com.emnuelht.applicationcomspring.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.emnuelht.applicationcomspring.databinding.ActivityPixBinding;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

public class Pix extends AppCompatActivity {

    private ActivityPixBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPixBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            String chavePixDefault = Arrays.toString(Base64.getEncoder().encode("manequinho".getBytes(StandardCharsets.UTF_8)));
            binding.chavePixDefault.setText(chavePixDefault);
        }
    }
}