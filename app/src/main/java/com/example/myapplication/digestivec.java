package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class digestivec extends AppCompatActivity {

    Button btnadd15, btnadd16, btnadd17, btnadd18, btnadd19;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_digestivec);

        // connect buttons
        btnadd15 = findViewById(R.id.btnadd15);
        btnadd16 = findViewById(R.id.btnadd16);
        btnadd17 = findViewById(R.id.btnadd17);
        btnadd18 = findViewById(R.id.btnadd18);
        btnadd19 = findViewById(R.id.btnadd19);

        // click events
        btnadd15.setOnClickListener(v -> addItem("Culturelle Digestive Probiotic"));
        btnadd16.setOnClickListener(v -> addItem("Digestive Enzymes Complex"));
        btnadd17.setOnClickListener(v -> addItem("Digestive Care Liquid Drop"));
        btnadd18.setOnClickListener(v -> addItem("Digestive Capsules 30"));
        btnadd19.setOnClickListener(v -> addItem("Digestive Care Capsules"));
    }

    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}