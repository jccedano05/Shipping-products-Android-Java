package com.jccedano.shipping.ui.shipment.form;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.jccedano.shipping.R;
import com.jccedano.shipping.data.model.CountryDto;
import com.jccedano.shipping.data.model.StateDto;
import com.jccedano.shipping.ui.common.A11ySelectField;
import com.jccedano.shipping.ui.common.A11yTextField;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DestinationFragment extends Fragment {

    private A11yTextField fieldName, fieldCompany, fieldEmail, fieldPhone,
            fieldStreet, fieldNumber, fieldDistrict, fieldCity,
            fieldPostalCode, fieldReference;

    private A11ySelectField selectState, selectCountry;
    private LocationViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_destination, container, false);

        fieldName = view.findViewById(R.id.fieldName);
        fieldCompany = view.findViewById(R.id.fieldCompany);
        fieldEmail = view.findViewById(R.id.fieldEmail);
        fieldPhone = view.findViewById(R.id.fieldPhone);
        fieldStreet = view.findViewById(R.id.fieldStreet);
        fieldNumber = view.findViewById(R.id.fieldNumber);
        fieldDistrict = view.findViewById(R.id.fieldDistrict);
        fieldCity = view.findViewById(R.id.fieldCity);
        fieldPostalCode = view.findViewById(R.id.fieldPostalCode);
        fieldReference = view.findViewById(R.id.fieldReference);

        selectState = view.findViewById(R.id.selectState);
        selectCountry = view.findViewById(R.id.selectCountry);

        viewModel = new ViewModelProvider(this).get(LocationViewModel.class);

        setupCountrySelect();
        return view;
    }

    private void setupCountrySelect() {
        selectCountry.setOnClickListener(v -> selectCountry.showDropDown());

        viewModel.getCountries().observe(getViewLifecycleOwner(), countries -> {
            if (countries == null) return;
            List<String> countryNames = new ArrayList<>();
            countryNames.add("Selecciona un país");
            for (CountryDto c : countries) countryNames.add(c.getName());
            selectCountry.setItems(countryNames);

            selectCountry.setOnItemClickListener(position -> {
                if (position == 0) {
                    setupStateSelectEmpty();
                } else {
                    String selectedCountryCode = countries.get(position - 1).getCode();
                    setupStatesFromApi(selectedCountryCode);
                }
            });
        });
    }

    private void setupStatesFromApi(String countryCode) {
        selectState.setOnClickListener(v -> selectState.showDropDown());
        viewModel.getStates(countryCode).observe(getViewLifecycleOwner(), states -> {
            if (states == null) return;
            List<String> stateNames = new ArrayList<>();
            stateNames.add("Selecciona un estado");
            for (StateDto s : states) stateNames.add(s.getName());
            selectState.setItems(stateNames);
        });
    }

    private void setupStateSelectEmpty() {
        List<String> empty = new ArrayList<>();
        empty.add("Selecciona un estado");
        selectState.setItems(empty);
    }

    public boolean isValid() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            return !fieldName.getText().isEmpty()
                    && !fieldEmail.getText().isEmpty()
                    && !fieldPhone.getText().isEmpty()
                    && !fieldStreet.getText().isEmpty()
                    && !fieldNumber.getText().isEmpty()
                    && !fieldDistrict.getText().isEmpty()
                    && !fieldCity.getText().isEmpty()
                    && !fieldPostalCode.getText().isEmpty()
                    && selectState.getSelectedItem() != null
                    && selectCountry.getSelectedItem() != null;
        }
        return false;
    }

    public Map<String, Object> getDestinationData() {
        Map<String, Object> dest = new HashMap<>();
        dest.put("name", fieldName.getText());
        dest.put("company", fieldCompany.getText());
        dest.put("email", fieldEmail.getText());
        dest.put("phone", fieldPhone.getText());
        dest.put("street", fieldStreet.getText());
        dest.put("number", fieldNumber.getText());
        dest.put("district", fieldDistrict.getText());
        dest.put("city", fieldCity.getText());
        dest.put("state", selectState.getSelectedItem());
        dest.put("country", selectCountry.getSelectedItem());
        dest.put("postalCode", fieldPostalCode.getText());
        dest.put("reference", fieldReference.getText());

        Map<String, String> coordinates = new HashMap<>();
        coordinates.put("latitude", "39.512132");
        coordinates.put("longitude", "-119.906585");
        dest.put("coordinates", coordinates);

        return dest;
    }
}
