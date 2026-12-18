package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class AlertasActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alertas);

        MaterialButton btnRegistrarRiego = findViewById(R.id.btnRegistrarRiegoAlerta);
        btnRegistrarRiego.setOnClickListener(v ->
                Toast.makeText(this, "Abriendo Actividades con Riego seleccionado...", Toast.LENGTH_SHORT).show()
        );

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavAlertas);
        bottomNav.setSelectedItemId(R.id.nav_sensores);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_inicio) {
                startActivity(new Intent(this, HomeActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_sensores) {
                startActivity(new Intent(this, MonitoreoActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }
}