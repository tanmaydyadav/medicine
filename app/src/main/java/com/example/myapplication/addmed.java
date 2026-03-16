package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class addmed extends AppCompatActivity {

    EditText etMedName, etPrice, etDesc;
    Button btnAddMed;

    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addmed);

        etMedName = findViewById(R.id.etMedName);
        etPrice = findViewById(R.id.etPrice);
        etDesc = findViewById(R.id.etDesc);
        btnAddMed = findViewById(R.id.btnAddMed);

        ref = FirebaseDatabase.getInstance().getReference("Medicines");

        btnAddMed.setOnClickListener(v -> {

            String name = etMedName.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();

            if(name.isEmpty() || price.isEmpty() || desc.isEmpty()){
                Toast.makeText(addmed.this,"Please fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            HashMap<String,String> map = new HashMap<>();
            map.put("name",name);
            map.put("price",price);
            map.put("description",desc);

            ref.push().setValue(map).addOnCompleteListener(task -> {

                if(task.isSuccessful()){

                    Toast.makeText(addmed.this,
                            "Medicine Added Successfully",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(addmed.this, admin_dashboard.class);
                    startActivity(intent);
                    finish();

                }else{
                    Toast.makeText(addmed.this,
                            "Failed to add medicine",
                            Toast.LENGTH_SHORT).show();
                }

            });

        });
    }
}