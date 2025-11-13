package com.example.proyecto2rvij_7s21;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class agregacolor extends AppCompatActivity {

    EditText etNombreColor, etValorHex;
    Button btnAgregar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregacolor);

        etNombreColor = findViewById(R.id.color);
        etValorHex = findViewById(R.id.hexa);
        btnAgregar = findViewById(R.id.agregar);
        btnCancelar = findViewById(R.id.cancelar);

        btnAgregar.setOnClickListener(v -> {
            String nombre = etNombreColor.getText().toString().trim();
            String hex = etValorHex.getText().toString().trim();

            if (!nombre.isEmpty() && hex.matches("^#([A-Fa-f0-9]{6})$")) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("colorName", nombre);
                resultIntent.putExtra("colorValue", hex);
                setResult(RESULT_OK, resultIntent);
                finish();
            } else {
                Toast.makeText(this, "Nombre o color inválido. Usa formato #RRGGBB", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelar.setOnClickListener(v -> {
            etNombreColor.setText("");
            etValorHex.setText("");
            finish();
        });
    }
}