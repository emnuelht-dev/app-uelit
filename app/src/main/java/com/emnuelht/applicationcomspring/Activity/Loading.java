package com.emnuelht.applicationcomspring.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.emnuelht.applicationcomspring.databinding.ActivityLoadingBinding;

public class Loading extends AppCompatActivity {

    private ActivityLoadingBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        binding = ActivityLoadingBinding.inflate(getLayoutInflater());
        super.onCreate(savedInstanceState);
        setContentView(binding.getRoot());


    }
}