package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class loginpage extends AppCompatActivity {

    DatabaseReference ref;
    EditText etUsername, etPassword;
    Button btnLogin;
    TextView ss, logadd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginpage);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        logadd = findViewById(R.id.logadd);
        ss = findViewById(R.id.ss);

        ref = FirebaseDatabase.getInstance().getReference("customer_signup");

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(loginpage.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            ref.child(username).addListenerForSingleValueEvent(new ValueEventListener() {

                @Override
                public void onDataChange(DataSnapshot snapshot) {

                    if (snapshot.exists()) {

                        String dbPassword = snapshot.child("password").getValue(String.class);

                        if (dbPassword != null && dbPassword.equals(password)) {

                            SharedPreferences.Editor editor = getSharedPreferences("loginPrefs", MODE_PRIVATE).edit();
                            editor.putBoolean("isLoggedIn", true);
                            editor.apply();

                            Intent i = new Intent(loginpage.this, homepage.class);
                            i.putExtra("name", username);
                            startActivity(i);
                            finish();

                        } else {
                            Toast.makeText(loginpage.this, "Incorrect password", Toast.LENGTH_SHORT).show();
                        }

                    } else {
                        Toast.makeText(loginpage.this, "Username not found", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    Toast.makeText(loginpage.this, "Database error", Toast.LENGTH_SHORT).show();
                }
            });

        });

        ss.setOnClickListener(v -> {
            Intent i = new Intent(loginpage.this, signin.class);
            startActivity(i);
        });

        logadd.setOnClickListener(v -> {
            Intent i = new Intent(loginpage.this, admin_log.class);
            startActivity(i);
        });

    }
}