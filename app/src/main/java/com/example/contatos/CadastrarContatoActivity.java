package com.example.contatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.contatos.dao.ContatoDAO;
import com.example.contatos.model.ContatoDTO;

public class CadastrarContatoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastrar_contato);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etPrimeiroNome = findViewById(R.id.etPrimeiroNome);
        EditText etSobreNome = findViewById(R.id.etSobreNome);
        EditText etEmpresa = findViewById(R.id.etEmpresa);
        EditText etTelefone = findViewById(R.id.etTelefone);
        EditText etEmail = findViewById(R.id.etEmail);

        Button btVoltar = findViewById(R.id.btVoltar);
        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                voltarParaTelaPrincipal();
            }
        });

        Button btCadastrar = findViewById(R.id.btCadastrarContato);
        btCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String primeiroNome = etPrimeiroNome.getText().toString();
                String sobreNome = etSobreNome.getText().toString();
                String empresa = etEmpresa.getText().toString();
                String telefone = etTelefone.getText().toString();
                String email = etEmail.getText().toString();
                ContatoDTO contatoDAO = new ContatoDTO(primeiroNome, sobreNome, empresa, telefone, email);
                salvarContato(contatoDAO);
                voltarParaTelaPrincipal();
            }

            private void salvarContato(ContatoDTO contatoDTO) {
                ContatoDAO contatoDAO = new ContatoDAO(CadastrarContatoActivity.this);
                contatoDAO.inserirContato(contatoDTO);
            }
        });

    }
    private void voltarParaTelaPrincipal() {
        Intent intent = new Intent(CadastrarContatoActivity.this, MainActivity.class);
        startActivity(intent);
    }
}
