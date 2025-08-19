package com.jccedano.shipping;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.jccedano.shipping.R;
import com.jccedano.shipping.ui.catalog_product.create.CreateCatalogProductActivity;
import com.jccedano.shipping.ui.product.ProductsActivity;
import com.jccedano.shipping.ui.product.create.CreateProductActivity;
import com.jccedano.shipping.ui.shipment.form.ShipmentFormActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton btnCreateProduct = findViewById(R.id.btnCreateProduct);
        MaterialButton btnProducts = findViewById(R.id.btnProducts);
//        MaterialButton btnCreateCatalog = findViewById(R.id.btnCreateCatalog);

        btnProducts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProductsActivity.class);
            startActivity(intent);
        });

        btnCreateProduct.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ShipmentFormActivity.class);
            startActivity(intent);
        });

//        btnCreateCatalog.setOnClickListener(v -> {
//            Intent intent = new Intent(MainActivity.this, CreateCatalogProductActivity.class);
//            startActivity(intent);
//        });



    }
}
