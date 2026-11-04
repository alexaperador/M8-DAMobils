package com.example.emailcontacto;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        Spinner tipoConsulta = findViewById(R.id.tipoConsulta);

        Button prepararCorreo = findViewById(R.id.prepararCorreo);

        List<String> tipos = List.of("Consulta", "Reclamo", "Sugerencia");
        tipoConsulta.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tipos));

        prepararCorreo.setOnClickListener(v -> {
            String tipoConsultaSeleccionado = tipoConsulta.getSelectedItem().toString();
            EditText nombre = findViewById(R.id.nombre);
            EditText correoContacto = findViewById(R.id.correoContacto);
            EditText mensajeTexto = findViewById(R.id.mensajeTexto);
            CheckBox enviarCopia = findViewById(R.id.enviarCopia);

            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{correoContacto.getText().toString()});
            intent.putExtra(Intent.EXTRA_SUBJECT, tipoConsultaSeleccionado + " de " + nombre.getText().toString());
            intent.putExtra(Intent.EXTRA_TEXT, mensajeTexto.getText().toString());
            if (enviarCopia.isChecked()) {
                intent.putExtra(Intent.EXTRA_CC, new String[]{correoContacto.getText().toString()});
            }
            startActivity(intent);
        });
    }
}