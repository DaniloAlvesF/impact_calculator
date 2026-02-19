package com.example.impactcalculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Questionario extends AppCompatActivity {

    private RadioGroup rgTransporte, rgCarne, rgRecicla;
    private Button btnCalcular;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_questionario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rgTransporte = findViewById(R.id.rgTransporte);
        rgCarne = findViewById(R.id.rgCarne);
        rgRecicla = findViewById(R.id.rgRecicla);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(this::calcularPegada);
    }
    public void calcularPegada(View view) {
        int pontuacao = calcularPontuacao();

        // Usar o mesmo extra que a Activity Resultado espera
        double pegada = pontuacao; // ou você pode converter para double se quiser

        Intent intent = new Intent(this, Resultado.class);
        intent.putExtra("pegada", pegada);
        startActivity(intent);
    }

    private int calcularPontuacao() {
        int pontos = 0;

        // Transporte
        int transporte = rgTransporte.getCheckedRadioButtonId();
        if (transporte == R.id.rbCarro) pontos += 3;
        else if (transporte == R.id.rbCarona) pontos += 2;
        else if (transporte == R.id.rbBicicleta) pontos += 1;

        // Alimentação
        int carne = rgCarne.getCheckedRadioButtonId();
        if (carne == R.id.rbDiario) pontos += 3;
        else if (carne == R.id.rbAlgunsDias) pontos += 2;
        else if (carne == R.id.rbRaramente) pontos += 1;

        // Reciclagem
        int recicla = rgRecicla.getCheckedRadioButtonId();
        if (recicla == R.id.rbNunca) pontos += 3;
        else if (recicla == R.id.rbAsVezes) pontos += 2;
        else if (recicla == R.id.rbSempre) pontos += 1;

        return pontos;
    }
}