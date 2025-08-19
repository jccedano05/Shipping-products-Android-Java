package com.jccedano.shipping.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.jccedano.shipping.data.api.ApiClient;
import com.jccedano.shipping.data.api.CarrierApi;
import com.jccedano.shipping.data.model.CarrierDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CarrierRepository {

    private final CarrierApi api;
    private static final String TOKEN = "Bearer 8af188fb1b693a0f30ca40a2634208be6753d79e36e48bf5351cce83c324e9c0";

    public CarrierRepository() {
        api = ApiClient.getClient().create(CarrierApi.class);
    }

    public LiveData<List<CarrierDto>> getCarriers(String countryCode, int international) {
        MutableLiveData<List<CarrierDto>> data = new MutableLiveData<>();
        api.getCarriers(TOKEN, countryCode, international)
                .enqueue(new Callback<CarrierApi.ListResponse<CarrierDto>>() {
                    @Override
                    public void onResponse(@NonNull Call<CarrierApi.ListResponse<CarrierDto>> call,
                                           @NonNull Response<CarrierApi.ListResponse<CarrierDto>> response) {
                        if (response.isSuccessful()) data.setValue(response.body().getData());
                        else data.setValue(null);
                    }

                    @Override
                    public void onFailure(@NonNull Call<CarrierApi.ListResponse<CarrierDto>> call, @NonNull Throwable t) {
                        data.setValue(null);
                    }
                });
        return data;
    }
}
