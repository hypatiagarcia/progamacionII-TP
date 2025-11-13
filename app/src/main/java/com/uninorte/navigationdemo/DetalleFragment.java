package com.uninorte.navigationdemo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

/**
 * DETALLEFRAGMENT - Ver/Editar Tarea
 * 
 * Muestra los detalles completos de una tarea
 * Permite marcar como completada o eliminar
 */
public class DetalleFragment extends Fragment {

    private Tarea tarea;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detalle, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Obtener ID de la tarea desde los argumentos
        Bundle args = getArguments();
        int tareaId = args != null ? args.getInt("tareaId", -1) : -1;
        
        tarea = TareasManager.getTareaPorId(tareaId);

        if (tarea == null) {
            Toast.makeText(getContext(), "Tarea no encontrada", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigateUp();
            return;
        }

        // Referencias a las vistas
        TextView tvPrioridad = view.findViewById(R.id.tvPrioridad);
        TextView tvNombre = view.findViewById(R.id.tvNombre);
        TextView tvDescripcion = view.findViewById(R.id.tvDescripcion);
        TextView tvEstado = view.findViewById(R.id.tvEstado);
        Button btnCompletar = view.findViewById(R.id.btnCompletar);
        Button btnEliminar = view.findViewById(R.id.btnEliminar);
        Button btnVolver = view.findViewById(R.id.btnVolver);

        // Mostrar datos de la tarea
        tvPrioridad.setText(tarea.getPrioridadEmoji() + " " + tarea.getPrioridad());
        tvNombre.setText(tarea.getNombre());
        tvDescripcion.setText(tarea.getDescripcion());
        actualizarEstado(tvEstado, btnCompletar);

        // Botón completar/descompletar
        btnCompletar.setOnClickListener(v -> {
            TareasManager.marcarCompletada(tarea.getId());
            actualizarEstado(tvEstado, btnCompletar);
            Toast.makeText(getContext(), 
                tarea.isCompletada() ? "Tarea completada" : "Tarea marcada como pendiente", 
                Toast.LENGTH_SHORT).show();
        });

        // Botón eliminar
        btnEliminar.setOnClickListener(v -> {
            TareasManager.eliminarTarea(tarea.getId());
            Toast.makeText(getContext(), "Tarea eliminada", Toast.LENGTH_SHORT).show();
            NavController navController = Navigation.findNavController(v);
            navController.navigate(R.id.action_detalle_to_inicio);
        });

        // Botón volver
        btnVolver.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(v);
            navController.navigateUp();
        });
    }

    private void actualizarEstado(TextView tvEstado, Button btnCompletar) {
        if (tarea.isCompletada()) {
            tvEstado.setText("✓ Completada");
            btnCompletar.setText("Marcar como Pendiente");
        } else {
            tvEstado.setText("○ Pendiente");
            btnCompletar.setText("Marcar como Completada");
        }
    }
}
