package com.manabi.platanon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class SectoresActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sectores);

        MaterialButton btnRegistrarSector = findViewById(R.id.btnRegistrarSector);
        btnRegistrarSector.setOnClickListener(v ->
                Toast.makeText(this, "Formulario para agregar nuevo sector", Toast.LENGTH_SHORT).show()
        );

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavSectores);
        bottomNav.setSelectedItemId(R.id.nav_inicio);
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