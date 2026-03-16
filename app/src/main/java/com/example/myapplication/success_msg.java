package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class success_msg extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success_msg);


        new Handler().postDelayed(() -> {
            Intent intent = new Intent(success_msg.this, myorder.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}