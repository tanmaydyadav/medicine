package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class deletemed extends AppCompatActivity {

    ListView listMedicine;

    ArrayList<String> medicineList;
    ArrayList<String> keyList;

    ArrayAdapter<String> adapter;

    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deletemed);

        listMedicine = findViewById(R.id.listMedicine);

        medicineList = new ArrayList<>();
        keyList = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                medicineList);

        listMedicine.setAdapter(adapter);

        ref = FirebaseDatabase.getInstance().getReference("Medicines");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                medicineList.clear();
                keyList.clear();

                for (DataSnapshot data : snapshot.getChildren()) {

                    String name = data.child("name").getValue(String.class);
                    String price = data.child("price").getValue(String.class);

                    medicineList.add(name + " - ₹" + price);
                    keyList.add(data.getKey());
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });

        listMedicine.setOnItemClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(deletemed.this)
                    .setTitle("Delete Medicine")
                    .setMessage("Are you sure you want to delete this medicine?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        ref.child(keyList.get(position)).removeValue();

                        Toast.makeText(deletemed.this,
                                "Medicine Deleted",
                                Toast.LENGTH_SHORT).show();

                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}