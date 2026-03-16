package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class painr extends AppCompatActivity {

    Button btnAdd3, btnAdd4, btnAdd5, btnAdd6, btnAdd7, btnAdd8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_painr);

        btnAdd3 = findViewById(R.id.btnadd3);
        btnAdd4 = findViewById(R.id.btnadd4);
        btnAdd5 = findViewById(R.id.btnadd5);
        btnAdd6 = findViewById(R.id.btnadd6);
        btnAdd7 = findViewById(R.id.btnadd7);
        btnAdd8 = findViewById(R.id.btnadd8);

        btnAdd3.setOnClickListener(v -> addItem("Moov Spray"));
        btnAdd4.setOnClickListener(v -> addItem("Biofreeze Pain Relief Spray"));
        btnAdd5.setOnClickListener(v -> addItem("Pain Relief Patches"));
        btnAdd6.setOnClickListener(v -> addItem("Blue-Emu Cream"));
        btnAdd7.setOnClickListener(v -> addItem("Pain Relief Nerve Pain"));
        btnAdd8.setOnClickListener(v -> addItem("Ultra strength Pain Relief Gel"));
    }

    private void addItem(String name){

        DatabaseReference ref =
                FirebaseDatabase.getInstance().getReference("Cart");

        ref.push().setValue(name);

        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}