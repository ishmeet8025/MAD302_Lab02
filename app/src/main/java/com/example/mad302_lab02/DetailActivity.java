package com.example.mad302_lab02;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Displays full product details
 */
public class DetailActivity extends AppCompatActivity {

    TextView tvName, tvPrice, tvDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvName = findViewById(R.id.tvName);
        tvPrice = findViewById(R.id.tvPrice);
        tvDescription = findViewById(R.id.tvDescription);

        // Receive data
        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        double price = intent.getDoubleExtra("price", 0);
        String description = intent.getStringExtra("description");

        // Null safety
        if (name == null) name = "No Name";
        if (description == null) description = "No Description";

        // Display data
        tvName.setText(name);
        tvPrice.setText("$ " + price);
        tvDescription.setText(description);
    }
}