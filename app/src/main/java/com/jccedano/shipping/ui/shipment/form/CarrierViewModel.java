package com.jccedano.shipping.ui.shipment.form;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.jccedano.shipping.data.model.CarrierDto;
import com.jccedano.shipping.data.repository.CarrierRepository;

import java.util.List;

public class CarrierViewModel extends ViewModel {

    private final CarrierRepository repository;

    public CarrierViewModel() {
        repository = new CarrierRepository();
    }

    public LiveData<List<CarrierDto>> getCarriers(String countryCode, int international) {
        return repository.getCarriers(countryCode, international);
    }
}
