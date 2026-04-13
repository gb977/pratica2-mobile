package com.example.atividade_pratica2_116210;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText inputNome = findViewById(R.id.digita_nome);
        EditText inputIdade = findViewById(R.id.digita_idade);
        EditText inputPeso = findViewById(R.id.digita_peso);
        EditText inputAltura = findViewById(R.id.digita_altura);

        Button botaoRelatorio = findViewById(R.id.botao_relatorio);

        // configura a acao de clicar no botao do relatorio
        botaoRelatorio.setOnClickListener(v -> {
            // cria a intent apontando pra tela 2
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);

            try {
                String nome = inputNome.getText().toString();

                int idade = Integer.parseInt(inputIdade.getText().toString());
                double peso = Double.parseDouble(inputPeso.getText().toString());
                double altura = Double.parseDouble(inputAltura.getText().toString());

                // empacota os dados na intend
                intent.putExtra("CHAVE_NOME", nome);
                intent.putExtra("CHAVE_IDADE", idade);
                intent.putExtra("CHAVE_PESO", peso);
                intent.putExtra("CHAVE_ALTURA", altura);

                startActivity(intent); // envia para a nova tela os dados

            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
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