package com.example.cajeroelectronico;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CajeroPrefs";
    private static final String KEY_SALDO  = "saldo";

    private TextView tvSaldo;
    private TextView tvMensaje;
    private EditText etMonto;
    private Button   btnConsignar;
    private Button   btnRetirar;

    private double saldo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSaldo      = findViewById(R.id.tvSaldo);
        tvMensaje    = findViewById(R.id.tvMensaje);
        etMonto      = findViewById(R.id.etMonto);
        btnConsignar = findViewById(R.id.btnConsignar);
        btnRetirar   = findViewById(R.id.btnRetirar);

        cargarSaldo();

        btnConsignar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = etMonto.getText().toString().trim();

                if (texto.isEmpty()) {
                    tvMensaje.setText("Por favor ingresa un monto.");
                    tvMensaje.setTextColor(0xFFF2F044); // amarillo
                    return;
                }

                double monto = Double.parseDouble(texto);

                if (monto <= 0) {
                    tvMensaje.setText("El monto debe ser mayor a cero.");
                    tvMensaje.setTextColor(0xFFF2F044); // amarillo
                    return;
                }

                saldo += monto;
                guardarSaldo();
                actualizarVista();
                etMonto.setText("");
                tvMensaje.setText("Consignacion exitosa de $ " + String.format("%.2f", monto));
                tvMensaje.setTextColor(0xFFF2F044); // amarillo
            }
        });

        btnRetirar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = etMonto.getText().toString().trim();

                if (texto.isEmpty()) {
                    tvMensaje.setText("Por favor ingresa un monto.");
                    tvMensaje.setTextColor(0xFFF2F044); // amarillo
                    return;
                }

                double monto = Double.parseDouble(texto);

                if (monto <= 0) {
                    tvMensaje.setText("El monto debe ser mayor a cero.");
                    tvMensaje.setTextColor(0xFFF2F044); // amarillo
                    return;
                }

                if (monto > saldo) {
                    tvMensaje.setText("Transaccion invalida: saldo insuficiente.");
                    tvMensaje.setTextColor(0xFFFF5252); // rojo
                    return;
                }

                saldo -= monto;
                guardarSaldo();
                actualizarVista();
                etMonto.setText("");
                tvMensaje.setText("Retiro exitoso de $ " + String.format("%.2f", monto));
                tvMensaje.setTextColor(0xFFF2F044); // amarillo
            }
        });
    }

    private void cargarSaldo() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        saldo = Double.longBitsToDouble(prefs.getLong(KEY_SALDO, Double.doubleToLongBits(0.0)));
        actualizarVista();
    }

    private void guardarSaldo() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putLong(KEY_SALDO, Double.doubleToLongBits(saldo));
        editor.apply();
    }

    private void actualizarVista() {
        tvSaldo.setText("$ " + String.format("%.2f", saldo));
    }
}