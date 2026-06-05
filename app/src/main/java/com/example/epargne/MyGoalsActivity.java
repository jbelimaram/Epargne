package com.example.epargne;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MyGoalsActivity extends AppCompatActivity {

    // Déclaration des variables
    private EditText editTextAmount, editTextMonthly;
    private Button buttonCalculate, buttonBack;
    private TextView textViewTitle, textViewResult;
    private String goalType;
    private String source;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_goals);

        // ÉTAPE 1 : Récupérer les données envoyées
        Intent intent = getIntent();
        goalType = intent.getStringExtra("GOAL_TYPE");
        source = intent.getStringExtra("SOURCE");

        // ÉTAPE 2 : Lier les éléments XML aux variables Java
        textViewTitle = findViewById(R.id.textViewTitle);
        editTextAmount = findViewById(R.id.editTextAmount);
        editTextMonthly = findViewById(R.id.editTextMonthly);
        buttonCalculate = findViewById(R.id.buttonCalculate);
        buttonBack = findViewById(R.id.buttonBack);
        textViewResult = findViewById(R.id.textViewResult);

        // ÉTAPE 3 : Adapter l'écran selon la provenance
        if (source != null && source.equals("NEW_GOAL") && goalType != null) {
            // Cas 1 : Vient de "NOUVEL OBJECTIF" (après choix d'objectif)
            textViewTitle.setText("Planifier : " + goalType);
            setDefaultValues(goalType);
        } else {
            // Cas 2 : Vient de "MES OBJECTIFS" (convertisseur général)
            textViewTitle.setText("⏱️ Convertisseur Temps/Épargne");
        }

        // ÉTAPE 4 : Gérer le clic sur CALCULER
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTime();
            }
        });

        // ÉTAPE 5 : Gérer le clic sur RETOUR
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retour à l'accueil
                Intent returnIntent = new Intent(MyGoalsActivity.this, MainActivity.class);
                startActivity(returnIntent);
                finish(); // Fermer cet écran
            }
        });
    }

    // Méthode pour pré-remplir des valeurs par défaut
    private void setDefaultValues(String goal) {
        if (goal.contains("🏠")) {
            editTextAmount.setHint("Ex: 80000 (80,000 DT)");
            editTextMonthly.setHint("Ex: 500 DT/mois");
        } else if (goal.contains("🚗")) {
            editTextAmount.setHint("Ex: 20000 (20,000 DT)");
            editTextMonthly.setHint("Ex: 300 DT/mois");
        } else if (goal.contains("✈️")) {
            editTextAmount.setHint("Ex: 5000 (5,000 DT)");
            editTextMonthly.setHint("Ex: 200 DT/mois");
        } else if (goal.contains("📚")) {
            editTextAmount.setHint("Ex: 10000 (10,000 DT)");
            editTextMonthly.setHint("Ex: 250 DT/mois");
        } else if (goal.contains("🎁")) {
            editTextAmount.setHint("Ex: 15000 (15,000 DT)");
            editTextMonthly.setHint("Ex: 300 DT/mois");
        }
    }

    // Méthode pour calculer le temps
    private void calculateTime() {
        // Récupérer les valeurs saisies
        String amountStr = editTextAmount.getText().toString();
        String monthlyStr = editTextMonthly.getText().toString();

        // Vérifier si les champs sont vides
        if (amountStr.isEmpty() || monthlyStr.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Convertir en nombres
            double amount = Double.parseDouble(amountStr);
            double monthly = Double.parseDouble(monthlyStr);

            // Vérifier division par zéro
            if (monthly <= 0) {
                Toast.makeText(this, "L'épargne mensuelle doit être supérieure à 0", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculer le temps en mois
            double months = amount / monthly;

            // Formater le résultat
            String result;
            if (months < 1) {
                // Moins d'un mois
                int days = (int) (months * 30);
                result = "⏱️ Temps estimé : " + days + " jour(s)";
            } else if (months < 12) {
                // Moins d'un an
                result = "⏱️ Temps estimé : " + String.format("%.1f", months) + " mois";
            } else {
                // Plus d'un an
                int years = (int) (months / 12);
                int remainingMonths = (int) (months % 12);
                result = "⏱️ Temps estimé : " + years + " an(s) et " + remainingMonths + " mois";
            }

            // Afficher le résultat
            textViewResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Veuillez entrer des nombres valides", Toast.LENGTH_SHORT).show();
        }
    }
}