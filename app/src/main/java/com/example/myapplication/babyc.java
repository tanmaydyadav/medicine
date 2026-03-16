package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class babyc extends AppCompatActivity {

    Button btnadd9, btnadd10, btnadd11, btnadd12, btnadd13, btnadd14;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_babyc);

        // connect buttons
        btnadd9 = findViewById(R.id.btnadd9);
        btnadd10 = findViewById(R.id.btnadd10);
        btnadd11 = findViewById(R.id.btnadd11);
        btnadd12 = findViewById(R.id.btnadd12);
        btnadd13 = findViewById(R.id.btnadd13);
        btnadd14 = findViewById(R.id.btnadd14);

        // clicks
        btnadd9.setOnClickListener(v -> addItem("Baby Cream"));
        btnadd10.setOnClickListener(v -> addItem("Baby Massage Oil"));
        btnadd11.setOnClickListener(v -> addItem("Baby Lotion"));
        btnadd12.setOnClickListener(v -> addItem("Smoothing Baby Rub"));
        btnadd13.setOnClickListener(v -> addItem("Baby Powder"));
        btnadd14.setOnClickListener(v -> addItem("Baby Boonisan"));
    }

    // add to firebase cart
    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}