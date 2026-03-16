package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class women extends AppCompatActivity {

    Button btnadd32, btnadd33, btnadd34, btnadd35, btnadd36, btnadd37;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_women);

        // connect buttons
        btnadd32 = findViewById(R.id.btnadd32);
        btnadd33 = findViewById(R.id.btnadd33);
        btnadd34 = findViewById(R.id.btnadd34);
        btnadd35 = findViewById(R.id.btnadd35);
        btnadd36 = findViewById(R.id.btnadd36);
        btnadd37 = findViewById(R.id.btnadd37);

        // click events
        btnadd32.setOnClickListener(v -> addItem("Sanitary Pads(Paree Xl)"));
        btnadd33.setOnClickListener(v -> addItem("Sofy Anti Bacteria Pad"));
        btnadd34.setOnClickListener(v -> addItem("Beauty Razor"));
        btnadd35.setOnClickListener(v -> addItem("Dove RollOn"));
        btnadd36.setOnClickListener(v -> addItem("Facial Hair Remover(pack of 3)"));
        btnadd37.setOnClickListener(v -> addItem("Hot Water Bag(Combo)"));
    }

    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}