package pe.udu.unc.paiii.demowidgets;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        CheckBox miCheckBox = findViewById(R.id.micheckBox);
        miCheckBox.setOnCheckedChangeListener((btn, isChecked)->{
            if(isChecked){
                btn.setText("CheckBox Marcado!");
                btn.setTextColor(Color.parseColor("#91993A"));
            }else{
                btn.setText("Púlsame");
                btn.setTextColor(Color.parseColor("#000000"));
            }
        });

        miCheckBox.setOnClickListener(v -> {
            boolean estado = miCheckBox.isChecked();
            Toast.makeText(this, "Estado actual: "+estado, Toast.LENGTH_SHORT).show();
        });

        RadioButton radioSi = findViewById(R.id.radio_si);
        RadioButton radioNo = findViewById(R.id.radio_no);

        radioSi.setOnClickListener(v->{
            radioSi.setTextColor(Color.parseColor("#0000FF"));
            Toast.makeText(this, "Seleccionado SI",Toast.LENGTH_SHORT).show();
        });

        radioNo.setOnClickListener(v->{
            radioNo.setTextColor(Color.MAGENTA);
            Toast.makeText(this, "Seleccionado NO",Toast.LENGTH_SHORT).show();
        });

        ImageButton btnLlamar = findViewById(R.id.btnLlamar);
        btnLlamar.setOnClickListener(v->{
            Toast.makeText(this, "Click en el ImageButton", Toast.LENGTH_SHORT).show();
        });

        Spinner spinner = findViewById(R.id.spinner);
        String[] letra = {"Arial","Calibri","Verdana"};
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, letra));

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this, "Seleccionaste: "+letra[position], Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ProgressBar progressBar2 = findViewById(R.id.progressBar2);
        progressBar2.setProgress(70);

    }
}