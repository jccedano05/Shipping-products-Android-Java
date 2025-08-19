package com.jccedano.shipping.ui.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.textfield.TextInputLayout;
import com.jccedano.shipping.R;

import java.util.List;

/**
 * Componente reusable para selects tipo dropdown (país, estado, etc.)
 */
public class A11ySelectField extends ConstraintLayout {

    private TextInputLayout til;
    private AutoCompleteTextView actv;

    private OnItemClickListener listener; // Listener externo para el item click

    public A11ySelectField(Context context) {
        this(context, null);
    }

    public A11ySelectField(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public A11ySelectField(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    /** Inicializa el layout y atributos custom */
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_a11y_select_field, this, true);

        til = findViewById(R.id.til);
        actv = findViewById(R.id.actv);

        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.A11yTextField, 0, 0);

            // Hint / Label
            String label = a.getString(R.styleable.A11yTextField_customFieldLabel);
            til.setHint(label);

            // Helper Text
            String helperText = a.getString(R.styleable.A11yTextField_customHelperText);
            til.setHelperText(helperText);

            a.recycle();
        }

        // Listener interno que dispara el listener externo
        actv.setOnItemClickListener((parent, view, position, id) -> {
            if (listener != null) {
                listener.onItemClick(position);
            }
        });

        // Mostrar dropdown al hacer clic
        actv.setOnClickListener(v -> showDropDown());
    }

    /** Configura la lista de items del dropdown */
    public void setItems(List<String> items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, items);
        actv.setAdapter(adapter);
    }

    /** Retorna el valor seleccionado */
    public String getSelectedItem() {
        return actv.getText() != null ? actv.getText().toString() : null;
    }

    /** Selecciona un valor programáticamente */
    public void setSelectedItem(String value) {
        actv.setText(value, false);
    }

    /** Muestra el dropdown */
    public void showDropDown() {
        actv.showDropDown();
    }

    /** Valida si el campo es requerido */
    public boolean validateRequired() {
        if (getSelectedItem() == null || getSelectedItem().isEmpty()) {
            til.setError("Este campo es requerido");
            return false;
        } else {
            til.setError(null);
            return true;
        }
    }

    /** INTERFAZ para listener de item click */
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    /** Permite que el fragment registre su listener */
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}
