package pe.unc.sistema.appactividades;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private TextView tvEstado;
    private ArrayList<String> listaEstados;
    private ArrayAdapter<String> adaptador;

    private final ActivityResultLauncher<String> lanzadorPermisoLlamada = registerForActivityResult(new ActivityResultContracts.RequestPermission(), concedido -> {
        if(concedido){
            llamarTelefono();
        }else{
            Toast.makeText(this,"Permiso Denegado, no esposible ejecutar la llamada", Toast.LENGTH_LONG).show();
        }
    });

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

        tvEstado = findViewById(R.id.tvEstado);
        tvEstado.setText("1. onCreate(): Actividad Creada");

        ListView lvEstados = findViewById(R.id.lvEstados);
        listaEstados = new ArrayList<>();
        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,listaEstados);
        lvEstados.setAdapter(adaptador);

        registrarEvento("1. onCreate(): Actividad Creada");

        Button btnIntentExplicito = findViewById(R.id.btnIntentExplicito);
        btnIntentExplicito.setOnClickListener(v -> {
            Intent actividad2 = new Intent(this,SegundaActividad.class);
            actividad2.putExtra("mensaje","Llamada desde el main activity");
            startActivity(actividad2);
        });


        Button btnLlamar = findViewById(R.id.btnLlamar);
        btnLlamar.setOnClickListener(v->{
            if(ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)==
                    PackageManager.PERMISSION_GRANTED){
                llamarTelefono();
            }else{
                lanzadorPermisoLlamada.launch(Manifest.permission.CALL_PHONE);
            }
        });

    }

    private void llamarTelefono(){
        Intent intentLlamar = new Intent(Intent.ACTION_CALL, Uri.parse("tel:903186907"));
        startActivity(intentLlamar);
    }
    @Override
    protected void onStart() {
        super.onStart();
        tvEstado.setText("2. onStart(): Actividad visible");
        registrarEvento("2. onStart(): Actividad visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        tvEstado.setText("3. onResume(): Actividad en Primer Plano");
        registrarEvento("3. onResume(): Actividad en Primer Plano");
    }

    @Override
    protected void onPause() {
        super.onPause();
        registrarEvento("4. onPause(): Actividad sin el foco");
    }

    @Override
    protected void onStop() {
        super.onStop();
        registrarEvento("5. onStop(): Actividad oculta");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        registrarEvento("6. onRestart(): Actividad reiniciada");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        registrarEvento("6. onDestroy(): Actividad eliminada");
    }

    private void registrarEvento(String evento){
        listaEstados.add(evento);
        adaptador.notifyDataSetChanged();
        Log.d("APP ACTIVIDADES", evento);
    }
}