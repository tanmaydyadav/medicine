package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class hairc extends AppCompatActivity {

    Button btnadd26, btnadd27, btnadd28, btnadd29, btnadd30, btnadd31;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hairc);

        // connect buttons
        btnadd26 = findViewById(R.id.btnadd26);
        btnadd27 = findViewById(R.id.btnadd27);
        btnadd28 = findViewById(R.id.btnadd28);
        btnadd29 = findViewById(R.id.btnadd29);
        btnadd30 = findViewById(R.id.btnadd30);
        btnadd31 = findViewById(R.id.btnadd31);

        // click events
        btnadd26.setOnClickListener(v -> addItem("Hair Kertain"));
        btnadd27.setOnClickListener(v -> addItem("Panteen Shampoo"));
        btnadd28.setOnClickListener(v -> addItem("Glycerin Rose Water"));
        btnadd29.setOnClickListener(v -> addItem("Combo of Loreal Shampoo"));
        btnadd30.setOnClickListener(v -> addItem("Plix Hair Oil"));
        btnadd31.setOnClickListener(v -> addItem("Hair Massage Oil"));
    }

    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}