package com.example.juanydilena.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.example.juanydilena.model.Registro;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String TAG = "DatabaseHelper";
    private static final String DB_NAME = "registros.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "registros";
    private static DatabaseHelper instance;

    private DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    public static synchronized DatabaseHelper getInstance(Context ctx) {
        if (instance == null) {
            instance = new DatabaseHelper(ctx.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "sexo TEXT NOT NULL," +
                "nacionalidad TEXT NOT NULL," +
                "huellas TEXT," +
                "iris TEXT," +
                "tiempo REAL NOT NULL," +
                "created_at INTEGER" +
                ");";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        // ...existing code...
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertRegistro(Registro r) {
        long id = -1;
        // No cerrar el objeto SQLiteDatabase devuelto por getWritableDatabase()
        SQLiteDatabase db = null;
        try {
            db = getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put("sexo", r.getSexo());
            cv.put("nacionalidad", r.getNacionalidad());
            cv.put("huellas", r.getHuellas());
            cv.put("iris", r.getIris());
            cv.put("tiempo", r.getTiempoSegundos());
            cv.put("created_at", r.getCreatedAt());
            id = db.insertOrThrow(TABLE, null, cv);
        } catch (Exception e) {
            Log.e(TAG, "insertRegistro error", e);
        } finally {
            // NO cerrar db aquí; SQLiteOpenHelper administra la conexión.
        }
        return id;
    }

    public List<Registro> getAllRegistros() {
        List<Registro> list = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor c = null;
        try {
            db = getReadableDatabase();
            c = db.query(TABLE, null, null, null, null, null, "created_at DESC");
            if (c != null && c.moveToFirst()) {
                do {
                    Registro r = new Registro();
                    r.setId(c.getLong(c.getColumnIndexOrThrow("id")));
                    r.setSexo(c.getString(c.getColumnIndexOrThrow("sexo")));
                    r.setNacionalidad(c.getString(c.getColumnIndexOrThrow("nacionalidad")));
                    r.setHuellas(c.getString(c.getColumnIndexOrThrow("huellas")));
                    r.setIris(c.getString(c.getColumnIndexOrThrow("iris")));
                    r.setTiempoSegundos(c.getDouble(c.getColumnIndexOrThrow("tiempo")));
                    r.setCreatedAt(c.getLong(c.getColumnIndexOrThrow("created_at")));
                    list.add(r);
                } while (c.moveToNext());
            }
        } catch (Exception e) {
            Log.e(TAG, "getAllRegistros error", e);
        } finally {
            if (c != null) c.close();
            // NO cerrar db aquí
        }
        return list;
    }

    public double getAverageTime() {
        double avg = 0.0;
        SQLiteDatabase db = null;
        Cursor c = null;
        try {
            db = getReadableDatabase();
            c = db.rawQuery("SELECT AVG(tiempo) as avg_t FROM " + TABLE, null);
            if (c != null && c.moveToFirst()) {
                int idx = c.getColumnIndex("avg_t");
                if (idx >= 0 && !c.isNull(idx)) {
                    avg = c.getDouble(idx);
                } else {
                    avg = 0.0;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "getAverageTime error", e);
            avg = 0.0;
        } finally {
            if (c != null) c.close();
            // NO cerrar db aquí
        }
        return avg;
    }
}
