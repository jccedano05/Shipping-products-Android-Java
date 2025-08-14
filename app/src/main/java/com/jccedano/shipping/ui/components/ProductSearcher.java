package com.jccedano.shipping.ui.components;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import com.jccedano.shipping.R;

public class ProductSearcher {

    public interface OnSearchListener {
        void onSearch(String searchType, String query);
    }

    private final Spinner spinnerSearchType;
    private final EditText etSearchQuery;

    public ProductSearcher(Context context, View parent, OnSearchListener listener) {
        spinnerSearchType = parent.findViewById(R.id.spinnerSearchType);
        etSearchQuery = parent.findViewById(R.id.etSearchQuery);

        // Opciones como en tu RN
        String[] items = {"Nombre Catálogo", "Nombre Producto"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSearchType.setAdapter(adapter);

        // Escuchar cambios en el texto
        etSearchQuery.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                listener.onSearch(getSelectedSearchType(), s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Escuchar cambios en el spinner
        spinnerSearchType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                listener.onSearch(getSelectedSearchType(), etSearchQuery.getText().toString());
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private String getSelectedSearchType() {
        int position = spinnerSearchType.getSelectedItemPosition();
        if (position == 0) {
            return "catalog";
        } else {
            return "product";
        }
    }
}
