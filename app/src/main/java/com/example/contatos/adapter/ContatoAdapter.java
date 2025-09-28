package com.example.contatos.adapter;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.example.contatos.R;
import com.example.contatos.model.Contato;
import com.example.contatos.model.ContatoDTO;

import java.util.List;

public class ContatoAdapter extends BaseAdapter {

    private final List<Contato> contatos;
    private final Activity activity;

    public ContatoAdapter(List<Contato> contatos, Activity activity) {
        this.contatos = contatos;
        this.activity = activity;
    }

    @Override
    public int getCount() {
        return contatos.size();
    }

    @Override
    public Object getItem(int i) {
        return contatos.get(i);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        ViewHolder holder;

        if (view == null) {
            view = activity.getLayoutInflater().inflate(R.layout.activity_item_contato, parent, false);
            holder = new ViewHolder();
            holder.tvPrimeiroNome = view.findViewById(R.id.tvFinalPrimeiroNome);
            holder.tvSobreNome = view.findViewById(R.id.tvFinalSobreNome);
            holder.tvEmpresa = view.findViewById(R.id.tvFinalEmpresa);
            holder.tvTelefone = view.findViewById(R.id.tvFinalTelefone);
            holder.tvEmail = view.findViewById(R.id.tvFinalEmail);

            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }

        Contato contato = (Contato) getItem(position);
        holder.tvPrimeiroNome.setText(contato.getNome());
        holder.tvSobreNome.setText(contato.getSobreNome());
        holder.tvEmpresa.setText(contato.getEmpresa());
        holder.tvTelefone.setText(contato.getTelefone());
        holder.tvEmail.setText(contato.getEmail());

        return view;

    }
}