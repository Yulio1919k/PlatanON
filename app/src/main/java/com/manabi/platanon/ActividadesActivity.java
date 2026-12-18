package com.manabi.platanon;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class ActividadesActivity extends AppCompatActivity {

    private String tipoSeleccionado = "Riego";
    private MaterialButton[] botonesTipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades);

        MaterialButton btnRiego = findViewById(R.id.btnTipoRiego);
        MaterialButton btnFert = findViewById(R.id.btnTipoFertilizacion);
        MaterialButton btnLimp = findViewById(R.id.btnTipoLimpieza);
        MaterialButton btnMant = findViewById(R.id.btnTipoMantenimiento);
        MaterialButton btnPlaga = findViewById(R.id.btnTipoPlaga);
        botonesTipo = new MaterialButton[]{btnRiego, btnFert, btnLimp, btnMant, btnPlaga};

        for (MaterialButton btn : botonesTipo) {
            btn.setOnClickListener(v -> seleccionarTipo(btn));
        }

        Spinner spSector = findViewById(R.id.spSectorActividad);
        String[] sectores = {"Sector A", "Sector B", "Sector C"};
        spSector.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sectores));

        // Si viene desde el botón "Registrar riego" de Alertas, preselecciona Sector B
        if (getIntent().getBooleanExtra("desdeAlertaRiego", false)) {
            seleccionarTipo(btnRiego);
            spSector.setSelection(1);
        }

        EditText etFecha = findViewById(R.id.etFechaActividad);
        EditText etObs = findViewById(R.id.etObsActividad);
        TextView tvTitulo = findViewById(R.id.tvUltimaActividadTitulo);
        TextView tvDetalle = findViewById(R.id.tvUltimaActividadDetalle);

        findViewById(R.id.btnGuardarActividad).setOnClickListener(v -> {
            String sector = spSector.getSelectedItem().toString();
            String fecha = etFecha.getText().toString().trim();
            String obs = etObs.getText().toString().trim();

            tvTitulo.setText(tipoSeleccionado + " · " + sector);
            tvDetalle.setText(fecha + (obs.isEmpty() ? "" : " · " + obs));
            etObs.setText("");
            Toast.makeText(this, "Actividad guardada correctamente", Toast.LENGTH_SHORT).show();
        });

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavActividades);
        bottomNav.setSelectedItemId(R.id.nav_actividades);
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
            } else if (id == R.id.nav_cosecha) {
                startActivity(new Intent(this, CosechaActivity.class));
                finish();
                return true;
            }
            return true;
        });
    }

    private void seleccionarTipo(MaterialButton activo) {
        int verde = ContextCompat.getColor(this, R.color.verde_hoja);
        int blanco = ContextCompat.getColor(this, R.color.white);
        int texto = ContextCompat.getColor(this, R.color.texto);

        for (MaterialButton b : botonesTipo) {
            if (b == activo) {
                b.setBackgroundTintList(ColorStateList.valueOf(verde));
                b.setTextColor(blanco);
                tipoSeleccionado = b.getText().toString();
            } else {
                b.setBackgroundTintList(ColorStateList.valueOf(blanco));
                b.setTextColor(texto);
            }
        }
    }
}