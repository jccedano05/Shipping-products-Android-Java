package com.jccedano.shipping.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.jccedano.shipping.data.api.ApiClient;
import com.jccedano.shipping.data.api.LocationApi;
import com.jccedano.shipping.data.api.LocationApi.ListResponse;
import com.jccedano.shipping.data.model.CountryDto;
import com.jccedano.shipping.data.model.StateDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LocationRepository {

    private final LocationApi api;

    public LocationRepository() {
        api = ApiClient.getClient().create(LocationApi.class);
    }

    public LiveData<List<CountryDto>> getCountries() {
        MutableLiveData<List<CountryDto>> data = new MutableLiveData<>();
        api.getCountries().enqueue(new Callback<ListResponse<CountryDto>>() {
            @Override
            public void onResponse(Call<ListResponse<CountryDto>> call, Response<ListResponse<CountryDto>> response) {
                if (response.isSuccessful()) data.setValue(response.body().getData());
                else data.setValue(null);
            }
            @Override
            public void onFailure(Call<ListResponse<CountryDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<StateDto>> getStates(String countryCode) {
        MutableLiveData<List<StateDto>> data = new MutableLiveData<>();
        api.getStates(countryCode).enqueue(new Callback<ListResponse<StateDto>>() {
            @Override
            public void onResponse(Call<ListResponse<StateDto>> call, Response<ListResponse<StateDto>> response) {
                if (response.isSuccessful()) data.setValue(response.body().getData());
                else data.setValue(null);
            }
            @Override
            public void onFailure(Call<ListResponse<StateDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
