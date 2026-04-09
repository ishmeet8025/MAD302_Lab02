package com.example.mad302_lab02;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * Main screen showing list of products
 */
public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // Initialize product list
        products = new ArrayList<>();

        products.add(new Product("Phone", 20000, "Smartphone with 6GB RAM"));
        products.add(new Product("Laptop", 80000, "Gaming laptop"));
        products.add(new Product("TV", 50000, "50 inch Smart TV"));
        products.add(new Product("Fridge", 40000, "Double door fridge"));
        products.add(new Product("Microwave", 15000, "Kitchen microwave"));
        products.add(new Product("Headphones", 3000, "Wireless headphones"));

        // Adapter with click handling
        ProductAdapter adapter = new ProductAdapter(products, product -> {

            // Navigate to DetailActivity
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("name", product.name);
            intent.putExtra("price", product.price);
            intent.putExtra("description", product.description);

            startActivity(intent);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}