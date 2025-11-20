package com.example.as_guilherme_dasilva_20112025.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.as_guilherme_dasilva_20112025.R;
import com.example.as_guilherme_dasilva_20112025.models.Excusa;

import java.util.ArrayList;

public class ExcusaBdAdapter extends RecyclerView.Adapter<ExcusaBdAdapter.ViewHolder> {

    public interface OnEditClick { void onEditClick(Excusa e); }
    public interface OnDeleteClick { void onDeleteClick(Excusa e); }

    ArrayList<Excusa> lista;
    OnEditClick editListener;
    OnDeleteClick deleteListener;

    public ExcusaBdAdapter(ArrayList<Excusa> lista, OnEditClick editListener, OnDeleteClick deleteListener){
        this.lista = lista;
        this.editListener = editListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_excusa_bd, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int i) {
        Excusa e = lista.get(i);

        holder.txtId.setText(String.valueOf(e.getId()));
        holder.txtExcusa.setText(e.getExcusa());
        holder.txtCategoria.setText(e.getCategoria());

        holder.btnEditar.setOnClickListener(v -> editListener.onEditClick(e));
        holder.btnEliminar.setOnClickListener(v -> deleteListener.onDeleteClick(e));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtId, txtExcusa, txtCategoria;
        ImageButton btnEditar, btnEliminar;

        ViewHolder(View v){
            super(v);
            txtId = v.findViewById(R.id.tvIdBd);
            txtExcusa = v.findViewById(R.id.tvExcusaBd);
            txtCategoria = v.findViewById(R.id.tvCategoriaApi);
            btnEditar = v.findViewById(R.id.btnEditar);
            btnEliminar = v.findViewById(R.id.btnEliminar);
        }
    }
}

