package com.example.contatos.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.contatos.model.Contato;
import com.example.contatos.model.ContatoDTO;
import com.example.contatos.sqlite.DbHelper;

import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private final SQLiteDatabase db;

    public ContatoDAO(Context context) {
        DbHelper dbHelper = new DbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public void inserirContato(ContatoDTO contatoDTO) {
        ContentValues values = new ContentValues();
        values.put(DbHelper.COLUMN_NOME, contatoDTO.getNome());
        values.put(DbHelper.COLUMN_SOBRE_NOME, contatoDTO.getSobreNome());
        values.put(DbHelper.COLUMN_EMPRESA, contatoDTO.getEmpresa());
        values.put(DbHelper.COLUMN_TELEFONE, contatoDTO.getTelefone());
        values.put(DbHelper.COLUMN_EMAIL, contatoDTO.getEmail());

        db.insert(DbHelper.TABLE_CONTATOS_NAME, null, values);
    }

    public List<Contato> listarContatos() {
        List<Contato> contatos = new ArrayList<>();
        Cursor cursor = db.query(DbHelper.TABLE_CONTATOS_NAME,
                null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Contato contato = new Contato(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5)
                );
                contatos.add(contato);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return contatos;
    }
}
