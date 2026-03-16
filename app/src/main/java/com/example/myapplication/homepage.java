package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class homepage extends AppCompatActivity {

    ImageView imgPainRelief, imgBabyCare, fd1, digestcare, oralcare,
            haircare, womencare, cartpage, order, profile, cold, diabetes, vitamins;

    Button btnAdd1, btnAdd2, btnadd55, btnadd56;

    TextView tvWelcome;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        // 🔹 Welcome Text
        tvWelcome = findViewById(R.id.tvWelcome);

        String username = getIntent().getStringExtra("name");

        if (username != null) {
            tvWelcome.setText("Welcome " + username);
        }

        // 🔹 Buttons
        btnAdd1 = findViewById(R.id.btnadd1);
        btnAdd2 = findViewById(R.id.btnadd2);
        btnadd55 = findViewById(R.id.btnadd55);
        btnadd56 = findViewById(R.id.btnadd56);

        // 🔹 Images
        fd1 = findViewById(R.id.fd1);
        imgBabyCare = findViewById(R.id.imgBabyCare);
        imgPainRelief = findViewById(R.id.imgPainRelief);
        digestcare = findViewById(R.id.digestcare);
        oralcare = findViewById(R.id.oralcare);
        haircare = findViewById(R.id.haircare);
        womencare = findViewById(R.id.womencare);
        cartpage = findViewById(R.id.cartpage);
        order = findViewById(R.id.order);
        profile = findViewById(R.id.profile);
        cold = findViewById(R.id.cold);
        diabetes = findViewById(R.id.diabetes);
        vitamins = findViewById(R.id.vitamins);

        // 🔹 Add to cart 1
        btnAdd1.setOnClickListener(v -> {

            DatabaseReference ref =
                    FirebaseDatabase.getInstance().getReference("Cart");

            String itemName = "Paracetamol 500mg";

            ref.push().setValue(itemName);

            Toast.makeText(homepage.this,
                    "Paracetamol Added To Cart",
                    Toast.LENGTH_SHORT).show();
        });

        // 🔹 Add to cart 2
        btnAdd2.setOnClickListener(v -> {

            DatabaseReference ref =
                    FirebaseDatabase.getInstance().getReference("Cart");

            String itemName = "OMMED";

            ref.push().setValue(itemName);

            Toast.makeText(homepage.this,
                    "OMMED Added To Cart",
                    Toast.LENGTH_SHORT).show();
        });

        btnadd55.setOnClickListener(v -> {

            DatabaseReference ref =
                    FirebaseDatabase.getInstance().getReference("Cart");

            String itemName = "Cipladine 15g";

            ref.push().setValue(itemName);

            Toast.makeText(homepage.this,
                    "Cipladine Added To Cart",
                    Toast.LENGTH_SHORT).show();
        });

        btnadd56.setOnClickListener(v -> {

            DatabaseReference ref =
                    FirebaseDatabase.getInstance().getReference("Cart");

            String itemName = "Cofsils 10x";

            ref.push().setValue(itemName);

            Toast.makeText(homepage.this,
                    "Cofsils Added To Cart",
                    Toast.LENGTH_SHORT).show();
        });

        // 🔹 Navigation

        imgPainRelief.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, painr.class)));

        imgBabyCare.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, babyc.class)));

        fd1.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, feedback.class)));

        digestcare.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, digestivec.class)));

        oralcare.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, oralc.class)));

        haircare.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, hairc.class)));

        womencare.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, women.class)));

        cartpage.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, cart.class)));

        order.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, myorder.class)));

        profile.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, profile.class)));

        cold.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, coldc.class)));

        diabetes.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, diabetesc.class)));

        vitamins.setOnClickListener(v ->
                startActivity(new Intent(homepage.this, vitaminc.class)));
    }
}