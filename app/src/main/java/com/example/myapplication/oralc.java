package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class oralc extends AppCompatActivity {

    Button btnadd20, btnadd21, btnadd22, btnadd23, btnadd24, btnadd25;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oralc);

        // connect buttons
        btnadd20 = findViewById(R.id.btnadd20);
        btnadd21 = findViewById(R.id.btnadd21);
        btnadd22 = findViewById(R.id.btnadd22);
        btnadd23 = findViewById(R.id.btnadd23);
        btnadd24 = findViewById(R.id.btnadd24);
        btnadd25 = findViewById(R.id.btnadd25);

        // click events
        btnadd20.setOnClickListener(v -> addItem("Colgate Maxfresh Toothpaste"));
        btnadd21.setOnClickListener(v -> addItem("Toothbrush Combo"));
        btnadd22.setOnClickListener(v -> addItem("Bamboo Brush"));
        btnadd23.setOnClickListener(v -> addItem("Tongue Cleaner"));
        btnadd24.setOnClickListener(v -> addItem("Mouth Freshner"));
        btnadd25.setOnClickListener(v -> addItem("Mouth Cleaner"));
    }

    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}