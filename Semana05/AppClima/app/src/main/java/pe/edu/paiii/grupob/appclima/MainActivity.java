package pe.edu.paiii.grupob.appclima;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    TextView tvTemperatura, tvViento, tvDetalles;
    RequestQueue queue;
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

        tvTemperatura = findViewById(R.id.tvTemperatura);
        tvViento = findViewById(R.id.tvViento);
        tvDetalles = findViewById(R.id.tvDetalle);

        Button btnConsultar = findViewById(R.id.btnConsultar);

        btnConsultar.setOnClickListener(v->{
            consultarClima();
        });

        queue = Volley.newRequestQueue(this);
    }

    private void consultarClima(){
        String url = "https://api.open-meteo.com/v1/forecast?latitude=-7.1638&longitude=-78.5003&current=temperature_2m,wind_speed_10m&timezone=auto";

        tvTemperatura.setText("Consultado API ...");

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try{
                        String zona = response.getString("timezone");
                        double altitud = response.getDouble("elevation");

                        JSONObject current = response.getJSONObject("current");
                        double temperatura = current.getDouble("temperature_2m");
                        double viento = current.getDouble("wind_speed_10m");
                        String hora = current.getString("wind_speed_10m");

                        tvTemperatura.setText("Temperatura: "+temperatura);
                        tvViento.setText("Viento: "+viento);
                        tvDetalles.setText("Zona: "+zona+" | Altitud: "+altitud+" | Actualizado: "+hora);

                    }catch(Exception e){
                        Toast.makeText(this,"Error al leer el JSON"+e.getMessage(),Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    tvTemperatura.setText("Temperatura: --");
                    Toast.makeText(this,"Error de conexion",Toast.LENGTH_LONG).show();
                }
        );

        queue.add(request);

    }

}