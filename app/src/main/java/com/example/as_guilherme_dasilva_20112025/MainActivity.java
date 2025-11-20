package com.example.as_guilherme_dasilva_20112025;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    CardView btnExcusasBdd, btnGeneradorRandom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnExcusasBdd = findViewById(R.id.btnExcusasBdd);
        btnGeneradorRandom = findViewById(R.id.btnGeneradorRandom);

        btnExcusasBdd.setOnClickListener(v ->
                startActivity(new Intent(this, BdListActivity.class))
        );

        btnGeneradorRandom.setOnClickListener(v ->
                startActivity(new Intent(this, RandomGeneratorActivity.class))
        );
    }
}