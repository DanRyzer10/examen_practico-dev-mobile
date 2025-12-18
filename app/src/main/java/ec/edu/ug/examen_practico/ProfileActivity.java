package ec.edu.ug.examen_practico;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvSaludo;
    private Button btnEliminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvSaludo = findViewById(R.id.tvSaludo);
        btnEliminar = findViewById(R.id.btnEliminar);

        // Recibir el nombre enviado por Intent
        String nombre = getIntent().getStringExtra("nombre_usuario");
        if (nombre != null && !nombre.isEmpty()) {
            tvSaludo.setText("Bienvenido, " + nombre);
        }

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarPerfil();
            }
        });
    }

    private void eliminarPerfil() {
        // Borrar perfil.txt
        deleteFile("perfil.txt");

        // Eliminar "usuario" en SharedPreferences
        SharedPreferences prefs = getSharedPreferences("PerfilUsuario", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove("usuario");
        editor.apply();

        // Mostrar Toast
        Toast.makeText(this, "Perfil eliminado", Toast.LENGTH_SHORT).show();

        // Cerrar Activity
        finish();
    }
}
