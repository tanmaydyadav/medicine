package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class diabetesc extends AppCompatActivity {

    Button btnadd45, btnadd46, btnadd47, btnadd48;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diabetesc);

        // connect buttons
        btnadd45 = findViewById(R.id.btnadd45);
        btnadd46 = findViewById(R.id.btnadd46);
        btnadd47 = findViewById(R.id.btnadd47);
        btnadd48 = findViewById(R.id.btnadd48);


        // clicks
        btnadd45.setOnClickListener(v -> addItem(" Metformin 500mg"));
        btnadd46.setOnClickListener(v -> addItem(" Glimepiride 2mg"));
        btnadd47.setOnClickListener(v -> addItem(" Glibenclamide 5mg"));
        btnadd48.setOnClickListener(v -> addItem(" Dapagliflozin 10mg"));

    }

    // add to firebase cart
    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}