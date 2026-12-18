package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        findViewById(R.id.btnVolverPerfil).setOnClickListener(v -> finish());
        findViewById(R.id.btnEditarDatos).setOnClickListener(v ->
                Toast.makeText(this, "Edición de perfil próximamente", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.btnCambiarContrasena).setOnClickListener(v ->
                startActivity(new Intent(this, RecuperarPasswordActivity.class))
        );
        findViewById(R.id.tvCerrarSesion).setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}