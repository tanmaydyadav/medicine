package com.example.myapplication;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class feedback extends AppCompatActivity {

    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        EditText ne1 = findViewById(R.id.ne1);
        EditText e2 = findViewById(R.id.e2);
        EditText mex = findViewById(R.id.mex);
        EditText fex = findViewById(R.id.fex);
        Button btn = findViewById(R.id.btn);
        Button vbbtn = findViewById(R.id.vbbtn);

        ref = FirebaseDatabase.getInstance().getReference().child("user_feedback");

        if (!checkPermssion(Manifest.permission.SEND_SMS)) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.SEND_SMS}, 1);
        }


        btn.setOnClickListener(v -> {

            String namee = ne1.getText().toString();
            String email = e2.getText().toString();
            String mno = mex.getText().toString();
            String feedbackText = fex.getText().toString();

            feedback_c obj = new feedback_c(namee, email, mno, feedbackText);
            ref.child(mno).setValue(obj);

            Toast.makeText(feedback.this,
                    "Report Successfully Submitted",
                    Toast.LENGTH_SHORT).show();


            if (checkPermssion(Manifest.permission.SEND_SMS)) {
                SmsManager smsManager = SmsManager.getDefault();
                smsManager.sendTextMessage(mno, null,
                        "Thank you from Medigo for your valuable feedback",
                        null, null);

                Toast.makeText(getApplicationContext(),
                        "Message Sent",
                        Toast.LENGTH_LONG).show();
            }


            Intent intent = new Intent(feedback.this, homepage.class);
            startActivity(intent);
        });


        vbbtn.setOnClickListener(v -> {
            Intent intent = new Intent(feedback.this, view_feedback.class);
            startActivity(intent);
        });
    }

    public boolean checkPermssion(String permission) {
        int check = ContextCompat.checkSelfPermission(this, permission);
        return (check == PackageManager.PERMISSION_GRANTED);
    }
}
