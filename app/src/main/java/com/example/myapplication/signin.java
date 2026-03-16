package com.example.myapplication;

import android.content.Intent;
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

public class signin extends AppCompatActivity {

    DatabaseReference ref;
    EditText etUsername, etPassword, etPassword1;
    Button btnLogin;
    TextView ss;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etPassword1 = findViewById(R.id.etPassword1);
        btnLogin = findViewById(R.id.btnLogin);
        ss = findViewById(R.id.ss);

        ref = FirebaseDatabase.getInstance().getReference("customer_signup");

        // Go to login page
        ss.setOnClickListener(v -> {
            Intent i = new Intent(signin.this, loginpage.class);
            startActivity(i);
        });

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPass = etPassword1.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(signin.this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPass)) {
                Toast.makeText(signin.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            ref.child(username).addListenerForSingleValueEvent(new ValueEventListener() {

                @Override
                public void onDataChange(DataSnapshot snapshot) {

                    if (snapshot.exists()) {
                        Toast.makeText(signin.this, "Username already exists", Toast.LENGTH_SHORT).show();
                    } else {

                        signup_c sc = new signup_c(username, password, confirmPass);
                        ref.child(username).setValue(sc);

                        Toast.makeText(signin.this, "Signup Successful", Toast.LENGTH_SHORT).show();

                        // 👉 Username homepage ला send करतो
                        Intent i = new Intent(signin.this, homepage.class);
                        i.putExtra("name", username);
                        startActivity(i);

                        finish();
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    Toast.makeText(signin.this, "Database Error", Toast.LENGTH_SHORT).show();
                }
            });

        });

    }
}