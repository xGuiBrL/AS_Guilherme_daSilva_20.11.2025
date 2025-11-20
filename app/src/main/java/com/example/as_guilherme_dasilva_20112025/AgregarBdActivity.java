package com.example.as_guilherme_dasilva_20112025;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;

import com.example.as_guilherme_dasilva_20112025.R;
import com.google.android.material.textfield.TextInputEditText;

public class AgregarBdActivity extends AppCompatActivity {

    TextInputEditText etExcusa;
    Spinner spinnerCategoriaAgregar;
    AppCompatButton btnAgregar, btnCancelar;
    Toolbar toolbar;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_bd);

        etExcusa = findViewById(R.id.etExcusa);
        spinnerCategoriaAgregar = findViewById(R.id.spinnerCategoriaAgregar);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnCancelar = findViewById(R.id.btnCancelar);
        toolbar = findViewById(R.id.toolbar);
        db = new DBHelper(this);

        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categorias, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoriaAgregar.setAdapter(adapter);

        btnAgregar.setOnClickListener(v -> {
            String excusa = etExcusa.getText().toString().trim();
            String categoria = spinnerCategoriaAgregar.getSelectedItem().toString();

            if(excusa.isEmpty()){
                Toast.makeText(this, "La excusa es obligatoria", Toast.LENGTH_SHORT).show();
                return;
            }

            db.insertarExcusa(excusa, categoria);
            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}

