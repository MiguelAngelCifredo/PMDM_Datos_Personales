package dam.pmdm.datospersonales;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtApellidos, txtCorreo, txtTelefono;
    SwitchCompat swLog;

    int editTextFocus = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.txtNombre);
        txtApellidos = findViewById(R.id.txtApellidos);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtTelefono = findViewById(R.id.txtTelefono);

        swLog = findViewById(R.id.swLog);

        findViewById(R.id.btnFocusUp).setOnClickListener(v -> focusUp());
        findViewById(R.id.btnFocusDown).setOnClickListener(v -> focusDown());

    }

    @Override
    protected void onStart() {
        super.onStart();
        txtNombre.requestFocus();
    }

    private void focusDown() {
        String textoAnterior;
        switch (editTextFocus) {
            case 0:
                textoAnterior = txtNombre.getText().toString();
                txtApellidos.requestFocus();
                editTextFocus = 1;
                break;
            case 1:
                textoAnterior = txtApellidos.getText().toString();
                txtCorreo.requestFocus();
                editTextFocus = 2;
                break;
            case 2:
                textoAnterior = txtCorreo.getText().toString();
                txtTelefono.requestFocus();
                editTextFocus = 3;
                break;
            default:
                textoAnterior = txtTelefono.getText().toString();
                txtNombre.requestFocus();
                editTextFocus = 0;
                break;
        }
        mostrarInformacionLog(textoAnterior);
    }

    private void focusUp() {
        String textoAnterior;
        switch (editTextFocus) {
            case 0:
                textoAnterior = txtNombre.getText().toString();
                txtTelefono.requestFocus();
                editTextFocus = 3;
                break;
            case 1:
                textoAnterior = txtApellidos.getText().toString();
                txtNombre.requestFocus();
                editTextFocus = 0;
                break;
            case 2:
                textoAnterior = txtCorreo.getText().toString();
                txtApellidos.requestFocus();
                editTextFocus = 1;
                break;
            default:
                textoAnterior = txtTelefono.getText().toString();
                txtCorreo.requestFocus();
                editTextFocus = 2;
                break;
        }
        mostrarInformacionLog(textoAnterior);
    }

    private void mostrarInformacionLog(String textoAnterior) {
        if (swLog.isChecked()) {
            Log.i("DatosPersonales", "Texto anterior: " + textoAnterior);
        }
    }
}