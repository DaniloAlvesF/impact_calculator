package com.example.impactcalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Resultado extends AppCompatActivity {

    private TextView tvResultado, tvMensagem;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvResultado = findViewById(R.id.tvResultado);
        tvMensagem = findViewById(R.id.tvMensagem);

        double pegada = getIntent().getDoubleExtra("pegada", 0);

        tvResultado.setText(String.format("Sua pegada estimada: %.2f kg CO₂/dia", pegada));

        if (pegada < 10) {
            tvMensagem.setText("Excelente! 🌱 Você tem hábitos muito sustentáveis.");
        } else if (pegada < 25) {
            tvMensagem.setText("Bom trabalho! 💧 Pequenas mudanças podem reduzir ainda mais seu impacto.");
        } else {
            tvMensagem.setText("Atenção 🚗 — Que tal repensar alguns hábitos para diminuir sua pegada?");
        }
    }

    // Método referenciado pelo android:onClick="@+id/btnVoltar" no XML
    public void voltarInicio(View view) {
        finish();
    }
}

