package com.example.epargne;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class GoalChoiceActivity extends AppCompatActivity {

    private RadioGroup radioGroupGoals;
    private Button buttonNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal_choice);

        // Lier les éléments
        radioGroupGoals = findViewById(R.id.radioGroupGoals);
        buttonNext = findViewById(R.id.buttonNext);

        // Gérer le clic sur SUIVANT
        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Vérifier quel bouton radio est sélectionné
                int selectedId = radioGroupGoals.getCheckedRadioButtonId();

                if (selectedId == -1) {
                    // Aucun bouton sélectionné
                    Toast.makeText(GoalChoiceActivity.this,
                            "Veuillez choisir un objectif",
                            Toast.LENGTH_SHORT).show();
                } else {
                    // Un bouton est sélectionné
                    RadioButton radioButton = findViewById(selectedId);
                    String goal = radioButton.getText().toString();

                    // ENVOYER vers MyGoalsActivity
                    Intent intent = new Intent(GoalChoiceActivity.this, MyGoalsActivity.class);
                    intent.putExtra("GOAL_TYPE", goal);
                    intent.putExtra("SOURCE", "NEW_GOAL");
                    startActivity(intent);
                    finish(); // Fermer cet écran
                }
            }
        });
    }
}