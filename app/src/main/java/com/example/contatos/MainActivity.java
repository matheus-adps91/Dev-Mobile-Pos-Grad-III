package com.example.contatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.contatos.adapter.ContatoAdapter;
import com.example.contatos.dao.ContatoDAO;
import com.example.contatos.model.Contato;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadContatos();
        Button btChamarTelaCadastro = findViewById(R.id.btChamarTelaCadastro);

        btChamarTelaCadastro.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent telaCadastrarContato = new Intent(MainActivity.this, CadastrarContatoActivity.class);
                startActivity(telaCadastrarContato);
            }
        });

    }

    private void loadContatos() {
        ContatoDAO contatoDAO = new ContatoDAO(this);

        List<Contato> contatos = contatoDAO.listarContatos();

        ContatoAdapter contatoAdapter = new ContatoAdapter(contatos, this);

        ListView lvContatos = findViewById(R.id.lvContatos);
        lvContatos.setAdapter(contatoAdapter);
    }
}