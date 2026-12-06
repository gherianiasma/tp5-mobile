package com.example.tp5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPrenom, etPoids, etTaille;
    RadioGroup rgSexe;
    Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les composants XML
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rgSexe = findViewById(R.id.rgSexe);
        btnCalculer = findViewById(R.id.btnCalculer);

        // Gestion du bouton CALCULER
        btnCalculer.setOnClickListener(v -> {

            // Récupération des valeurs
            String prenom = etPrenom.getText().toString().trim();
            String poidsStr = etPoids.getText().toString().trim();
            String tailleStr = etTaille.getText().toString().trim();

            // Vérification des champs
            if (prenom.isEmpty() ||
                    poidsStr.isEmpty() ||
                    tailleStr.isEmpty() ||
                    rgSexe.getCheckedRadioButtonId() == -1) {

                Toast.makeText(this,
                        "Veuillez remplir tous les champs",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            try {

                // Conversion en double
                double poids = Double.parseDouble(
                        poidsStr.replace(',', '.'));

                double taille = Double.parseDouble(
                        tailleStr.replace(',', '.'));

                // Vérification des valeurs
                if (poids <= 0 || taille <= 0) {
                    Toast.makeText(this,
                            "Poids et taille doivent être positifs",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Calcul de l'IMC
                double imc = poids / (taille * taille);

                // Interprétation de l'IMC
                String etat;

                if (imc < 18.5) {
                    etat = "Maigreur";
                }
                else if (imc < 25) {
                    etat = "Normal";
                }
                else if (imc < 30) {
                    etat = "Surpoids";
                }
                else {
                    etat = "Obésité";
                }

                // Création d'un Intent Explicite
                Intent intent = new Intent(
                        MainActivity.this,
                        activity_resultat.class
                );

                // Transfert des données
                intent.putExtra("prenom", prenom);
                intent.putExtra("imc", imc);
                intent.putExtra("etat", etat);

                // Ouverture de la deuxième activité
                startActivity(intent);

            }
            catch (NumberFormatException e) {

                Toast.makeText(this,
                        "Veuillez saisir des valeurs numériques valides",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
