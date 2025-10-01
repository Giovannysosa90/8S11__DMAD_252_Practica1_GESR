package mx.edu.tesoem.isc.a8s11__dmad_252_practica1_gesr;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import mx.edu.tesoem.isc.a8s11__dmad_252_practica1_gesr.DTO.DatosParce;

public class DespliegeActivity extends AppCompatActivity {
    TextView lblnombre, lbledad, lblcorreo, lblsexo;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_despliege);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lblnombre= findViewById(R.id.lblnombre);
        lbledad= findViewById(R.id.lbledad);
        lblcorreo= findViewById(R.id.lblcorreo);
        lblsexo= findViewById(R.id.lblsexo);

        Bundle datos= getIntent().getExtras();
        Log.i("informacion", "Datos" +datos);
        DatosParce datosParce= datos.getParcelable("datosparce");

        lblnombre.setText(datosParce.getNombre());
        lbledad.setText(String.valueOf( datosParce.getEdad()));
        lblcorreo.setText(datosParce.getCorreo());
        lblsexo.setText(String.valueOf(datosParce.getSexo()));
    }
}