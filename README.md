# Navigation Component - Proyecto Demostración
## UNINORTE - Programación II - Grupo 2

### Integrantes
- Hypatia Garcia

---

## 📋 DESCRIPCIÓN DEL PROYECTO

Este proyecto demuestra el uso de **Navigation Component** en Android, cumpliendo con todos los requisitos del Trabajo Práctico 10.

La aplicación implementa:
- ✅ Navegación entre 3 pantallas (Inicio, Detalle, Perfil)
- ✅ Configuración de `nav_graph.xml`
- ✅ Uso de NavController para navegación
- ✅ Paso de parámetros usando Safe Args
- ✅ Manejo automático del back stack
- ✅ Código completamente comentado y funcional

---

## 🎯 CONCEPTOS FUNDAMENTALES IMPLEMENTADOS

### 1. ¿Qué es Navigation Component?

**Navigation Component** es una biblioteca de Android Jetpack que simplifica la implementación de la navegación en aplicaciones Android. Proporciona un framework consistente para navegar entre pantallas (fragments) de forma segura y predecible.

**Ventajas principales:**
- ✅ Navegación declarativa y visual mediante XML
- ✅ Type-safe argument passing (Safe Args)
- ✅ Manejo automático del back stack
- ✅ Soporte para animaciones de transición
- ✅ Deep links integrados
- ✅ Reduce código boilerplate y errores

### 2. Componentes Principales

#### NavHostFragment
- **Ubicación:** `activity_main.xml`
- **Función:** Contenedor que hospeda los fragments de navegación
- **Configuración clave:** `app:navGraph="@navigation/nav_graph"` y `app:defaultNavHost="true"`

#### NavGraph (nav_graph.xml)
- **Ubicación:** `res/navigation/nav_graph.xml`
- **Función:** Define todos los destinos y acciones de navegación
- **Componentes:**
  - `<fragment>`: Define cada pantalla/destino
  - `<action>`: Define las transiciones entre pantallas
  - `<argument>`: Define parámetros que recibe cada destino

#### NavController
- **Ubicación:** Código Java en los Fragments
- **Función:** API para ejecutar la navegación programáticamente
- **Métodos clave:**
  - `Navigation.findNavController(view)`: Obtiene el controlador
  - `navController.navigate(action)`: Ejecuta una navegación

#### Safe Args
- **Configuración:** Plugin en `build.gradle`
- **Función:** Genera clases type-safe para pasar parámetros
- **Clases generadas automáticamente:**
  - `InicioFragmentDirections`: Para enviar datos desde Inicio
  - `DetalleFragmentArgs`: Para recibir datos en Detalle
  - `PerfilFragmentArgs`: Para recibir datos en Perfil

---

## 📁 ESTRUCTURA DEL PROYECTO

```
programacion_tp/
├── app/
│   ├── build.gradle                    # Configuración de dependencias + Safe Args Plugin
│   └── src/main/
│       ├── AndroidManifest.xml         # Configuración de la app
│       ├── java/com/uninorte/navigationdemo/
│       │   ├── MainActivity.java       # Activity principal con NavHostFragment
│       │   ├── InicioFragment.java     # Fragment inicial (startDestination)
│       │   ├── DetalleFragment.java    # Fragment que recibe parámetros
│       │   └── PerfilFragment.java     # Fragment de perfil de usuario
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml       # Layout con NavHostFragment
│           │   ├── fragment_inicio.xml     # UI de pantalla Inicio
│           │   ├── fragment_detalle.xml    # UI de pantalla Detalle
│           │   └── fragment_perfil.xml     # UI de pantalla Perfil
│           ├── navigation/
│           │   └── nav_graph.xml           # ⭐ GRAFO DE NAVEGACIÓN (CLAVE)
│           └── values/
│               └── strings.xml             # Textos de la aplicación
└── build.gradle                        # Configuración del proyecto
```

---

## 🔄 FLUJO DE NAVEGACIÓN IMPLEMENTADO

```
┌─────────────────┐
│ InicioFragment  │ (startDestination)
│   (Inicio)      │
└────────┬────────┘
         │
         ├─── [Botón "Ir a Detalle"] ──────────┐
         │    + Safe Args:                     │
         │      - nombreProducto: String       ▼
         │      - precio: int          ┌──────────────────┐
         │                              │ DetalleFragment  │
         │                              │    (Detalle)     │
         │                              └────────┬─────────┘
         │                                       │
         │    [Botón "Volver a Inicio"] ─────────┘
         │    (popUpTo: InicioFragment)
         │
         └─── [Botón "Ir a Perfil"] ──────────┐
              + Safe Args:                    │
                - nombreUsuario: String       ▼
                - emailUsuario: String  ┌──────────────────┐
                                        │  PerfilFragment  │
                                        │     (Perfil)     │
                                        └──────────────────┘
                                               │
                            [Botón Back del sistema] ─────► Vuelve a Inicio
                            (Manejo automático del back stack)
```

