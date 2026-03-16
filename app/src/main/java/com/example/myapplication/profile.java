package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class profile extends AppCompatActivity {

    EditText name, age, mobile, address, gender, city;
    Button saveBtn, logoutBtn;
    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        name = findViewById(R.id.etname);
        age = findViewById(R.id.etAge);
        mobile = findViewById(R.id.etMobile);
        address = findViewById(R.id.etAddress);
        gender = findViewById(R.id.etGender);
        city = findViewById(R.id.etCity);

        saveBtn = findViewById(R.id.btnSave);
        logoutBtn = findViewById(R.id.btnlogout1);

        ref = FirebaseDatabase.getInstance().getReference("UserProfile");

        saveBtn.setOnClickListener(v -> {

            String n = name.getText().toString();
            String a = age.getText().toString();
            String m = mobile.getText().toString();
            String ad = address.getText().toString();
            String g = gender.getText().toString();
            String c = city.getText().toString();

            if(n.isEmpty() || a.isEmpty() || m.isEmpty() || ad.isEmpty()){
                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            HashMap<String,String> data = new HashMap<>();
            data.put("name", n);
            data.put("age", a);
            data.put("mobile", m);
            data.put("address", ad);
            data.put("gender", g);
            data.put("city", c);

            ref.push().setValue(data).addOnSuccessListener(unused -> {

                Toast.makeText(profile.this,"Profile Saved",Toast.LENGTH_SHORT).show();

                // 👉 change homepage.class if needed
                startActivity(new Intent(profile.this, homepage.class));
                finish();
            });
        });

        logoutBtn.setOnClickListener(v -> {
            startActivity(new Intent(profile.this, loginpage.class));
            finish();
        });
    }
}