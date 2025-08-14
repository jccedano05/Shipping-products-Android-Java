package com.jccedano.shipping.ui.product.create;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.jccedano.shipping.data.repository.ProductRepository;

public class CreateProductViewModelFactory implements ViewModelProvider.Factory {
    private final ProductRepository repository;

    public CreateProductViewModelFactory(ProductRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(CreateProductViewModel.class)) {
            return (T) new CreateProductViewModel(repository);
        }
        throw new IllegalArgumentException("ViewModel class desconocida");
    }
}
