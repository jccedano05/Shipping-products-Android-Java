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
import com.jccedano.shipping.data.model.CarrierDto;
import com.jccedano.shipping.ui.common.A11ySelectField;
import com.jccedano.shipping.ui.common.A11yTextField;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PackageFragment extends Fragment {

    private A11yTextField fieldContent, fieldAmount, fieldWeight, fieldType;
    private A11ySelectField selectCarrier, selectCurrency;
    private CarrierViewModel carrierViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_package, container, false);

        fieldContent = view.findViewById(R.id.fieldContent);
        fieldAmount = view.findViewById(R.id.fieldAmount);
        fieldWeight = view.findViewById(R.id.fieldWeight);
        fieldType = view.findViewById(R.id.fieldType);

        selectCarrier = view.findViewById(R.id.selectCarrier);
        selectCurrency = view.findViewById(R.id.selectCurrency);

        carrierViewModel = new ViewModelProvider(this).get(CarrierViewModel.class);

        setupCarrierSelect("MX", "MX"); // ejemplo
        setupCurrencySelect("MX");

        return view;
    }

    private void setupCarrierSelect(String originCountryCode, String destinationCountryCode) {
        selectCarrier.setOnClickListener(v -> selectCarrier.showDropDown());

        int international = originCountryCode.equals(destinationCountryCode) ? 0 : 1;

        carrierViewModel.getCarriers(originCountryCode, international)
                .observe(getViewLifecycleOwner(), carriers -> {
                    if (carriers == null || carriers.isEmpty()) {
                        carriers = getDefaultCarriers(international);
                    }

                    List<String> carrierNames = new ArrayList<>();
                    carrierNames.add("Selecciona paquetería");
                    for (CarrierDto c : carriers) {
                        carrierNames.add(c.getName());
                    }

                    selectCarrier.setItems(carrierNames);
                    List<CarrierDto> finalCarriers = carriers;
                    selectCarrier.setOnItemClickListener(position -> {
                        if (position > 0) {
                            CarrierDto selectedCarrier = finalCarriers.get(position - 1);
                        }
                    });
                });
    }

    private List<CarrierDto> getDefaultCarriers(int international) {
        List<CarrierDto> defaults = new ArrayList<>();
        if (international == 0) {
            CarrierDto estafeta = new CarrierDto(); estafeta.setId(1); estafeta.setName("Estafeta");
            CarrierDto dhl = new CarrierDto(); dhl.setId(2); dhl.setName("DHL");
            defaults.add(estafeta); defaults.add(dhl);
        } else {
            CarrierDto ups = new CarrierDto(); ups.setId(3); ups.setName("UPS");
            defaults.add(ups);
        }
        return defaults;
    }

    private void setupCurrencySelect(String originCountryCode) {
        List<String> currencies = new ArrayList<>();
        currencies.add("USD");
        switch (originCountryCode) {
            case "MX": currencies.add(0, "MXN"); break;
            case "US": currencies.add(0, "USD"); break;
            case "CA": currencies.add(0, "CAD"); break;
            case "CO": currencies.add(0, "COP"); break;
            case "GT": currencies.add(0, "GTQ"); break;
            case "CL": currencies.add(0, "CLP"); break;
        }
        selectCurrency.setItems(currencies);
        selectCurrency.setOnItemClickListener(position -> {});
    }

    public boolean isValid() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            return !fieldContent.getText().isEmpty()
                    && !fieldAmount.getText().isEmpty()
                    && !fieldWeight.getText().isEmpty()
                    && !fieldType.getText().isEmpty()
                    && selectCarrier.getSelectedItem() != null
                    && selectCurrency.getSelectedItem() != null;
        }
        return false;
    }

    public Map<String, Object> getPackageData() {
        Map<String, Object> pkg = new HashMap<>();
        pkg.put("content", fieldContent.getText());
        pkg.put("amount", Integer.parseInt((String) fieldAmount.getText()));
        pkg.put("type", fieldType.getText());
        pkg.put("weight", Double.parseDouble((String) fieldWeight.getText()));
        pkg.put("insurance", 0);
        pkg.put("declaredValue", 0);
        pkg.put("weightUnit", "LB");
        pkg.put("lengthUnit", "IN");

        Map<String, Object> dimensions = new HashMap<>();
        dimensions.put("length", 11);
        dimensions.put("width", 15);
        dimensions.put("height", 20);
        pkg.put("dimensions", dimensions);

        Map<String, Object> shipment = new HashMap<>();
        shipment.put("carrier", selectCarrier.getSelectedItem());
        shipment.put("type", 1);
        pkg.put("shipment", shipment);

        Map<String, Object> settings = new HashMap<>();
        settings.put("currency", selectCurrency.getSelectedItem());
        pkg.put("settings", settings);

        return pkg;
    }
}
