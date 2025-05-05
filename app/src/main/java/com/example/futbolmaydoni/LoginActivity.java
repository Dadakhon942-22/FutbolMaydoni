package com.example.futbolmaydoni;

import android.content.Intent;
import android.widget.Toast;
import android.widget.Button;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {
    EditText emailInput, passwordInput;
    Button loginBtn, goToRegister;
    FirebaseAuth auth;

    // Bu yerda admin email manzilini yozasiz
    private final String ADMIN_EMAIL = "admin@gmail.com"; // <-- o'zingizning admin email

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginBtn = findViewById(R.id.loginBtn);
        goToRegister = findViewById(R.id.goToRegister);

        auth = FirebaseAuth.getInstance();

        loginBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Maydonlarni to‘ldiring", Toast.LENGTH_SHORT).show();
            } else {
                auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                // Email tekshiruvi orqali adminni aniqlash
                                if (email.equalsIgnoreCase(ADMIN_EMAIL)) {
                                    startActivity(new Intent(this, AddGazonchiActivity.class));
                                } else {
                                    startActivity(new Intent(this, HomeActivity.class));
                                }
                                finish();
                            } else {
                                Toast.makeText(this, "Login yoki parol xato", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

        goToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}
