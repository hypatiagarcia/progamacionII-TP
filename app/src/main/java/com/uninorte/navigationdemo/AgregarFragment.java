package com.uninorte.navigationdemo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.google.android.material.textfield.TextInputEditText;

/**
 * AGREGARFRAGMENT - Nueva Tarea
 * 
 * Formulario para crear una nueva tarea
 * Demuestra navegación con datos del formulario
 */
public class AgregarFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_agregar, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Referencias a las vistas
        TextInputEditText etNombre = view.findViewById(R.id.etNombre);
        TextInputEditText etDescripcion = view.findViewById(R.id.etDescripcion);
        RadioGroup rgPrioridad = view.findViewById(R.id.rgPrioridad);
        Button btnGuardar = view.findViewById(R.id.btnGuardar);
        Button btnCancelar = view.findViewById(R.id.btnCancelar);

        // Botón guardar
        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText() != null ? etNombre.getText().toString().trim() : "";
            String descripcion = etDescripcion.getText() != null ? etDescripcion.getText().toString().trim() : "";

            if (nombre.isEmpty()) {
                Toast.makeText(getContext(), R.string.error_nombre_vacio, Toast.LENGTH_SHORT).show();
                return;
            }

            // Obtener prioridad seleccionada
            int selectedId = rgPrioridad.getCheckedRadioButtonId();
            String prioridad = "Media";
            if (selectedId == R.id.rbAlta) {
                prioridad = "Alta";
            } else if (selectedId == R.id.rbBaja) {
                prioridad = "Baja";
            }

            // Agregar tarea
            TareasManager.agregarTarea(nombre, descripcion, prioridad);
            
            Toast.makeText(getContext(), "Tarea creada", Toast.LENGTH_SHORT).show();
            
            // Navegar de regreso a Inicio
            NavController navController = Navigation.findNavController(v);
            navController.navigate(R.id.action_agregar_to_inicio);
        });

        // Botón cancelar
        btnCancelar.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(v);
            navController.navigateUp();
        });
    }
}
