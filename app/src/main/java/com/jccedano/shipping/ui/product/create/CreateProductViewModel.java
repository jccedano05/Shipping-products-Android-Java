package com.jccedano.shipping.ui.product.create;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.jccedano.shipping.data.model.ProductDto;
import com.jccedano.shipping.data.repository.ProductRepository;

public class CreateProductViewModel extends ViewModel {

    private final ProductRepository repository;

    // Constructor que recibe el repository
    public CreateProductViewModel(ProductRepository repository) {
        this.repository = repository;
    }

    public LiveData<ProductDto> createProduct(String name, String cost, String description, String catalogId) {
        MutableLiveData<ProductDto> result = new MutableLiveData<>();

        try {
            Double costValue = Double.parseDouble(cost);
            Long catalogValue = Long.parseLong(catalogId);
            ProductDto product = new ProductDto(name, costValue, description, catalogValue);
            return repository.createProduct(product);
        } catch (NumberFormatException e) {
            result.setValue(null);  // Maneja el error de conversión
            return result;
        }
    }
}
