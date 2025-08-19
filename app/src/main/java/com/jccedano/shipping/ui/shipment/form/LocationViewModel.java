package com.jccedano.shipping.ui.shipment.form;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.jccedano.shipping.data.model.CountryDto;
import com.jccedano.shipping.data.model.StateDto;
import com.jccedano.shipping.data.repository.LocationRepository;

import java.util.List;

public class LocationViewModel extends ViewModel {

    private final LocationRepository repository;

    public LocationViewModel() {
        repository = new LocationRepository();
    }

    public LiveData<List<CountryDto>> getCountries() { return repository.getCountries(); }

    public LiveData<List<StateDto>> getStates(String countryCode) { return repository.getStates(countryCode); }
}
