package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class coldc extends AppCompatActivity {

    Button btnadd40, btnadd41, btnadd42, btnadd43, btnadd44;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coldc); // <-- match your layout XML

        // connect buttons
        btnadd40 = findViewById(R.id.btnadd40);
        btnadd41 = findViewById(R.id.btnadd41);
        btnadd42 = findViewById(R.id.btnadd42);
        btnadd43 = findViewById(R.id.btnadd43);
        btnadd44 = findViewById(R.id.btnadd44);

        // click listeners
        btnadd40.setOnClickListener(v -> addItem("Vicks Balm"));
        btnadd41.setOnClickListener(v -> addItem("Strepsils 24pt"));
        btnadd42.setOnClickListener(v -> addItem("Crocin Cold and Flu"));
        btnadd43.setOnClickListener(v -> addItem("Bendryl Total"));
        btnadd44.setOnClickListener(v -> addItem("Ascoril Syrup"));

    }

    private void addItem(String name){
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Cart");
        ref.push().setValue(name);
        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
    }
}