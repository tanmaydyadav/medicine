package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class admin_log extends AppCompatActivity {

    Button btnLogin;
    EditText etusernamea, etpassworda;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_log);

        etusernamea = findViewById(R.id.etUsernamea);
        etpassworda = findViewById(R.id.etPassworda);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String user = etusernamea.getText().toString().trim();
            String pass = etpassworda.getText().toString().trim();

            if(user.equals("admin") && pass.equals("1234")){

                Toast.makeText(admin_log.this,"Admin Login Success",Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(admin_log.this, admin_dashboard.class);
                startActivity(intent);
                finish();

            } else {

                Toast.makeText(admin_log.this,"Wrong Username or Password",Toast.LENGTH_SHORT).show();
            }

        });
    }
}