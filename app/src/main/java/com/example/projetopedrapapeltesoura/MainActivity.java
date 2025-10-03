package com.example.projetopedrapapeltesoura;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }

    public void selecionarPedra(View view) {
        verificarGanhador("Pedra");
    }

    public void selecionarPapel(View view) {
        verificarGanhador("Papel");
    }

    public void selecionarTesoura(View view) {
        verificarGanhador("Tesoura");
    }

    private String gerarEscolhaAleatoriaAPP() {

        String[] opcoes = {"Pedra", "Papel", "Tesoura"};
        int numeroAleatorio = new Random().nextInt(3);


        ImageView imageAPP = findViewById(R.id.image_APP);
        String escolhaAPP = opcoes[numeroAleatorio];
        switch (escolhaAPP) {
            case "Pedra":
                imageAPP.setImageResource(R.drawable.pedra);
                break;
            case "Papel":
                imageAPP.setImageResource(R.drawable.papel);
                break;
            case "Tesoura":
                imageAPP.setImageResource(R.drawable.tesoura);
                break;

        }
        return escolhaAPP;
    }


    private void verificarGanhador(String escolhaUsuario) {

        String escolhaAPP = gerarEscolhaAleatoriaAPP();
        TextView txtResultado = findViewById(R.id.txt_Resultado);

        if(
            (escolhaAPP == "Pedra" && escolhaUsuario == "Tesoura") ||
            (escolhaAPP == "Papel" && escolhaUsuario == "Pedra" ||
            (escolhaAPP == "Tesoura" && escolhaUsuario == "Papel")
       )){
            txtResultado.setText("Você perdeu!");
        }else if(

            (escolhaUsuario== "Pedra" && escolhaAPP == "Tesoura") ||
            (escolhaUsuario == "Papel" && escolhaAPP == "Pedra") ||
            (escolhaUsuario == "Tesoura" && escolhaAPP == "Papel")
        ){
            txtResultado.setText("Você ganhou!");

        }else{
            txtResultado.setText("Empate!");

        }



    }
}



