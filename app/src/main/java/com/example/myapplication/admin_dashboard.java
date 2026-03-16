package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class admin_dashboard extends AppCompatActivity {

    Button addMed,  manageOrders, manageUsers, logout, deletemed, btnManageOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        addMed = findViewById(R.id.btnAddMedicine);
        manageUsers = findViewById(R.id.btnManageUsers);
        logout = findViewById(R.id.btnLogout);
        deletemed = findViewById(R.id.btnViewMedicine);
        btnManageOrders = findViewById(R.id.btnManageOrders);// IMPORTANT

        // Logout
        logout.setOnClickListener(v -> {
            Intent intent = new Intent(admin_dashboard.this, loginpage.class);
            startActivity(intent);
            finish();
        });

        // Add Medicine
        addMed.setOnClickListener(v -> {
            Intent intent = new Intent(admin_dashboard.this, addmed.class);
            startActivity(intent);
        });

        // Delete Medicine
        deletemed.setOnClickListener(v -> {
            Intent intent = new Intent(admin_dashboard.this, deletemed.class);
            startActivity(intent);
        });

        btnManageOrders.setOnClickListener(v -> {
            Intent intent = new Intent(admin_dashboard.this, viewmed.class);
            startActivity(intent);
        });

    }
}