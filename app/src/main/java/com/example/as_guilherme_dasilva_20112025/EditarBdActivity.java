package com.example.as_guilherme_dasilva_20112025;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;

import com.example.as_guilherme_dasilva_20112025.models.Excusa;
import com.google.android.material.textfield.TextInputEditText;

public class EditarBdActivity extends AppCompatActivity {

    TextView tvIdEditar;
    TextInputEditText etExcusaEditar;
    Spinner spinnerCategoriaEditar;
    AppCompatButton btnActualizar, btnCancelarEditar;
    Toolbar toolbar;
    DBHelper db;
    Excusa excusa;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_bd);

        tvIdEditar = findViewById(R.id.tvIdEditar);
        etExcusaEditar = findViewById(R.id.etExcusaEditar);
        spinnerCategoriaEditar = findViewById(R.id.spinnerCategoriaEditar);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelarEditar = findViewById(R.id.btnCancelarEditar);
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
        spinnerCategoriaEditar.setAdapter(adapter);

        id = getIntent().getIntExtra("id", -1);
        excusa = db.obtenerExcusaPorId(id);

        if(excusa != null){
            tvIdEditar.setText(String.valueOf(excusa.getId()));
            etExcusaEditar.setText(excusa.getExcusa());

            ArrayAdapter<CharSequence> spinnerAdapter = (ArrayAdapter<CharSequence>) spinnerCategoriaEditar.getAdapter();
            int position = spinnerAdapter.getPosition(excusa.getCategoria());
            if(position >= 0){
                spinnerCategoriaEditar.setSelection(position);
            }
        }

        btnActualizar.setOnClickListener(v -> {
            String excusa = etExcusaEditar.getText().toString().trim();
            String categoria = spinnerCategoriaEditar.getSelectedItem().toString();

            if(excusa.isEmpty()){
                Toast.makeText(this, "La excusa es obligatoria", Toast.LENGTH_SHORT).show();
                return;
            }

            db.actualizarExcusa(id, excusa, categoria);
            Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnCancelarEditar.setOnClickListener(v -> finish());
    }
}

