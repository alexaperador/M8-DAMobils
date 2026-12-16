package com.example.preullum;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private final List<PreuHora> preuList = new ArrayList<>();
    private PreuAdapter adapter;
    private PreusDbHelper dbHelper;
    private TextView txtInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new PreusDbHelper(this);
        txtInfo = findViewById(R.id.txtInfo);

        ListView listView = findViewById(R.id.listView);
        adapter = new PreuAdapter(this, preuList);
        listView.setAdapter(adapter);

        findViewById(R.id.btnActualizar).setOnClickListener(v -> getPreus());

        String hoy = fechaHoy();
        if (hoy.equals(PreferencesManager.cargarFechaActualizacion(this))) {
            mostrarPreus(dbHelper.cargarPreus(), "Datos de la BBDD local (" + hoy + ")");
        } else {
            getPreus();
        }
    }

    private void getPreus() {
        String hoy = fechaHoy();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(PreusService.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        PreusService preusService = retrofit.create(PreusService.class);
        Call<PreusResponse> call = preusService.getPreus(hoy + "T00:00", hoy + "T23:59", "hour");

        call.enqueue(new Callback<PreusResponse>() {
            @Override
            public void onResponse(@NonNull Call<PreusResponse> call, @NonNull Response<PreusResponse> response) {
                if (response.body() == null) {
                    Toast.makeText(MainActivity.this, "Error al leer la API", Toast.LENGTH_LONG).show();
                    return;
                }
                List<PreuHora> preus = new ArrayList<>();
                for (PreusResponse.Value v : response.body().getIncluded().get(0).getAttributes().getValues()) {
                    int hora = Integer.parseInt(v.getDatetime().substring(11, 13));
                    preus.add(new PreuHora(hora, v.getValue()));
                }
                dbHelper.guardarPreus(hoy, preus);
                PreferencesManager.guardarFechaActualizacion(MainActivity.this, hoy);
                mostrarPreus(preus, "Datos leidos de la API (" + hoy + ")");
            }

            @Override
            public void onFailure(@NonNull Call<PreusResponse> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void mostrarPreus(List<PreuHora> preus, String info) {
        preuList.clear();
        preuList.addAll(preus);
        adapter.notifyDataSetChanged();
        txtInfo.setText(info);
    }

    private String fechaHoy() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }
}