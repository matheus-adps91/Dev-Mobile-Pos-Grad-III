package com.example.contatos.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "contatos_db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_CONTATOS_NAME = "contatos";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOME = "nome";
    public static final String COLUMN_SOBRE_NOME = "sobre_nome";
    public static final String COLUMN_EMPRESA = "empresa";
    public static final String COLUMN_TELEFONE = "telefone";
    public static final String COLUMN_EMAIL = "email";

    private static final String CREATE_TABLE_CONTATOS =
            "CREATE TABLE " + TABLE_CONTATOS_NAME + "("+
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            COLUMN_NOME + " TEXT, " +
            COLUMN_SOBRE_NOME + " TEXT, " +
            COLUMN_EMPRESA + " TEXT, " +
            COLUMN_TELEFONE + " TEXT, " +
            COLUMN_EMAIL + " TEXT )";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLite) {
        sqLite.execSQL(CREATE_TABLE_CONTATOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
