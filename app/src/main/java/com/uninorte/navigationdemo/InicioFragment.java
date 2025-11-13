package com.uninorte.navigationdemo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/**
 * INICIOFRAGMENT - Lista de Tareas
 * 
 * Muestra todas las tareas en un RecyclerView
 * Permite navegar a DetalleFragment (ver tarea) o AgregarFragment (nueva tarea)
 */
public class InicioFragment extends Fragment {

    private RecyclerView recyclerTareas;
    private TextView tvVacio;
    private TareasAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_inicio, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerTareas = view.findViewById(R.id.recyclerTareas);
        tvVacio = view.findViewById(R.id.tvVacio);
        FloatingActionButton btnAgregarTarea = view.findViewById(R.id.btnAgregarTarea);

        // Configurar RecyclerView
        recyclerTareas.setLayoutManager(new LinearLayoutManager(getContext()));
        
        // Crear adaptador con listener para clicks
        adapter = new TareasAdapter(TareasManager.getTareas(), tarea -> {
            // NAVEGACIÓN A DETALLE: Pasar ID de tarea
            NavController navController = Navigation.findNavController(view);
            Bundle bundle = new Bundle();
            bundle.putInt("tareaId", tarea.getId());
            navController.navigate(R.id.action_inicio_to_detalle, bundle);
        });
        
        recyclerTareas.setAdapter(adapter);

        // NAVEGACIÓN A AGREGAR: Nueva tarea
        btnAgregarTarea.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(v);
            navController.navigate(R.id.action_inicio_to_agregar);
        });

        actualizarVista();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Actualizar lista cuando volvemos a esta pantalla
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            actualizarVista();
        }
    }

    private void actualizarVista() {
        if (TareasManager.getTareas().isEmpty()) {
            recyclerTareas.setVisibility(View.GONE);
            tvVacio.setVisibility(View.VISIBLE);
        } else {
            recyclerTareas.setVisibility(View.VISIBLE);
            tvVacio.setVisibility(View.GONE);
        }
    }
}
