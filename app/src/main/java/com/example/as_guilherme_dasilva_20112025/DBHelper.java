package com.example.as_guilherme_dasilva_20112025;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.as_guilherme_dasilva_20112025.models.Excusa;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "excusas.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context){
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE excusas(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "excusa TEXT," +
                        "categoria TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS excusas");
        onCreate(db);
    }

    // Insertar
    public void insertarExcusa(String excusa, String categoria){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("excusa", excusa);
        cv.put("categoria", categoria);
        db.insert("excusas", null, cv);
    }

    // Listar
    public ArrayList<Excusa> obtenerExcusas(){
        ArrayList<Excusa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM excusas ORDER BY id ASC", null);

        if(cursor.moveToFirst()){
            do{
                lista.add(new Excusa(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2)
                ));
            } while(cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    // Obtener uno
    public Excusa obtenerExcusaPorId(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM excusas WHERE id = ?", new String[]{String.valueOf(id)});
        Excusa excusa = null;
        if(c.moveToFirst()){
            excusa = new Excusa(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2)
            );
        }
        c.close();
        return excusa;
    }

    // Actualizar
    public void actualizarExcusa(int id, String excusa, String categoria){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("excusa", excusa);
        cv.put("categoria", categoria);
        db.update("excusas", cv, "id = ?", new String[]{String.valueOf(id)});
    }

    // Eliminar
    public void eliminarExcusa(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("excusas", "id = ?", new String[]{String.valueOf(id)});
    }

}

