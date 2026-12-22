package pe.edu.paiii.grupob.appnotas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import kotlin.TuplesKt;

public class MainActivity extends AppCompatActivity {
    TextView tvResultado;
    EditText etNombre, etCodigo, etNota1, etNota2;
    ArrayList<String> listaEstudiantes = new ArrayList<String>() ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvResultado = findViewById(R.id.tvResultado);
        etNombre = findViewById(R.id.etNombre);
        etCodigo = findViewById(R.id.etCodigo);
        etNota1 = findViewById(R.id.etNota1);
        etNota2 = findViewById(R.id.etNota2);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v-> RegistarEstudiante());

        Button btnLista = findViewById(R.id.btnLista);
        btnLista.setOnClickListener(v->{
            Intent detalle = new Intent(this,ListaActivity.class);
            detalle.putStringArrayListExtra("estudiantes",listaEstudiantes);
            startActivity(detalle);

        });
    }

    private void RegistarEstudiante(){
        String nombre = etNombre.getText().toString().trim();
        String codigo = etCodigo.getText().toString().trim();
        String sNota1 = etNota1.getText().toString().trim();
        String sNota2 = etNota2.getText().toString().trim();

        if(nombre.isEmpty()){
            Toast.makeText(this,"El nombre esta vacio",Toast.LENGTH_LONG).show();
            return;
        }

        if(Estudiante.validarCodigo(codigo)){
            Toast.makeText(this,"El codigo debe tener 6 digitos",Toast.LENGTH_LONG).show();
            return;
        }

        double nota1 = Double.parseDouble(sNota1);
        double nota2 = Double.parseDouble(sNota2);

        Estudiante estudiante = new Estudiante(nombre, codigo,nota1,nota2);
        listaEstudiantes.add(estudiante.toString());

        tvResultado.setText("Registrado: "+estudiante.toString());
        etNombre.setText("");
        etCodigo.setText("");
        etNota1.setText("");
        etNota2.setText("");
    }
}