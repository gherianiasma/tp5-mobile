
package com.example.tp5;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_resultat extends AppCompatActivity {

    TextView textIMC, textETAT;
    Button btnBack, btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);

        // Liaison avec les composants XML
        textIMC = findViewById(R.id.textIMC);
        textETAT = findViewById(R.id.textETAT);
        btnBack = findViewById(R.id.btnBack);
        btnCall = findViewById(R.id.btnCall);

        // Récupération des données
        Intent intent = getIntent();

        String prenom = intent.getStringExtra("prenom");

        double imc = intent.getDoubleExtra("imc", 0);

        String etat = intent.getStringExtra("etat");

        // Affichage du résultat
        textIMC.setText(
                "Bonjour " + prenom +
                        ", votre IMC est : " +
                        String.format(java.util.Locale.getDefault(),
                                "%.2f", imc)
        );

        textETAT.setText(etat);

        // Changement de couleur selon l'état
        if (etat != null) {

            if (etat.equals("Normal")) {

                textETAT.setTextColor(
                        getResources().getColor(R.color.colorGreen));

            }
            else if (etat.equals("Surpoids")) {

                textETAT.setTextColor(
                        getResources().getColor(R.color.colorOrange));

            }
            else {

                textETAT.setTextColor(
                        getResources().getColor(R.color.colorRed));
            }
        }

        // Bouton RETOUR
        btnBack.setOnClickListener(v -> {
            finish();
        });

        // Bouton APPELER 123
        btnCall.setOnClickListener(v -> {

            Intent appel = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:123")
            );

            startActivity(appel);
        });
    }
}
