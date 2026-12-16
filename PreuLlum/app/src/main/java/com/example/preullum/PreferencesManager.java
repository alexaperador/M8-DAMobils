package com.example.preullum;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferencesManager {

    private static final String PREF_NAME = "PreusLlumPreferences";
    private static final String KEY_FECHA = "fecha_actualizacion";

    public static void guardarFechaActualizacion(Context context, String fecha) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_FECHA, fecha);
        editor.apply();
    }

    public static String cargarFechaActualizacion(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_FECHA, "");
    }
}