package com.example.juanydilena.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.juanydilena.MainActivity;
import com.example.juanydilena.R;
import com.example.juanydilena.database.DatabaseHelper;
import com.example.juanydilena.model.Registro;

public class FormActivity extends AppCompatActivity {

    private Spinner spinnerSexo;
    private EditText etNacionalidad;
    private Switch switchHuellas;
    private Switch switchIris;
    private Button btnSubmit;
    private long startTimeMillis;

    private Button btnBackMain;

    // Nuevo: array local de opciones de sexo
    private static final String[] SEXO_ARRAY = new String[] { "Masculino", "Femenino", "Otro" };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        spinnerSexo = findViewById(R.id.spinnerSexo);
        etNacionalidad = findViewById(R.id.etNacionalidad);
        switchHuellas = findViewById(R.id.switchHuellas);
        switchIris = findViewById(R.id.switchIris);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnBackMain = findViewById(R.id.btnBackMain);

        // Spinner simple: usar array local en lugar de recurso R.array.sexo_array
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, SEXO_ARRAY);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSexo.setAdapter(adapter);

        startTimeMillis = System.currentTimeMillis();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submitRegistro();
            }
        });

        btnBackMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(FormActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }

    private void submitRegistro() {
        String sexo = spinnerSexo.getSelectedItem() != null ? spinnerSexo.getSelectedItem().toString() : "";
        String nacionalidad = etNacionalidad.getText().toString().trim();
        String huellas = switchHuellas.isChecked() ? "si" : "no";
        String iris = switchIris.isChecked() ? "si" : "no";

        if (sexo.isEmpty() || nacionalidad.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos obligatorios.", Toast.LENGTH_SHORT).show();
            return;
        }

        double tiempoSeg = (System.currentTimeMillis() - startTimeMillis) / 1000.0;
        if (tiempoSeg <= 0) {
            Toast.makeText(this, "Tiempo inválido.", Toast.LENGTH_SHORT).show();
            return;
        }

        Registro r = new Registro(sexo, nacionalidad, huellas, iris, tiempoSeg);

        long id = DatabaseHelper.getInstance(this).insertRegistro(r);
        if (id > 0) {
            Toast.makeText(this, "Registro guardado (" + String.format("%.2f", tiempoSeg) + " s).", Toast.LENGTH_SHORT).show();
            finish(); // vuelve a lista o actividad previa
        } else {
            Toast.makeText(this, "Error al guardar registro.", Toast.LENGTH_SHORT).show();
        }
    }
}
