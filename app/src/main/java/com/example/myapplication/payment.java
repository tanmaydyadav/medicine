package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class payment extends AppCompatActivity {

    CheckBox cbStripe, cbStripe1, cbStripe2;
    Button btnPay;

    DatabaseReference cartRef, orderRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        cbStripe = findViewById(R.id.cbStripe);
        cbStripe1 = findViewById(R.id.cbStripe1);
        cbStripe2 = findViewById(R.id.cbStripe2);
        btnPay = findViewById(R.id.btnPay);

        // Get current user id
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        // User specific Firebase paths
        cartRef = FirebaseDatabase.getInstance()
                .getReference("Cart")
                .child(uid);

        orderRef = FirebaseDatabase.getInstance()
                .getReference("MyOrders")
                .child(uid);

        btnPay.setOnClickListener(v -> {

            if (cbStripe.isChecked() || cbStripe1.isChecked() || cbStripe2.isChecked()) {

                // Copy cart items to orders
                cartRef.addListenerForSingleValueEvent(new ValueEventListener() {

                    @Override
                    public void onDataChange(DataSnapshot snapshot) {

                        for (DataSnapshot ds : snapshot.getChildren()) {

                            String item = ds.getValue(String.class);

                            if (item != null) {
                                orderRef.push().setValue(item);
                            }
                        }

                        // Clear cart
                        cartRef.removeValue();

                        Toast.makeText(payment.this,
                                "Payment Successful",
                                Toast.LENGTH_SHORT).show();

                        // Go to success screen
                        Intent intent = new Intent(payment.this, success_msg.class);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                    }
                });

            } else {

                Toast.makeText(payment.this,
                        "Select a payment method",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}