package com.example.proyecto2rvij_7s21;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
        Spinner spinner;
        Button btnAgregar, btnAplicar;
        ConstraintLayout layout;
        ArrayList<String> colorNames = new ArrayList<>();
        HashMap<String, String> colorMap = new HashMap<>();
        ArrayAdapter<String> adapter;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            spinner = findViewById(R.id.defcolor);
            btnAgregar = findViewById(R.id.agregarcolor);
            btnAplicar = findViewById(R.id.aplicar);
            layout = findViewById(R.id.main);

            adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, colorNames);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(adapter);

            btnAgregar.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, agregacolor.class);
                startActivityForResult(intent, 1);
            });

            btnAplicar.setOnClickListener(v -> {
                String selectedColor = (String) spinner.getSelectedItem();
                if (selectedColor != null && colorMap.containsKey(selectedColor)) {
                    String rgbValue = colorMap.get(selectedColor);
                    try {
                        layout.setBackgroundColor(Color.parseColor(rgbValue));
                    } catch (IllegalArgumentException e) {
                        Toast.makeText(this, "Color inválido: " + rgbValue, Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

        @Override
        protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
                String name = data.getStringExtra("colorName");
                String value = data.getStringExtra("colorValue");
                if (name != null && value != null) {
                    colorNames.add(name);
                    colorMap.put(name, value);
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }