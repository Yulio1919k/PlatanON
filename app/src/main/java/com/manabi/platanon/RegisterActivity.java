package com.manabi.platanon;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNombres, etCorreo, etCelular, etFinca, etPassword;
    private MaterialButton btnRegistrarme;
    private ImageButton btnRegresarLogin;
    private TextView tvYaTienesCuenta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNombres = findViewById(R.id.etRegNombres);
        etCorreo = findViewById(R.id.etRegCorreo);
        etCelular = findViewById(R.id.etRegCelular);
        etFinca = findViewById(R.id.etRegFinca);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegistrarme = findViewById(R.id.btnRegistrarme);
        btnRegresarLogin = findViewById(R.id.btnRegresarLogin);
        tvYaTienesCuenta = findViewById(R.id.tvYaTienesCuenta);

        btnRegresarLogin.setOnClickListener(v -> finish());
        tvYaTienesCuenta.setOnClickListener(v -> finish());

        btnRegistrarme.setOnClickListener(v -> {
           n String nombres = getTexto(etNombres);
            String correo = getTexto(etCorreo);
            String celular = getTexto(etCelular);
            String finca = getTexto(etFinca);
            String password = getTexto(etPassword);

            if (nombres.isEmpty() || correo.isEmpty() || celular.isEmpty() || finca.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos para registrarte", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validar mínimo 8 caracteres, con letras y números (RNF-005)
            boolean tieneLetra = password.matches(".*[a-zA-Z].*");
            boolean tieneNumero = password.matches(".*[0-9].*");
            if (password.length() < 8 || !tieneLetra || !tieneNumero) {
                Toast.makeText(this, "La contraseña debe tener al menos 8 caracteres, letras y números", Toast.LENGTH_LONG).show();
                return;
            }

            // Guardar usuario registrado para usarlo en Perfil y Panel Principal
            SharedPreferences prefs = getSharedPreferences("AgroPlatanoPrefs", MODE_PRIVATE);
            prefs.edit()
                    .putString("nombres", nombres)
                    .putString("correo", correo)
                    .putString("celular", celular)
                    .putString("finca", finca)
                    .putString("password", password)
                    .apply();

            Toast.makeText(this, "¡Cuenta creada! Bienvenido/a " + nombres, Toast.LENGTH_SHORT).show();

            // Flujo del prototipo: Crear cuenta -> Panel principal
            Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private String getTexto(TextInputEditText campo) {
        return campo.getText() != null ? campo.getText().toString().trim() : "";
    }
}