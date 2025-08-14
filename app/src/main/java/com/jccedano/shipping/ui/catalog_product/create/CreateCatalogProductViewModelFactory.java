package com.jccedano.shipping.ui.catalog_product.create;


import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.jccedano.shipping.data.repository.CatalogProductRepository;

public class CreateCatalogProductViewModelFactory implements ViewModelProvider.Factory {

    private final CatalogProductRepository repository;

    public CreateCatalogProductViewModelFactory(CatalogProductRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(CreateCatalogProductViewModel.class)) {
            return (T) new CreateCatalogProductViewModel(repository);
        }
        throw new IllegalArgumentException("ViewModel class desconocida");
    }
}
