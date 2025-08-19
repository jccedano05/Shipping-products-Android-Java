package com.jccedano.shipping.ui.product.create;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.jccedano.shipping.R;
import com.jccedano.shipping.data.repository.ProductRepository;
import com.jccedano.shipping.ui.common.A11yTextField;

public class CreateProductActivity extends AppCompatActivity {

    private CreateProductViewModel viewModel;
    private A11yTextField fieldName, fieldCost, fieldDescription, fieldCatalogId;
    private MaterialButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_product);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.create_product), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fieldName = findViewById(R.id.fieldName);
        fieldCost = findViewById(R.id.fieldCost);
        fieldDescription = findViewById(R.id.fieldDescription);
        fieldCatalogId = findViewById(R.id.fieldCatalogId);
        btnSave = findViewById(R.id.btnSave);

        ProductRepository repository = new ProductRepository();
        CreateProductViewModelFactory factory = new CreateProductViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(CreateProductViewModel.class);

        btnSave.setOnClickListener(v -> {
            boolean ok = fieldName.validate()
                    & fieldCost.validate()
                    & fieldDescription.validate()
                    & fieldCatalogId.validate();

            String name = fieldName.getText().toString().trim();
            String cost = fieldCost.getText().toString().trim();
            String description = fieldDescription.getText().toString().trim();
            String catalogId = fieldCatalogId.getText().toString().trim();

            if (!ok) {
                Toast.makeText(this, "Por favor corrige los campos marcados", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                viewModel.createProduct(name, cost, description, catalogId)
                        .observe(this, product -> {
                            if (product != null && product.getId() != null) {
                                Toast.makeText(this, "Producto creado con éxito", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(this, "Error al crear producto", Toast.LENGTH_SHORT).show();
                            }
                        });
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Costo o ID de catálogo inválido", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
