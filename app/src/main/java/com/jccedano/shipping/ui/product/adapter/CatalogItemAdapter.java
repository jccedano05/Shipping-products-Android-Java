package com.jccedano.shipping.ui.product.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;

import com.jccedano.shipping.R;
import com.jccedano.shipping.data.model.CatalogProductDto;

import java.util.List;

public class CatalogItemAdapter extends RecyclerView.Adapter<CatalogItemAdapter.CatalogViewHolder> {

    private final List<CatalogProductDto> catalogs;
    private int expandedPosition = -1; // Ninguno abierto

    public CatalogItemAdapter(List<CatalogProductDto> catalogs) {
        this.catalogs = catalogs;
    }

    public static class CatalogViewHolder extends RecyclerView.ViewHolder {
        TextView tvCatalogName;
        TextView tvCatalogDescription;
        RecyclerView rvProducts;
        View root;

        public CatalogViewHolder(@NonNull View itemView) {
            super(itemView);
            root = itemView;
            tvCatalogName = itemView.findViewById(R.id.tvCatalogName);
            tvCatalogDescription = itemView.findViewById(R.id.tvCatalogDescription);
            rvProducts = itemView.findViewById(R.id.rvProducts);
        }
    }

    @NonNull
    @Override
    public CatalogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.catalog_product_item, parent, false);
        return new CatalogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CatalogViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CatalogProductDto catalog = catalogs.get(position);
        holder.tvCatalogName.setText(catalog.getName());
        holder.tvCatalogDescription.setText(catalog.getDescription());

        // Configurar RecyclerView de productos solo si hay productos
        holder.rvProducts.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext()));
        ProductItemAdapter productAdapter = new ProductItemAdapter(catalog.getProducts());
        holder.rvProducts.setAdapter(productAdapter);

        // Mostrar u ocultar con animación
        boolean isExpanded = (position == expandedPosition);
        holder.rvProducts.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> {
            TransitionManager.beginDelayedTransition((ViewGroup) holder.root, new AutoTransition());

            if (isExpanded) {
                // Si ya está abierto, lo cerramos
                expandedPosition = -1;
                notifyItemChanged(position);
            } else {
                // Cerrar el anterior
                int oldExpanded = expandedPosition;
                expandedPosition = position;

                if (oldExpanded >= 0) {
                    notifyItemChanged(oldExpanded);
                }
                notifyItemChanged(expandedPosition);
            }
        });
    }

    @Override
    public int getItemCount() {
        return catalogs.size();
    }
}
