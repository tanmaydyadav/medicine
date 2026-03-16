package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class cart extends AppCompatActivity {

    ListView listView;
    TextView txtTotal;
    ArrayList<String> list;
    ArrayAdapter<String> adapter;
    DatabaseReference cartRef;
    Button orderBtn;

    int totalPrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        listView = findViewById(R.id.cart_list);
        txtTotal = findViewById(R.id.txtTotal);
        orderBtn = findViewById(R.id.btn_order);

        list = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                list
        );

        listView.setAdapter(adapter);

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        cartRef = FirebaseDatabase.getInstance()
                .getReference("Cart")
                .child(uid);

        // Fetch cart items
        cartRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                list.clear();
                totalPrice = 0;

                for (DataSnapshot ds : snapshot.getChildren()) {

                    String item = ds.getValue(String.class);

                    if (item != null) {

                        list.add(item);

                        try {
                            String priceStr = item.replaceAll("[^0-9]", "");
                            totalPrice += Integer.parseInt(priceStr);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                txtTotal.setText("Total: ₹" + totalPrice);

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(com.google.firebase.database.DatabaseError error) {
            }
        });

        // Go to payment screen only
        orderBtn.setOnClickListener(v -> {

            Intent intent = new Intent(cart.this, payment.class);
            intent.putExtra("total", totalPrice);
            startActivity(intent);

        });
    }
}