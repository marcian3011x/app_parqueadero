package com.example.parking;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurar Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Botón Reservar Ahora (Hero)
        MaterialButton btnReservarAhora = findViewById(R.id.btn_reservar_ahora);
        btnReservarAhora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ReservaActivity.class);
                startActivity(intent);
            }
        });

        // Card Reservar
        MaterialCardView cardReservar = findViewById(R.id.card_reservar);
        cardReservar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ReservaActivity.class);
                startActivity(intent);
            }
        });

        // Card Pagar
        MaterialCardView cardPagar = findViewById(R.id.card_pagar);
        cardPagar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Ir a Pagos", Toast.LENGTH_SHORT).show();
                // Aquí iría: Intent intent = new Intent(MainActivity.this, PagosActivity.class);
            }
        });

        // Botón Mi Cuenta
        MaterialButton btnMiCuenta = findViewById(R.id.btn_mi_cuenta);
        btnMiCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Mi Cuenta", Toast.LENGTH_SHORT).show();
            }
        });
    }
}