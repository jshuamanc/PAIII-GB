package pe.unc.sistema.appactividades;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundaActividad extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_segunda_actividad);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String mensaje = getIntent().getStringExtra("mensaje");

        TextView tvMensaje = findViewById(R.id.tvMensaje);
        tvMensaje.setText(mensaje);
        Toast.makeText(this,mensaje,Toast.LENGTH_LONG).show();

        Button btnIntentImplicito = findViewById(R.id.btnIntentImplicito);
        btnIntentImplicito.setOnClickListener(v -> {
            Intent abrirUrl = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.unc.edu.pe"));
            startActivity(abrirUrl);
        });

    }
}