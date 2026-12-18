package com.manabi.platanon;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RecuperarPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperar_password);

        EditText etCorreo = findViewById(R.id.etCorreoRecuperar);
        View cardConfirmacion = findViewById(R.id.cardConfirmacionEnlace);

        findViewById(R.id.btnVolverRecuperar).setOnClickListener(v -> finish());
        findViewById(R.id.btnEnviarEnlace).setOnClickListener(v -> {
            if (etCorreo.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Ingresa tu correo electrónico", Toast.LENGTH_SHORT).show();
                return;
            }
            cardConfirmacion.setVisibility(View.VISIBLE);
        });
    }
}