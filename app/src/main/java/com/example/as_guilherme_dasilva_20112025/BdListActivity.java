package com.example.as_guilherme_dasilva_20112025;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.as_guilherme_dasilva_20112025.adapters.ExcusaBdAdapter;
import com.example.as_guilherme_dasilva_20112025.models.Excusa;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class BdListActivity extends AppCompatActivity {

    RecyclerView recyclerViewExcusasBd;
    FloatingActionButton fabAgregar;
    Toolbar toolbar;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bd_list);

        recyclerViewExcusasBd = findViewById(R.id.recyclerViewExcusasBd);
        fabAgregar = findViewById(R.id.fabAgregar);
        toolbar = findViewById(R.id.toolbar);
        db = new DBHelper(this);

        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        fabAgregar.setOnClickListener(v ->
                startActivity(new Intent(this, AgregarBdActivity.class))
        );

        cargarLista();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista(){
        ArrayList<Excusa> lista = db.obtenerExcusas();
        recyclerViewExcusasBd.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewExcusasBd.setAdapter(new ExcusaBdAdapter(lista,
                excusa -> {
                    Intent i = new Intent(this, EditarBdActivity.class);
                    i.putExtra("id", excusa.getId());
                    startActivity(i);
                },
                excusa -> {
                    db.eliminarExcusa(excusa.getId());
                    Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
                    cargarLista();
                }
        ));
    }
}

