package com.jccedano.shipping.ui.catalog_product.create;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.jccedano.shipping.data.model.CatalogProductDto;
import com.jccedano.shipping.data.repository.CatalogProductRepository;

public class CreateCatalogProductViewModel extends ViewModel {

    private final CatalogProductRepository repository;

    public CreateCatalogProductViewModel(CatalogProductRepository repository) {
        this.repository = repository;
    }

    public LiveData<CatalogProductDto> createCatalogProduct(String name, String description, String height, String length, String width) {
        MutableLiveData<CatalogProductDto> result = new MutableLiveData<>();
        try {
            Double h = Double.parseDouble(height);
            Double l = Double.parseDouble(length);
            Double w = Double.parseDouble(width);

            CatalogProductDto catalog = new CatalogProductDto(null, name, description, h, l, w);

            return repository.createCatalogProduct(catalog);
        } catch (NumberFormatException e) {
            result.setValue(null);
            return result;
        }
    }
}
