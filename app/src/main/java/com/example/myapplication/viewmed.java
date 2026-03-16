package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class viewmed extends AppCompatActivity {

    ListView listMedicine;
    ArrayList<String> medicineList;
    ArrayAdapter<String> adapter;

    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewmed);

        listMedicine = findViewById(R.id.listMedicine);

        medicineList = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                medicineList);

        listMedicine.setAdapter(adapter);

        // Root reference (सगळ्या categories साठी)
        ref = FirebaseDatabase.getInstance().getReference();

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                medicineList.clear();

                for (DataSnapshot category : snapshot.getChildren()) {   // Vitamin, BabyCare...

                    for (DataSnapshot product : category.getChildren()) {

                        String name = product.child("name").getValue(String.class);
                        String price = product.child("price").getValue(String.class);
                        String desc = product.child("description").getValue(String.class);

                        medicineList.add(name + " - ₹" + price + "\n" + desc);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}