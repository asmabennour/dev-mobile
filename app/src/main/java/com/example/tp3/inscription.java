package com.example.esprit;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Inscription extends AppCompatActivity {

    private EditText editTextNom;
    private EditText editTextPrenom;
    private EditText editTextEmail;
    private EditText editTextPassword;
    private EditText editTextConfirmPassword;
    private Button buttonInscription;
    private TextView textViewConnexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscription);

        // Initialisation des vues
        editTextNom = findViewById(R.id.editTextNom);
        editTextPrenom = findViewById(R.id.editTextPrenom);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        buttonInscription = findViewById(R.id.buttonInscription);
        textViewConnexion = findViewById(R.id.textViewConnexion);

        // Gestion du clic sur le bouton S'inscrire
        buttonInscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inscrireUtilisateur();
            }
        });

        // Gestion du clic sur "Se connecter"
        textViewConnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Redirection vers la page de connexion
                Intent intent = new Intent(Inscription.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void inscrireUtilisateur() {
        // Récupération des valeurs
        String nom = editTextNom.getText().toString().trim();
        String prenom = editTextPrenom.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();
        String confirmPassword = editTextConfirmPassword.getText().toString().trim();

        // Validation des champs
        if (TextUtils.isEmpty(nom)) {
            editTextNom.setError("Le nom est requis");
            editTextNom.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(prenom)) {
            editTextPrenom.setError("Le prénom est requis");
            editTextPrenom.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            editTextEmail.setError("L'email est requis");
            editTextEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Veuillez entrer un email valide");
            editTextEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            editTextPassword.setError("Le mot de passe est requis");
            editTextPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            editTextPassword.setError("Le mot de passe doit contenir au moins 6 caractères");
            editTextPassword.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            editTextConfirmPassword.setError("Veuillez confirmer le mot de passe");
            editTextConfirmPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            editTextConfirmPassword.setError("Les mots de passe ne correspondent pas");
            editTextConfirmPassword.requestFocus();
            return;
        }

        // Si toutes les validations sont OK
        // Ici vous pouvez ajouter votre logique d'inscription (base de données, API, etc.)
        Toast.makeText(this, "Inscription réussie pour " + prenom + " " + nom, Toast.LENGTH_LONG).show();

        // Redirection vers la page de connexion après inscription
        Intent intent = new Intent(Inscription.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    // Méthode pour gérer le bouton retour
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(Inscription.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}