package com.uninorte.navigationdemo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

/**
 * MAINACTIVITY
 * 
 * Actividad principal que contiene el NavHostFragment.
 * 
 * CONCEPTOS DEMOSTRADOS:
 * 1. NavHostFragment: Contenedor que hospeda los fragments del nav_graph
 * 2. NavController: Controlador que maneja la navegación entre destinos
 * 3. Configuración del ActionBar con NavigationUI
 * 
 * El NavHostFragment es el componente clave que:
 * - Carga el nav_graph.xml
 * - Maneja el back stack automáticamente
 * - Intercepta el botón Back del sistema (defaultNavHost="true")
 */
public class MainActivity extends AppCompatActivity {

    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // PASO 1: Obtener el NavHostFragment del layout
        // El NavHostFragment es el contenedor definido en activity_main.xml
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        // PASO 2: Obtener el NavController del NavHostFragment
        // El NavController es el que realmente controla la navegación
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
            
            // PASO 3: Configurar el ActionBar para que muestre el título
            // y el botón de navegación hacia atrás automáticamente
            NavigationUI.setupActionBarWithNavController(this, navController);
        }
    }

    /**
     * Maneja el botón "Up" del ActionBar
     * Permite navegar hacia atrás en el back stack
     */
    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}
