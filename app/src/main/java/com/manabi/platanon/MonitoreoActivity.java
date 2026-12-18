package com.manabi.platanon;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class MonitoreoActivity extends AppCompatActivity {

    private MaterialButton btnSectorA, btnSectorB;
    private TextView tvHumedadSuelo, tvTemperatura, tvHumedadAmbiental, tvPhSuelo, tvEstadoLluvia, tvUltimaLluvia;
    private ProgressBar pbHumedadSuelo, pbTemperatura, pbHumedadAmbiental, pbPhSuelo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monitoreo);

        btnSectorA = findViewById(R.id.btnSectorA);
        btnSectorB = findViewById(R.id.btnSectorB);
        tvHumedadSuelo = findViewById(R.id.tvHumedadSuelo);
        tvTemperatura = findViewById(R.id.tvTemperatura);
        tvHumedadAmbiental = findViewById(R.id.tvHumedadAmbiental);
        tvPhSuelo = findViewById(R.id.tvPhSuelo);
        tvEstadoLluvia = findViewById(R.id.tvEstadoLluvia);
        tvUltimaLluvia = findViewById(R.id.tvUltimaLluvia);

        pbHumedadSuelo = findViewById(R.id.pbHumedadSuelo);
        pbTemperatura = findViewById(R.id.pbTemperatura);
        pbHumedadAmbiental = findViewById(R.id.pbHumedadAmbiental);
        pbPhSuelo = findViewById(R.id.pbPhSuelo);

        // Cargar datos iniciales de Sector A
        mostrarDatosSector("A");

        btnSectorA.setOnClickListener(v -> mostrarDatosSector("A"));
        btnSectorB.setOnClickListener(v -> mostrarDatosSector("B"));

        // Barra inferior con "Sensores" seleccionado
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavMonitoreo);
        bottomNav.setSelectedItemId(R.id.nav_sensores);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_inicio) {
                startActivity(new Intent(this, HomeActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_sensores) {
                return true;
            }
            return false;
        });
    }

    private void mostrarDatosSector(String sector) {
        int blanco = ContextCompat.getColor(this, R.color.white);
        int transparente = ContextCompat.getColor(this, android.R.color.transparent);
        int textoOscuro = ContextCompat.getColor(this, R.color.texto);
        int textoSuave = ContextCompat.getColor(this, R.color.texto_suave);
        int verdeFollaje = ContextCompat.getColor(this, R.color.verde_follaje);
        int rojoAlerta = ContextCompat.getColor(this, R.color.rojo_alerta);

        if ("A".equals(sector)) {
            btnSectorA.setBackgroundTintList(ColorStateList.valueOf(blanco));
            btnSectorA.setTextColor(textoOscuro);
            btnSectorB.setBackgroundTintList(ColorStateList.valueOf(transparente));
            btnSectorB.setTextColor(textoSuave);

            actualizarLecturas(68, 27, 75, 6.2f, "Sin lluvia", "Última lluvia: ayer, 17:40", verdeFollaje);
        } else {
            btnSectorB.setBackgroundTintList(ColorStateList.valueOf(blanco));
            btnSectorB.setTextColor(textoOscuro);
            btnSectorA.setBackgroundTintList(ColorStateList.valueOf(transparente));
            btnSectorA.setTextColor(textoSuave);

            // Sector B refleja la alerta de humedad baja del boceto (38%)
            actualizarLecturas(38, 29, 68, 6.5f, "Sin lluvia", "Última lluvia: hace 3 días", rojoAlerta);
        }
    }

    public void actualizarLecturas(int humSuelo, int temp, int humAmb, float ph, String lluvia, String ultimaLluvia, int colorBarraSuelo) {
        tvHumedadSuelo.setText(humSuelo + "%");
        pbHumedadSuelo.setProgress(humSuelo);
        pbHumedadSuelo.setProgressTintList(ColorStateList.valueOf(colorBarraSuelo));

        tvTemperatura.setText(temp + "°C");
        pbTemperatura.setProgress(temp);

        tvHumedadAmbiental.setText(humAmb + "%");
        pbHumedadAmbiental.setProgress(humAmb);

        tvPhSuelo.setText(String.valueOf(ph));
        pbPhSuelo.setProgress((int) (ph * 10));

        tvEstadoLluvia.setText(lluvia);
        tvUltimaLluvia.setText(ultimaLluvia);
    }
}