---

## 🚀 CÓMO EJECUTAR EL PROYECTO

### Requisitos
- Android Studio Arctic Fox o superior
- SDK Android 24 o superior
- Emulador Android o dispositivo físico

### Pasos

1. **Abrir el proyecto en Android Studio:**
   ```bash
   File > Open > Seleccionar la carpeta "programacion_tp"
   ```

2. **Sincronizar Gradle:**
   - Android Studio lo hará automáticamente
   - O manualmente: `File > Sync Project with Gradle Files`

3. **Compilar el proyecto:**
   ```bash
   Build > Make Project
   ```
   Esto generará las clases de Safe Args automáticamente.

4. **Ejecutar la aplicación:**
   ```bash
   Run > Run 'app'
   ```
   O presionar `Shift + F10`

5. **Probar la navegación:**
   - La app inicia en **InicioFragment**
   - Presiona "Ir a Detalle" → Navega a DetalleFragment con datos
   - Presiona "Volver a Inicio" → Regresa a InicioFragment
   - Presiona "Ir a Perfil" → Navega a PerfilFragment con datos del usuario
   - Presiona el botón **Back** → Regresa automáticamente a Inicio

---

## 💡 PUNTOS CLAVE PARA LA EXPOSICIÓN

### 1. ¿Qué problema soluciona Navigation Component?

**Navegación tradicional (SIN Navigation Component):**
```java
// Código antiguo - Manual, propenso a errores
FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
transaction.replace(R.id.container, new DetalleFragment());
transaction.addToBackStack(null);
transaction.commit();

// Pasar datos - Sin type-safety
Bundle bundle = new Bundle();
bundle.putString("nombre", "Producto");  // ⚠️ Fácil cometer errores de clave
bundle.putInt("precio", 100);
fragment.setArguments(bundle);
```

**Problemas:**
- ❌ Código repetitivo (boilerplate)
- ❌ Manejo manual del back stack
- ❌ No type-safe para parámetros
- ❌ Fácil cometer errores de navegación
- ❌ Difícil visualizar el flujo de navegación

**CON Navigation Component:**
```java
// Código moderno - Simple, seguro
InicioFragmentDirections.ActionInicioToDetalle action = 
    InicioFragmentDirections.actionInicioToDetalle("Producto", 100);
navController.navigate(action);
```

**Beneficios:**
- ✅ Código conciso y legible
- ✅ Type-safe (verificación en compilación)
- ✅ Back stack automático
- ✅ Visualización gráfica del flujo
- ✅ Menos errores

### 2. Explicación de Componentes Principales

#### a) NavGraph (nav_graph.xml)
**Es el "mapa" de la aplicación:**
- Define todos los destinos (pantallas)
- Define todas las acciones (navegaciones posibles)
- Define argumentos para cada destino
- Se puede visualizar gráficamente en Android Studio

**Ver en Android Studio:** Abrir `nav_graph.xml` > Pestaña "Design"

#### b) NavHostFragment
**Es el "marco/contenedor":**
- Hospeda los fragments durante la navegación
- Maneja el ciclo de vida de fragments
- Intercepta el botón Back del sistema
- Solo necesitas UNO en tu Activity

#### c) NavController
**Es el "piloto/conductor":**
- Ejecuta las navegaciones programáticamente
- Mantiene el back stack
- Proporciona métodos como `navigate()`, `navigateUp()`, `popBackStack()`

#### d) Safe Args
**Es el "mensajero seguro":**
- Plugin de Gradle que genera código automáticamente
- Crea clases type-safe para pasar datos
- Evita errores de casting y claves incorrectas
- Proporciona autocomplete en el IDE

### 3. Demostración Práctica

**Código clave a mostrar durante la exposición:**

```java
// 1. ENVIAR datos (InicioFragment.java)
InicioFragmentDirections.ActionInicioToDetalle action = 
    InicioFragmentDirections.actionInicioToDetalle(
        "Laptop Dell XPS 15",  // Type-safe: String
        1500                    // Type-safe: int
    );
navController.navigate(action);

// 2. RECIBIR datos (DetalleFragment.java)
DetalleFragmentArgs args = DetalleFragmentArgs.fromBundle(getArguments());
String nombre = args.getNombreProducto();  // Autocomplete disponible
int precio = args.getPrecio();
```

### 4. Buenas Prácticas

