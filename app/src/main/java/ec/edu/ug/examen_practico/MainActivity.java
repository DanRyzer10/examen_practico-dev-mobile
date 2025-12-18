package ec.edu.ug.examen_practico;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivityLifecycle";
    private EditText etNombre;
    private Button btnGuardar, btnVerPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate");

        etNombre = findViewById(R.id.etNombre);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerPerfil = findViewById(R.id.btnVerPerfil);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarPerfil();
            }
        });

        btnVerPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString().trim();
                if (nombre.isEmpty()) {
                    SharedPreferences prefs = getSharedPreferences("PerfilUsuario", MODE_PRIVATE);
                    nombre = prefs.getString("usuario", "");
                }
                
                if (!nombre.isEmpty()) {
                    navegarAProfile(nombre);
                } else {
                    Toast.makeText(MainActivity.this, "No hay perfil guardado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void guardarPerfil() {
        String nombre = etNombre.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar en SharedPreferences
        SharedPreferences prefs = getSharedPreferences("PerfilUsuario", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("usuario", nombre);
        editor.apply();

        // Guardar en archivo interno perfil.txt
        String fechaActual = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        String contenido = "Nombre: " + nombre + " FechaRegistro: " + fechaActual;

        try (FileOutputStream fos = openFileOutput("perfil.txt", Context.MODE_PRIVATE)) {
            fos.write(contenido.getBytes());
            Toast.makeText(this, "Perfil guardado con éxito", Toast.LENGTH_SHORT).show();
            navegarAProfile(nombre);
        } catch (Exception e) {
            Log.e(TAG, "Error al escribir en archivo", e);
            Toast.makeText(this, "Error al guardar el archivo", Toast.LENGTH_SHORT).show();
        }
    }

    private void navegarAProfile(String nombre) {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        intent.putExtra("nombre_usuario", nombre);
        startActivity(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }
}
