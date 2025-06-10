package com.emnuelht.applicationcomspring.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.emnuelht.applicationcomspring.databinding.ActivityTrasnferirBinding;

public class Trasnferir extends AppCompatActivity {

    private ActivityTrasnferirBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTrasnferirBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

    }
}