✅ **DO (Hacer):**
- Definir todas las navegaciones en `nav_graph.xml`
- Usar Safe Args para pasar datos
- Configurar `defaultNavHost="true"` en NavHostFragment
- Usar acciones nombradas (`action_inicio_to_detalle`)
- Definir valores por defecto para argumentos
- Usar animaciones de transición

❌ **DON'T (No hacer):**
- Mezclar Navigation Component con navegación manual
- Pasar datos usando Bundles directamente
- Hardcodear IDs de destinos en el código
- Crear múltiples NavHostFragments innecesariamente
- Olvidar sincronizar Gradle después de cambiar nav_graph.xml

---

## 📚 CONCEPTOS ADICIONALES

### Back Stack (Pila de Retroceso)

El **back stack** es la pila de destinos que el usuario ha visitado. Navigation Component lo maneja automáticamente:

```
Usuario navega:
Inicio → Detalle → Perfil

Back Stack:
┌─────────┐
│ Perfil  │ ← TOP (pantalla actual)
├─────────┤
│ Detalle │
├─────────┤
│ Inicio  │ ← BOTTOM
└─────────┘

Al presionar Back:
Perfil se elimina → Usuario ve Detalle
```

**Control del back stack con `popUpTo`:**
```xml
<action
    android:id="@+id/action_detalle_to_inicio"
    app:destination="@id/inicioFragment"
    app:popUpTo="@id/inicioFragment"
    app:popUpToInclusive="false" />
```
- `popUpTo`: Elimina destinos hasta llegar a este
- `popUpToInclusive="true"`: También elimina el destino especificado

### Deep Links

Los deep links permiten navegar directamente a un destino específico desde fuera de la app (notificaciones, URLs, etc.):

```xml
<fragment android:id="@+id/detalleFragment" ...>
    <deepLink app:uri="myapp://detalle/{productoId}" />
</fragment>
```

**Nota:** No implementado en este proyecto básico, pero es una funcionalidad importante de Navigation Component.

---

## 🔧 DEPENDENCIAS UTILIZADAS

```gradle
// Navigation Component
implementation 'androidx.navigation:navigation-fragment:2.7.5'
implementation 'androidx.navigation:navigation-ui:2.7.5'

// Safe Args Plugin (en build.gradle del proyecto)
classpath "androidx.navigation:navigation-safe-args-gradle-plugin:2.7.5"
```

---

## 📖 REFERENCIAS Y BIBLIOGRAFÍA

1. **Google Developers - Navigation Component:**
   - https://developer.android.com/guide/navigation

2. **Codelabs - Navigation Component:**
   - https://developer.android.com/codelabs/android-navigation

3. **Safe Args Documentation:**
   - https://developer.android.com/guide/navigation/navigation-pass-data#Safe-args

4. **Android Jetpack:**
   - https://developer.android.com/jetpack

---

## ✅ CHECKLIST DE REQUISITOS CUMPLIDOS

### Requisitos del Trabajo Práctico

- [x] **App con 3 pantallas:** Inicio, Detalle, Perfil
- [x] **nav_graph.xml configurado:** Define destinos, acciones y argumentos
- [x] **Navegación con NavController:** Usando `Navigation.findNavController()`
- [x] **Safe Args implementado:** Paso de parámetros type-safe
- [x] **Código funcional:** Compila y ejecuta correctamente
- [x] **Código comentado:** Explicaciones detalladas en cada archivo
- [x] **Documentación completa:** README con conceptos teóricos y prácticos

### Conceptos Demostrados

- [x] NavHostFragment
- [x] NavGraph
- [x] NavController
- [x] Acciones y destinos
- [x] Safe Args
- [x] Back stack automático
- [x] Animaciones de transición
- [x] Manejo del botón Back

---

## 🎓 CONCLUSIÓN

Este proyecto demuestra de manera práctica y completa el uso de **Navigation Component** en Android, cumpliendo con todos los requisitos del trabajo práctico.

**Aprendizajes clave:**
1. Navigation Component simplifica significativamente la navegación en apps Android
2. Safe Args elimina errores comunes al pasar datos entre pantallas
3. El manejo automático del back stack reduce código boilerplate
4. La navegación declarativa (XML) es más mantenible que la programática
5. La visualización gráfica del nav_graph facilita el entendimiento del flujo

**Aplicaciones prácticas:**
- Apps con múltiples pantallas y flujos complejos
- E-commerce (productos, carritos, checkout)
- Redes sociales (feed, perfil, mensajes)
- Cualquier app que requiera navegación estructurada

---

**Grupo 2 - Navigation Component**  
**UNINORTE - Programación II**  
**Ing. Milciades González Dominguez**  
**Fecha: 13/11/2025**
