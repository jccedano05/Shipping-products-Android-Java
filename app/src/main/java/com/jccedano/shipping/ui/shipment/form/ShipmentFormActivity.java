package com.jccedano.shipping.ui.shipment.form;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.jccedano.shipping.R;
import com.jccedano.shipping.ui.components.StepIndicator;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ShipmentFormActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private StepIndicator stepIndicator;
    private ShipmentFormPagerAdapter adapter;
    private Button btnNext, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shipment_form);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewPager = findViewById(R.id.viewPager);
        stepIndicator = findViewById(R.id.stepIndicator);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);

        adapter = new ShipmentFormPagerAdapter(this);
        viewPager.setAdapter(adapter);
        viewPager.setUserInputEnabled(false);

        setupStepIndicator();
        setupButtons();
    }

    private void setupStepIndicator() {
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                stepIndicator.updateStep(position);
                updateButtonLabels(position);
            }
        });
    }

    private void setupButtons() {
        btnNext.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();

            // Validación antes de avanzar
            if (current == 0 && !((OriginFragment) adapter.getFragment(0)).isValid()) {
                Toast.makeText(this, "Completa todos los campos del origen", Toast.LENGTH_SHORT).show();
                return;
            }

            if (current == 1 && !((DestinationFragment) adapter.getFragment(1)).isValid()) {
                Toast.makeText(this, "Completa todos los campos del destino", Toast.LENGTH_SHORT).show();
                return;
            }

            if (current == adapter.getItemCount() - 1) {
                if (!((PackageFragment) adapter.getFragment(2)).isValid()) {
                    Toast.makeText(this, "Completa todos los campos del paquete", Toast.LENGTH_SHORT).show();
                    return;
                }
                submitShipment();
            } else {
                viewPager.setCurrentItem(current + 1);
            }
        });

        btnBack.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current > 0) viewPager.setCurrentItem(current - 1);
            else finish();
        });
    }

    private void updateButtonLabels(int position) {
        btnBack.setText(position == 0 ? "Cancelar" : "Atrás");
        btnNext.setText(position == adapter.getItemCount() - 1 ? "Cotizar" : "Siguiente");
    }

    private void submitShipment() {
//        OriginFragment origin = (OriginFragment) adapter.getFragment(0);
//        DestinationFragment destination = (DestinationFragment) adapter.getFragment(1);
//        PackageFragment pkg = (PackageFragment) adapter.getFragment(2);
//
//        Map<String, Object> payload = new HashMap<>();
//        payload.put("origin", origin.getOriginData());
//        payload.put("destination", destination.getDestinationData());
//        payload.put("packages", Collections.singletonList(pkg.getPackageData()));
//
//        AyniApi.submitShipment(payload).enqueue(new Callback<Map<String, Object>>() {
//            @Override
//            public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
//                if (response.isSuccessful()) {
//                    Toast.makeText(ShipmentFormActivity.this, "Cotización enviada", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(ShipmentFormActivity.this, "Error al enviar la cotización", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<Map<String, Object>> call, Throwable t) {
//                Toast.makeText(ShipmentFormActivity.this, "Fallo de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
    }
}
