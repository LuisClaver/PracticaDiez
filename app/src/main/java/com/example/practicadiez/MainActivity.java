package com.example.practicadiez;

import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private EditText nameEditText, emailEditText, passwordEditText;
    private Button validateButton;
    private CoordinatorLayout coordinatorLayout;

    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Formulario");



        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        validateButton = findViewById(R.id.validateButton);
        coordinatorLayout = findViewById(R.id.coordinatorLayout);



        validateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    Snackbar.make(coordinatorLayout, "¡Formulario validado correctamente!", Snackbar.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "Por favor, corrija los errores.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    private boolean validateForm() {
        boolean isValid = true;

        String name = nameEditText.getText().toString();
        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();

        if (TextUtils.isEmpty(name)) {
            nameEditText.setError("El nombre es requerido.");
            isValid = false;
        } else {
            nameEditText.setError(null);
        }

        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("El correo es requerido.");
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.setError("Por favor, ingrese un correo válido.");
            isValid = false;
        } else {
            emailEditText.setError(null);
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("La contraseña es requerida.");
            isValid = false;
        } else if (password.length() < 6) {
            passwordEditText.setError("La contraseña debe tener al menos 6 caracteres.");
            isValid = false;
        } else {
            passwordEditText.setError(null);
        }

        return isValid;
    }
}