package com.example.parking;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ReservaActivity extends AppCompatActivity {

    private Spinner spinnerTipoVehiculo;
    private TextInputEditText inputFecha, inputHoraEntrada, inputHoraSalida;
    private TextView textResumen;
    private MaterialButton btnConfirmarReserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserva);

        inicializarVistas();
        configurarToolbar();
        configurarListeners();
    }

    private void inicializarVistas() {
        spinnerTipoVehiculo = findViewById(R.id.spinner_tipo_vehiculo);
        inputFecha = findViewById(R.id.input_fecha);
        inputHoraEntrada = findViewById(R.id.input_hora_entrada);
        inputHoraSalida = findViewById(R.id.input_hora_salida);
        textResumen = findViewById(R.id.text_resumen);
        btnConfirmarReserva = findViewById(R.id.btn_confirmar_reserva);
    }

    private void configurarToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar_reserva);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Reservar Espacio");
        }

        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void configurarListeners() {
        btnConfirmarReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarReserva();
            }
        });
    }

    private void confirmarReserva() {
        String fecha = inputFecha.getText().toString();
        String horaEntrada = inputHoraEntrada.getText().toString();
        String horaSalida = inputHoraSalida.getText().toString();
        String tipoVehiculo = spinnerTipoVehiculo.getSelectedItem().toString();

        if (fecha.isEmpty() || horaEntrada.isEmpty() || horaSalida.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Aquí iría la lógica de reserva
        String mensaje = "Reserva Confirmada\n\n" +
                "Fecha: " + fecha + "\n" +
                "Entrada: " + horaEntrada + "\n" +
                "Salida: " + horaSalida + "\n" +
                "Vehículo: " + tipoVehiculo + "\n\n" +
                "Total: $18.500";

        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        finish(); // Regresar a MainActivity
    }
}