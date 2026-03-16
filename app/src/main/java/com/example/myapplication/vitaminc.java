package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class vitaminc extends AppCompatActivity {

    Button btnadd49, btnadd50, btnadd51, btnadd52;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vitaminc);

        // connect buttons
        btnadd49 = findViewById(R.id.btnadd49);
        btnadd50 = findViewById(R.id.btnadd50);
        btnadd51 = findViewById(R.id.btnadd51);
        btnadd52 = findViewById(R.id.btnadd52);


        // clicks
        btnadd49.setOnClickListener(v -> addItem("Vitamin C 500mg "));
        btnadd50.setOnClickListener(v -> addItem(" Vitamin D3 60,000 IU"));
        btnadd51.setOnClickListener(v -> addItem("Multivitamin Tablet "));
        btnadd52.setOnClickListener(v -> addItem(" Zinc + Vitamin C Tablet"));

    }

    // add to firebase cart
    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}