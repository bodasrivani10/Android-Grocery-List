package com.visitor.grocery;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SummaryActivity extends AppCompatActivity {
    TextView tvOrderDate, tvBillDetails;
    Button btnBack;

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tvOrderDate = findViewById(R.id.tvOrderDate);
        tvBillDetails = findViewById(R.id.tvBillDetails);
        btnBack = findViewById(R.id.btnBack);

        String date = getIntent().getStringExtra("order_date");
        ArrayList<GroceryItem> selectedItems = (ArrayList<GroceryItem>) getIntent().getSerializableExtra("selected_items");

        tvOrderDate.setText("Date:" + date);

        StringBuilder bill = new StringBuilder();
        double grandTotal = 0;
        if (selectedItems != null) {
            for (GroceryItem item : selectedItems) {
                double itemTotal = item.getQuantity() * item.getPricePerKg();
                grandTotal += itemTotal;
                bill.append(String.format("%-15s x %.2f kg\n", item.getName(), item.getQuantity()));
                bill.append(String.format("   (₹%.2f/kg) = ₹%.2f\n\n", item.getPricePerKg(), itemTotal));

            }
        }
        bill.append("---------------------------\n");
        bill.append(String.format("GRAND TOTAL:    ₹%.2f", grandTotal));

        tvBillDetails.setText(bill.toString());
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
