package mx.edu.tesoem.isc.a8s11__dmad_252_practica1_gesr;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import mx.edu.tesoem.isc.a8s11__dmad_252_practica1_gesr.DTO.DatosParce;

public class PrincipalActivity extends AppCompatActivity {
    EditText txtnombre, txtedad, txtcorreo, txtsexo;
    Button btnplenviar;




    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtnombre = findViewById(R.id.txtnombre);
        txtedad = findViewById(R.id.txtedad);
        txtcorreo = findViewById(R.id.txtcorreo);
        txtsexo = findViewById(R.id.txtsexo);
        btnplenviar = findViewById(R.id.btnplenviar);

        btnplenviar.setOnClickListener(v->{
            DatosParce datosParce = new DatosParce(
                    txtnombre.getText().toString(),
                    txtedad.getText().toString(), // aquí edad es String
                    txtcorreo.getText().toString(),
                    txtsexo.getText().toString().charAt(0));
            Intent intent= new Intent(this,DespliegeActivity.class);
            intent.putExtra("datosparce",datosParce);
            startActivity(intent);

        });


    }
}