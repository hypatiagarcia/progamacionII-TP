package com.uninorte.navigationdemo;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 * ADAPTER para RecyclerView
 * Maneja la visualización de tareas en una lista
 */
public class TareasAdapter extends RecyclerView.Adapter<TareasAdapter.TareaViewHolder> {

    private List<Tarea> tareas;
    private OnTareaClickListener listener;

    public interface OnTareaClickListener {
        void onTareaClick(Tarea tarea);
    }

    public TareasAdapter(List<Tarea> tareas, OnTareaClickListener listener) {
        this.tareas = tareas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);
        return new TareaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        Tarea tarea = tareas.get(position);
        holder.bind(tarea, listener);
    }

    @Override
    public int getItemCount() {
        return tareas.size();
    }

    static class TareaViewHolder extends RecyclerView.ViewHolder {
        TextView tvPrioridadEmoji;
        TextView tvNombreTarea;
        TextView tvDescripcionTarea;
        TextView tvEstado;

        public TareaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPrioridadEmoji = itemView.findViewById(R.id.tvPrioridadEmoji);
            tvNombreTarea = itemView.findViewById(R.id.tvNombreTarea);
            tvDescripcionTarea = itemView.findViewById(R.id.tvDescripcionTarea);
            tvEstado = itemView.findViewById(R.id.tvEstado);
        }

        public void bind(Tarea tarea, OnTareaClickListener listener) {
            tvPrioridadEmoji.setText(tarea.getPrioridadEmoji());
            tvNombreTarea.setText(tarea.getNombre());
            tvDescripcionTarea.setText(tarea.getDescripcion());
            
            // Mostrar estado
            if (tarea.isCompletada()) {
                tvEstado.setText("✓");
                tvNombreTarea.setPaintFlags(tvNombreTarea.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                tvDescripcionTarea.setPaintFlags(tvDescripcionTarea.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                tvEstado.setText("○");
                tvNombreTarea.setPaintFlags(tvNombreTarea.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                tvDescripcionTarea.setPaintFlags(tvDescripcionTarea.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            }

            itemView.setOnClickListener(v -> listener.onTareaClick(tarea));
        }
    }
}
