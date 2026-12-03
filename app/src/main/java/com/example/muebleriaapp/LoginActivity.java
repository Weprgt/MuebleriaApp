package com.example.muebleriaapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText edtUsuario;
    private TextInputEditText edtContrasena;
    private MaterialButton btnIniciarSesion;
    private MaterialButton btnIrRegistro;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (SesionUsuario.estaIniciada(this)) {
            abrirInicio();
            return;
        }

        setContentView(R.layout.activity_login);

        edtUsuario =
                findViewById(R.id.edtUsuario);

        edtContrasena =
                findViewById(R.id.edtContrasena);

        btnIniciarSesion =
                findViewById(R.id.btnIniciarSesion);

        btnIrRegistro =
                findViewById(R.id.btnIrRegistro);

        btnIniciarSesion.setOnClickListener(v ->
                iniciarSesion()
        );

        btnIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    RegistroActivity.class
            );

            startActivity(intent);
        });
    }

    private void iniciarSesion() {
        String correo = obtenerTexto(edtUsuario).trim();
        String contrasena = obtenerTexto(edtContrasena);

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtUsuario.setError("Ingresa un correo electrónico válido");
            edtUsuario.requestFocus();
            return;
        }

        if (contrasena.isEmpty()) {
            edtContrasena.setError("Ingresa tu contraseña");
            edtContrasena.requestFocus();
            return;
        }

        btnIniciarSesion.setEnabled(false);

        FirebaseAuth.getInstance()
                .signInWithEmailAndPassword(correo, contrasena)
                .addOnCompleteListener(this, tarea -> {
                    btnIniciarSesion.setEnabled(true);

                    if (tarea.isSuccessful()) {
                        abrirInicio();
                    } else {
                        edtContrasena.setError("No se pudo iniciar sesión. Revisa tus datos y tu conexión.");
                    }
                });
    }

    private void abrirInicio() {
        Intent intent = new Intent(
                this,
                InicioActivity.class
        );

        intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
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