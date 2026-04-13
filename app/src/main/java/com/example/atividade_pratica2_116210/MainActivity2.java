package com.example.atividade_pratica2_116210;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // recebe a intent e seus dados
        Intent intent = getIntent();
        String nome = intent.getStringExtra("CHAVE_NOME");
        int idade = intent.getIntExtra("CHAVE_IDADE", 0);
        double peso = intent.getDoubleExtra("CHAVE_PESO", 0.0);
        double altura = intent.getDoubleExtra("CHAVE_ALTURA", 0.0);

        // calculo do imc
        double imc = 0;
        if (altura > 0) {
            imc = peso / (altura * altura);
        }

        // classificacao do imc
        String classificacao = "";
        if (imc < 18.5) {
            classificacao = "Abaixo do Peso";
        } else if (imc < 25.0) {
            classificacao = "Saudável";
        } else if (imc < 30.0) {
            classificacao = "Sobrepeso";
        } else if (imc < 35.0) {
            classificacao = "Obesidade Grau I";
        } else if (imc < 40.0) {
            classificacao = "Obesidade Grau II (severa)";
        } else {
            classificacao = "Obesidade Grau III (mórbida)";
        }

        // mapear os textviews pelo xml
        TextView txtNome = findViewById(R.id.valor_nome);
        TextView txtIdade = findViewById(R.id.valor_idade);
        TextView txtPeso = findViewById(R.id.valor_peso);
        TextView txtAltura = findViewById(R.id.valor_altura);
        TextView txtImc = findViewById(R.id.valor_imc);
        TextView txtClass = findViewById(R.id.valor_class);

        // preencher a tela com os dados
        txtNome.setText(nome);
        txtIdade.setText(idade + " anos");
        txtPeso.setText(peso + " Kg");
        txtAltura.setText(altura + " m");

        // formatando o imc + exibindo ele
        txtImc.setText(String.format("%.1f Kg/m²", imc));
        txtClass.setText(classificacao);

        // botao de voltar para a tela 1
        Button btnVoltar = findViewById(R.id.button_activity1);
        btnVoltar.setOnClickListener(v -> {
            Intent it = new Intent(MainActivity2.this, MainActivity.class);
            it.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(it);
        });
    }
    private String getClassName(){
        return getClass().getName();
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onStart() chamado.");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onRestart() chamado.");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onResume() chamado.");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onPause() chamado.");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onStop() chamado.");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.i("Ciclo De Vida", getClassName() + ".onDestroy() chamado.");
    }
}

