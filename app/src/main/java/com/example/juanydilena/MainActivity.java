package com.example.juanydilena;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.juanydilena.ui.FormActivity;
import com.example.juanydilena.ui.ListActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Activar modo edge-to-edge de forma compatible
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        setContentView(R.layout.activity_main);

        // Aplicar padding según insets al contenedor root (id: main)
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) View root = findViewById(R.id.main);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return WindowInsetsCompat.CONSUMED;
            });
        }

        // Botones: abrir FormActivity y ListActivity
        Button btnOpenForm = findViewById(R.id.btnOpenForm);
        Button btnOpenList = findViewById(R.id.btnOpenList);

        if (btnOpenForm != null) {
            btnOpenForm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(MainActivity.this, FormActivity.class);
                    startActivity(i);
                }
            });
        }

        if (btnOpenList != null) {
            btnOpenList.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(MainActivity.this, ListActivity.class);
                    startActivity(i);
                }
            });
        }
    }
}