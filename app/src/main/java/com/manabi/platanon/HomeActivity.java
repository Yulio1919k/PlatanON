package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView btnPerfil = findViewById(R.id.btnPerfil);
        ImageButton btnAlertasCampana = findViewById(R.id.btnAlertasCampana);
        CardView cardEtapa = findViewById(R.id.cardEtapa);
        CardView cardAlerta = findViewById(R.id.cardAlerta);
        MaterialButton btnVerMonitoreo = findViewById(R.id.btnVerMonitoreo);
        MaterialButton btnRegistrarActividad = findViewById(R.id.btnRegistrarActividad);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Atajos del Panel Principal
        btnPerfil.setOnClickListener(v ->
                startActivity(new Intent(this, PerfilActivity.class)));

        btnAlertasCampana.setOnClickListener(v ->
                startActivity(new Intent(this, AlertasActivity.class))
        );

        cardAlerta.setOnClickListener(v ->
                startActivity(new Intent(this, AlertasActivity.class))
        );

        cardEtapa.setOnClickListener(v ->
                startActivity(new Intent(this, SectoresActivity.class))
        );

        btnVerMonitoreo.setOnClickListener(v ->
                startActivity(new Intent(this, MonitoreoActivity.class))
        );

        btnRegistrarActividad.setOnClickListener(v ->
                startActivity(new Intent(this, ActividadesActivity.class))
        );

        // Navegación inferior
        bottomNav.setSelectedItemId(R.id.nav_inicio);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_inicio) {
                return true;
            } else if (id == R.id.nav_sensores) {
                startActivity(new Intent(this, MonitoreoActivity.class));
                return true;
            } else if (id == R.id.nav_actividades) {
                startActivity(new Intent(this, ActividadesActivity.class));
                return true;
            } else if (id == R.id.nav_cosecha) {
                startActivity(new Intent(this, CosechaActivity.class));
                return true;
            }
            return false;
        });
    }
}