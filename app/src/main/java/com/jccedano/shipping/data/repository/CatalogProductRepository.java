package com.jccedano.shipping.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.jccedano.shipping.data.api.ApiClient;
import com.jccedano.shipping.data.api.CatalogProductApi;
import com.jccedano.shipping.data.model.CatalogProductDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CatalogProductRepository {

    private final CatalogProductApi api;

    public CatalogProductRepository() {
        api = ApiClient.getClient().create(CatalogProductApi.class);
    }

    public LiveData<CatalogProductDto> createCatalogProduct(CatalogProductDto catalogProduct) {
        MutableLiveData<CatalogProductDto> data = new MutableLiveData<>();
        api.createCatalogProduct(catalogProduct).enqueue(new Callback<CatalogProductDto>() {
            @Override
            public void onResponse(@NonNull Call<CatalogProductDto> call, @NonNull Response<CatalogProductDto> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<CatalogProductDto> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<CatalogProductDto>> getAllCatalogProducts() {
        MutableLiveData<List<CatalogProductDto>> data = new MutableLiveData<>();
        api.getAllCatalogProducts().enqueue(new Callback<List<CatalogProductDto>>() {
            @Override
            public void onResponse(@NonNull Call<List<CatalogProductDto>> call, @NonNull Response<List<CatalogProductDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<CatalogProductDto>> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

}
