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

public class myorder extends AppCompatActivity {

    ListView listView;
    ArrayList<String> list;
    ArrayAdapter<String> adapter;
    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_myorder);

        listView = findViewById(R.id.listOrders);

        list = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                list
        );

        listView.setAdapter(adapter);

        ref = FirebaseDatabase.getInstance().getReference("MyOrders");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                list.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {

                    String medicine = ds.child("medicine").getValue(String.class);
                    String total = ds.child("total").getValue(String.class);
                    String address = ds.child("address").getValue(String.class);
                    String date = ds.child("date").getValue(String.class);
                    String status = ds.child("status").getValue(String.class);

                    if (medicine == null) medicine = "";
                    if (total == null) total = "";
                    if (address == null) address = "";
                    if (date == null) date = "";
                    if (status == null) status = "Shipped delivery By 13 March";

                    list.add(
                            "Medicine: " + medicine +
                                    "\nTotal: ₹" + total +
                                    "\nAddress: " + address +
                                    "\nDate: " + date +
                                    "\nStatus: " + status
                    );
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}