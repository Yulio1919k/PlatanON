package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class CosechaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cosecha);

        Spinner spSector = findViewById(R.id.spSectorCosecha);
        String[] sectores = {"Sector A · Barraganete", "Sector B · Dominico", "Sector C · Barraganete"};
        spSector.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sectores));
        spSector.setSelection(1);

        EditText etFecha = findViewById(R.id.etFechaCosecha);
        EditText etRacimos = findViewById(R.id.etNumeroRacimos);
        TextView tvSector = findViewById(R.id.tvUltimaCosechaSector);
        TextView tvFecha = findViewById(R.id.tvUltimaCosechaFecha);
        TextView tvRacimos = findViewById(R.id.tvUltimaCosechaRacimos);

        findViewById(R.id.btnGuardarCosecha).setOnClickListener(v -> {
            String racimos = etRacimos.getText().toString().trim();
            if (racimos.isEmpty()) {
                Toast.makeText(this, "Ingresa el número de racimos", Toast.LENGTH_SHORT).show();
                return;
            }
            tvSector.setText(spSector.getSelectedItem().toString().split(" · ")[0]);
            tvFecha.setText(etFecha.getText().toString().trim());
            tvRacimos.setText(racimos);
            Toast.makeText(this, "Cosecha registrada", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.tvVerReportes).setOnClickListener(v ->
                startActivity(new Intent(this, ReportesActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavCosecha);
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
            }
            return true;
        });
    }
}