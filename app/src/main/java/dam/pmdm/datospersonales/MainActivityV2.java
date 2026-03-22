package dam.pmdm.datospersonales;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivityV2 extends AppCompatActivity {

    EditText txtNombre, txtApellidos, txtCorreo, txtTelefono;
    SwitchCompat swLog;

    int editTextFocus = 0;
    private static final int TOTAL_FIELDS = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initComponents();
    }

    private void initComponents() {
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
        setFocus(0);
    }

    private void focusDown() {
        int newIndex = (editTextFocus + 1) % TOTAL_FIELDS;
        setFocus(newIndex);
    }

    private void focusUp() {
        int newIndex = (editTextFocus - 1 + TOTAL_FIELDS) % TOTAL_FIELDS;
        setFocus(newIndex);
    }

    private void setFocus(int newIndex) {
        // Obtener texto del campo actual (ANTES de cambiar) y mostrarlo en el log
        String textoAnterior = getEditTextByIndex(editTextFocus).getText().toString();
        mostrarInformacionLog(textoAnterior);

        // Actualizar índice
        editTextFocus = newIndex;

        // Aplicar foco
        getEditTextByIndex(editTextFocus).requestFocus();
    }

    private EditText getEditTextByIndex(int index) {
        switch (index) {
            case 0: return txtNombre;
            case 1: return txtApellidos;
            case 2: return txtCorreo;
            case 3: return txtTelefono;
            default:return txtNombre; // fallback
        }
    }

    private void mostrarInformacionLog(String textoAnterior) {
        if (swLog.isChecked()) {
            Log.i("DatosPersonales", "Texto anterior: " + textoAnterior);
        }
    }
}