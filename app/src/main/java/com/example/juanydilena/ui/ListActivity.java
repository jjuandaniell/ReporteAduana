package com.example.juanydilena.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.juanydilena.MainActivity;
import com.example.juanydilena.R;
import com.example.juanydilena.database.DatabaseHelper;
import com.example.juanydilena.model.Registro;
import java.util.ArrayList;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private ListView listView;
    private TextView tvPromedio;
    private Button btnNuevo;
    private Button btnBackMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        listView = findViewById(R.id.listViewRegistros);
        tvPromedio = findViewById(R.id.tvPromedio);
        btnNuevo = findViewById(R.id.btnNuevo);
        btnBackMain = findViewById(R.id.btnBackMain);

        btnNuevo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(ListActivity.this, FormActivity.class);
                startActivity(i);
            }
        });

        btnBackMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(ListActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    // Cambiado: manejo defensivo de errores, lista vacía y NaN en promedio
    private void loadData() {
        try {
            List<Registro> registros = DatabaseHelper.getInstance(this).getAllRegistros();
            List<String> lines = new ArrayList<>();
            if (registros == null || registros.isEmpty()) {
                lines.add("No hay registros guardados.");
            } else {
                for (Registro r : registros) {
                    lines.add(r.toString());
                }
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lines);
            listView.setAdapter(adapter);

            double avg = DatabaseHelper.getInstance(this).getAverageTime();
            if (Double.isNaN(avg)) {
                avg = 0.0;
            }
            tvPromedio.setText("Promedio: " + String.format("%.2f", avg) + " s");
        } catch (Exception e) {
            e.printStackTrace();
            // Mensaje mínimo al usuario y estado consistente
            tvPromedio.setText("Promedio: --");
            List<String> err = new ArrayList<>();
            err.add("Error al cargar registros.");
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, err);
            listView.setAdapter(adapter);
            Toast.makeText(this, "Error al acceder a la base de datos.", Toast.LENGTH_SHORT).show();
        }
    }
}
