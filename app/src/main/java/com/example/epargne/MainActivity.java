package com.example.epargne;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Tableau de citations
    private String[] quotes = {
            "Petit à petit, l'oiseau fait son nid",
            "L'épargne est la mère de la fortune",
            "Qui épargne, acquiert",
            "Le premier pas vers la richesse est l'épargne",
            "Économise aujourd'hui, profite demain"
    };

    private TextView textViewQuote;
    private Button buttonNewGoal;
    private Button buttonMyGoals;
    private Button buttonTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Lier les éléments
        textViewQuote = findViewById(R.id.textViewQuote);
        buttonNewGoal = findViewById(R.id.buttonNewGoal);
        buttonMyGoals = findViewById(R.id.buttonMyGoals);
        buttonTips = findViewById(R.id.buttonTips);

        // 2. Changer la citation aléatoirement
        changeQuote();

        // 3. Gérer le clic sur NOUVEL OBJECTIF
        buttonNewGoal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ouvre GoalChoiceActivity (choix avec boutons radio)
                Intent intent = new Intent(MainActivity.this, GoalChoiceActivity.class);
                startActivity(intent);
            }
        });

        // 4. Gérer le clic sur MES OBJECTIFS
        buttonMyGoals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ouvre DIRECTEMENT MyGoalsActivity (convertisseur général)
                Intent intent = new Intent(MainActivity.this, MyGoalsActivity.class);
                intent.putExtra("SOURCE", "MY_GOALS");
                startActivity(intent);
            }
        });

        // 5. Gérer le clic sur CONSEILS
        buttonTips.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TipsActivity.class);
                startActivity(intent);
            }
        });
    }

    // Méthode pour changer la citation
    private void changeQuote() {
        Random random = new Random();
        int index = random.nextInt(quotes.length);
        textViewQuote.setText(quotes[index]);
    }
}