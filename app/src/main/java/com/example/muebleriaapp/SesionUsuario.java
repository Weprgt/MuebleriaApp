package com.example.muebleriaapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public final class SesionUsuario {

    private static final String PREFERENCIAS =
            "sesion_usuario";

    private static final String CLAVE_INICIADA =
            "sesion_iniciada";

    private static final String CLAVE_USUARIO =
            "nombre_usuario";

    private SesionUsuario() {
        // Evita crear objetos de esta clase.
    }

    public static void iniciar(
            Context context,
            String usuario
    ) {
        SharedPreferences preferencias =
                context.getSharedPreferences(
                        PREFERENCIAS,
                        Context.MODE_PRIVATE
                );

        preferencias.edit()
                .putBoolean(CLAVE_INICIADA, true)
                .putString(CLAVE_USUARIO, usuario)
                .apply();
    }

    public static boolean estaIniciada(Context context) {
        return FirebaseAuth.getInstance().getCurrentUser() != null;
    }

    public static String obtenerUsuario(Context context) {
        FirebaseUser usuario = FirebaseAuth.getInstance().getCurrentUser();
        return usuario == null ? "" : usuario.getEmail();
    }

    public static void cerrar(Context context) {
        FirebaseAuth.getInstance().signOut();
    }
}