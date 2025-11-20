package com.example.as_guilherme_dasilva_20112025;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RandomGeneratorActivity extends AppCompatActivity {

    Spinner spinnerCategoriaRandom;
    AppCompatButton btnGenerar;
    TextView tvExcusaGenerada, tvCategoriaGenerada;
    CardView cardResultado;
    Toolbar toolbar;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random_generator);

        spinnerCategoriaRandom = findViewById(R.id.spinnerCategoriaRandom);
        btnGenerar = findViewById(R.id.btnGenerar);
        tvExcusaGenerada = findViewById(R.id.tvExcusaGenerada);
        tvCategoriaGenerada = findViewById(R.id.tvCategoriaGenerada);
        cardResultado = findViewById(R.id.cardResultado);
        toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categorias, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoriaRandom.setAdapter(adapter);

        btnGenerar.setOnClickListener(v -> generarExcusa());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdownNow();
    }

    private void generarExcusa() {
        String categoriaSeleccionada = spinnerCategoriaRandom.getSelectedItem().toString();
        String categoriaApi = convertirCategoria(categoriaSeleccionada);
        String apiUrl = "https://excuser-three.vercel.app/v1/excuse/" + categoriaApi;

        executorService.execute(() -> {
            HttpURLConnection con = null;
            try{
                URL url = new URL(apiUrl);
                con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("GET");

                StringBuilder respuesta = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                    String linea;
                    while((linea = reader.readLine()) != null) {
                        respuesta.append(linea);
                    }
                }

                JSONArray array = new JSONArray(respuesta.toString());
                if(array.length() > 0){
                    JSONObject obj = array.getJSONObject(0);
                    String excusa = obj.optString("excuse", "");
                    String categoria = obj.optString("category", categoriaSeleccionada);

                    runOnUiThread(() -> {
                        tvExcusaGenerada.setText(excusa);
                        tvCategoriaGenerada.setText(categoria);
                        tvCategoriaGenerada.setVisibility(android.view.View.VISIBLE);
                        cardResultado.setVisibility(android.view.View.VISIBLE);
                    });
                }
            } catch (Exception e){
                runOnUiThread(() ->
                        Toast.makeText(this, "Error al cargar: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
                e.printStackTrace();
            } finally {
                if (con != null) {
                    con.disconnect();
                }
            }
        });
    }

    private String convertirCategoria(String categoria) {
        switch(categoria){
            case "Familia": return "family";
            case "Oficina": return "office";
            case "Niños": return "children";
            case "Universidad": return "college";
            case "Fiesta": return "party";
            case "Divertido": return "funny";
            case "Increíble": return "unbelievable";
            case "Desarrolladores": return "developers";
            case "Videojuegos": return "gaming";
            default: return "family";
        }
    }
}

