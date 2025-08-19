package com.jccedano.shipping.data.repository;


import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import com.jccedano.shipping.data.api.ApiClient;
import com.jccedano.shipping.data.api.ProductApi;
import com.jccedano.shipping.data.model.ProductDto;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductRepository {

    private final ProductApi productApi;

    public ProductRepository() {
        productApi = ApiClient.getClient().create(ProductApi.class);
    }

    public LiveData<ProductDto> createProduct(ProductDto product) {
        MutableLiveData<ProductDto> data = new MutableLiveData<>();

        productApi.createProduct(product).enqueue(new Callback<ProductDto>() {
            @Override
            public void onResponse(@NonNull Call<ProductDto> call, @NonNull Response<ProductDto> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null); // Manejar error,TODO FIRE ALERT
                }
            }

            @Override
            public void onFailure(Call<ProductDto> call, Throwable t) {
                data.setValue(null);
            }
        });

        return data;
    }
}
