package com.jccedano.shipping.ui.product;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.jccedano.shipping.R;
import com.jccedano.shipping.data.model.CatalogProductDto;
import com.jccedano.shipping.data.model.ProductDto;
import com.jccedano.shipping.data.repository.CatalogProductRepository;
import com.jccedano.shipping.ui.catalog_product.create.CreateCatalogProductActivity;
import com.jccedano.shipping.ui.components.ProductSearcher;
import com.jccedano.shipping.ui.product.adapter.CatalogItemAdapter;
import com.jccedano.shipping.ui.product.create.CreateProductActivity;

import java.util.ArrayList;
import java.util.List;

import androidx.lifecycle.Observer;

public class ProductsActivity extends AppCompatActivity {

    private List<CatalogProductDto> catalogs = new ArrayList<>();
    private List<CatalogProductDto> filteredCatalogs = new ArrayList<>();
    private CatalogItemAdapter catalogAdapter;

    private CatalogProductRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        RecyclerView rvCatalogs = findViewById(R.id.rvCatalogs);
        rvCatalogs.setLayoutManager(new LinearLayoutManager(this));

        catalogAdapter = new CatalogItemAdapter(filteredCatalogs);
        rvCatalogs.setAdapter(catalogAdapter);

        // Inicializar repositorio
        repository = new CatalogProductRepository();

        // ========================
        // Inicializar buscador
        // ========================
        LinearLayout searchContainer = findViewById(R.id.searchContainer);
        getLayoutInflater().inflate(R.layout.searcher_view, searchContainer, true);

        ProductSearcher searcher = new ProductSearcher(this, searchContainer, (searchType, query) -> {
            filterCatalogs(searchType, query);
        });

        // ========================
        // Botón flotante para crear
        // ========================
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(view -> {
            PopupMenu popup = new PopupMenu(this, view);
            popup.getMenu().add("Crear Catálogo");
            popup.getMenu().add("Crear Producto");

            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Crear Catálogo")) {
                    startActivity(new Intent(this, CreateCatalogProductActivity.class));
                } else if (item.getTitle().equals("Crear Producto")) {
                    startActivity(new Intent(this, CreateProductActivity.class));
                }
                return true;
            });

            popup.show();
        });

        // ========================
        // Cargar catálogos desde backend
        // ========================
        loadCatalogsFromBackend();
    }

    private void loadCatalogsFromBackend() {
        repository.getAllCatalogProducts().observe(this, new Observer<List<CatalogProductDto>>() {
            @Override
            public void onChanged(List<CatalogProductDto> catalogProducts) {
                if (catalogProducts != null) {
                    catalogs.clear();
                    catalogs.addAll(catalogProducts);

                    // Inicializar lista filtrada
                    filteredCatalogs.clear();
                    filteredCatalogs.addAll(catalogs);

                    catalogAdapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(ProductsActivity.this, "Error al cargar catálogos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void filterCatalogs(String searchType, String query) {
        filteredCatalogs.clear();
        if (query.isEmpty()) {
            filteredCatalogs.addAll(catalogs);
        } else {
            for (CatalogProductDto catalog : catalogs) {
                if (searchType.equals("catalog") &&
                        catalog.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredCatalogs.add(catalog);
                } else if (searchType.equals("product")) {
                    if (catalog.getProducts() != null) {
                        for (ProductDto product : catalog.getProducts()) {
                            if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                                filteredCatalogs.add(catalog);
                                break;
                            }
                        }
                    }
                }
            }
        }
        catalogAdapter.notifyDataSetChanged();
    }
}
