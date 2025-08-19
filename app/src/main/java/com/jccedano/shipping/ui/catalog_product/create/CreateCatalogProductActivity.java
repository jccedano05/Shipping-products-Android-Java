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
import com.jccedano.shipping.R;
import com.jccedano.shipping.data.repository.CatalogProductRepository;
import com.jccedano.shipping.ui.common.A11yTextField;

public class CreateCatalogProductActivity extends AppCompatActivity {

    private CreateCatalogProductViewModel viewModel;
    private A11yTextField fieldName, fieldDescription, fieldHeight, fieldLength, fieldWidth;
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

        fieldName = findViewById(R.id.fieldName);
        fieldDescription = findViewById(R.id.fieldDescription);
        fieldHeight = findViewById(R.id.fieldHeight);
        fieldLength = findViewById(R.id.fieldLength);
        fieldWidth = findViewById(R.id.fieldWidth);
        btnSave = findViewById(R.id.btnSave);

        CatalogProductRepository repository = new CatalogProductRepository();
        CreateCatalogProductViewModelFactory factory = new CreateCatalogProductViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(CreateCatalogProductViewModel.class);

        btnSave.setOnClickListener(v -> {
            // Validaciones a nivel componente (required)
            boolean ok = fieldName.validate()
                    & fieldHeight.validate()
                    & fieldLength.validate()
                    & fieldWidth.validate();
            // Nota: un solo & para evaluar todos y mostrar todos los errores

            String name = fieldName.getText().toString().trim();
            String description = fieldDescription.getText().toString().trim();
            String height = fieldHeight.getText().toString().trim();
            String length = fieldLength.getText().toString().trim();
            String width = fieldWidth.getText().toString().trim();

            if (!ok || TextUtils.isEmpty(description)) {
                if (TextUtils.isEmpty(description)) {
                    fieldDescription.setError(getString(R.string.error_required));
                }
                Toast.makeText(this, "Por favor corrige los campos marcados", Toast.LENGTH_SHORT).show();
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
