package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class view_feedback extends AppCompatActivity {

    ListView feedbackList;
    DatabaseReference databaseReference;
    ArrayList<String> feedbackArrayList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_feedback);

        feedbackList = findViewById(R.id.feedback_list);

        feedbackArrayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                feedbackArrayList);

        feedbackList.setAdapter(adapter);

        // 🔹 Firebase reference
        databaseReference =
                FirebaseDatabase.getInstance().getReference("user_feedback");

        // 🔹 Read data
        databaseReference.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                feedbackArrayList.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {

                    feedback_c fb = ds.getValue(feedback_c.class);

                    if (fb != null) {

                        String data =
                                "Name: " + fb.getUser_namee() +
                                        "\nEmail: " + fb.getYour_email() +
                                        "\nMobile: " + fb.getYour_mno() +
                                        "\nFeedback: " + fb.getYour_feedback();

                        feedbackArrayList.add(data);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}