package com.jccedano.shipping.ui.catalog_product.create;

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
import com.jccedano.shipping.data.repository.CatalogProductRepository;

public class CreateCatalogProductActivity extends AppCompatActivity {

    private CreateCatalogProductViewModel viewModel;
    private TextInputEditText etName, etDescription, etHeight, etLength, etWidth;
    private MaterialButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_catalog_product);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.create_catalog_product), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etName = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);
        etHeight = findViewById(R.id.etHeight);
        etLength = findViewById(R.id.etLength);
        etWidth = findViewById(R.id.etWidth);
        btnSave = findViewById(R.id.btnSave);

        CatalogProductRepository repository = new CatalogProductRepository();
        CreateCatalogProductViewModelFactory factory = new CreateCatalogProductViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(CreateCatalogProductViewModel.class);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String height = etHeight.getText().toString().trim();
            String length = etLength.getText().toString().trim();
            String width = etWidth.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(description) || TextUtils.isEmpty(height)
                    || TextUtils.isEmpty(length) || TextUtils.isEmpty(width)) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                viewModel.createCatalogProduct(name, description, height, length, width)
                        .observe(this, catalog -> {
                            if (catalog != null && catalog.getId() != null) {
                                Toast.makeText(this, "Catálogo creado con éxito", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(this, "Error al crear catálogo", Toast.LENGTH_SHORT).show();
                            }
                        });
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Altura, Largo o Ancho inválido", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
