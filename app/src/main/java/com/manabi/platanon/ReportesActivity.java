package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ReportesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reportes);

        findViewById(R.id.btnVolverReportes).setOnClickListener(v -> finish());
        findViewById(R.id.btnDescargarPdf).setOnClickListener(v ->
                Toast.makeText(this, "Generando reporte PDF...", Toast.LENGTH_SHORT).show()
        );

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavReportes);
        bottomNav.setSelectedItemId(R.id.nav_cosecha);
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
            } else if (id == R.id.nav_actividades) {
                startActivity(new Intent(this, ActividadesActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_cosecha) {
                startActivity(new Intent(this, CosechaActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }
}