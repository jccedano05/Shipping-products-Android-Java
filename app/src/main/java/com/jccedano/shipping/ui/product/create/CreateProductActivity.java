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
import com.google.android.material.textfield.TextInputEditText;
import com.jccedano.shipping.R;
import com.jccedano.shipping.data.repository.ProductRepository;

public class CreateProductActivity extends AppCompatActivity {

    private CreateProductViewModel viewModel;
    private TextInputEditText etName, etCost, etDescription, etCatalogId;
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

        etName = findViewById(R.id.etName);
        etCost = findViewById(R.id.etCost);
        etDescription = findViewById(R.id.etDescription);
        etCatalogId = findViewById(R.id.etCatalogId);
        btnSave = findViewById(R.id.btnSave);
        // Configura ViewModel con factory
        ProductRepository repository = new ProductRepository();
        CreateProductViewModelFactory factory = new CreateProductViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(CreateProductViewModel.class);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String cost = etCost.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String catalogId = etCatalogId.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(cost) || TextUtils.isEmpty(description) || TextUtils.isEmpty(catalogId)) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                // Llamada al ViewModel → Repository → API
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
