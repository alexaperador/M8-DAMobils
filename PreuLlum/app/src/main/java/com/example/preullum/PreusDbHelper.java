package com.example.preullum;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class PreusDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "preus_llum.db";
    private static final int DB_VERSION = 1;
    private static final String TABLA = "preus";
    private static final String COL_HORA = "hora";
    private static final String COL_PRECIO = "precio";
    private static final String COL_FECHA = "fecha";

    public PreusDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLA + " (" + COL_HORA + " INTEGER PRIMARY KEY, " + COL_PRECIO + " INTEGER NOT NULL, " + COL_FECHA + " TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA);
        onCreate(db);
    }

    public void guardarPreus(String fecha, List<PreuHora> preus) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete(TABLA, null, null);
            for (PreuHora p : preus) {
                ContentValues values = new ContentValues();
                values.put(COL_HORA, p.getHora());
                values.put(COL_PRECIO, p.getPrecio());
                values.put(COL_FECHA, fecha);
                db.insert(TABLA, null, values);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public List<PreuHora> cargarPreus() {
        List<PreuHora> preus = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.query(TABLA, new String[]{COL_HORA, COL_PRECIO}, null, null, null, null, COL_HORA + " ASC")) {
            while (cursor.moveToNext()) {
                preus.add(new PreuHora(cursor.getInt(0), cursor.getDouble(1)));
            }
        }
        return preus;
    }
}