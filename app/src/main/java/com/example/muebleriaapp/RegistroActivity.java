package com.example.muebleriaapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.google.firebase.auth.FirebaseAuth;

public class RegistroActivity extends AppCompatActivity {

    private TextInputEditText edtUsuario;
    private TextInputEditText edtContrasena;
    private TextInputEditText edtConfirmarContrasena;
    private MaterialButton btnRegistrar;
    private MaterialButton btnVolverLogin;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        edtUsuario =
                findViewById(R.id.edtUsuarioRegistro);

        edtContrasena =
                findViewById(R.id.edtContrasenaRegistro);

        edtConfirmarContrasena =
                findViewById(R.id.edtConfirmarContrasena);

        btnRegistrar =
                findViewById(R.id.btnRegistrar);

        btnVolverLogin =
                findViewById(R.id.btnVolverLogin);

        btnRegistrar.setOnClickListener(v ->
                registrarUsuario()
        );

        btnVolverLogin.setOnClickListener(v ->
                finish()
        );
    }

    private void registrarUsuario() {
        String correo = obtenerTexto(edtUsuario).trim();
        String contrasena = obtenerTexto(edtContrasena);
        String confirmacion = obtenerTexto(edtConfirmarContrasena);

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtUsuario.setError("Ingresa un correo electrónico válido");
            edtUsuario.requestFocus();
            return;
        }

        if (contrasena.length() < 8) {
            edtContrasena.setError("La contraseña debe tener al menos 8 caracteres");
            return;
        }

        if (!contrasena.equals(confirmacion)) {
            edtConfirmarContrasena.setError("Las contraseñas no coinciden");
            return;
        }

        btnRegistrar.setEnabled(false);

        FirebaseAuth auth = FirebaseAuth.getInstance();
        auth.createUserWithEmailAndPassword(correo, contrasena)
                .addOnCompleteListener(this, tarea -> {
                    btnRegistrar.setEnabled(true);

                    if (!tarea.isSuccessful()) {
                        Toast.makeText(this, "No se pudo crear la cuenta",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    // Firebase abre sesión al registrar. Volvemos al login para probarlo aparte.
                    auth.signOut();
                    Toast.makeText(this, "Cuenta creada correctamente",
                            Toast.LENGTH_SHORT).show();
                    finish();
                });
    }

    private String obtenerTexto(
            TextInputEditText campo
    ) {
        if (campo.getText() == null) {
            return "";
        }

        return campo.getText().toString();
    }

}