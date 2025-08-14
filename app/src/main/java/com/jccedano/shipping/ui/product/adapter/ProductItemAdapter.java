package com.jccedano.shipping.ui.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.jccedano.shipping.R;
import com.jccedano.shipping.data.model.ProductDto;

import java.util.List;

public class ProductItemAdapter extends RecyclerView.Adapter<ProductItemAdapter.ProductViewHolder> {

    private List<ProductDto> products;

    public ProductItemAdapter(List<ProductDto> products) {
        this.products = products;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName;
        TextView tvProductCost;
        TextView tvProductDescription;
        Button btnAction;

        public ProductViewHolder(View view) {
            super(view);
            tvProductName = view.findViewById(R.id.tvProductName);
            tvProductCost = view.findViewById(R.id.tvProductCost);
            tvProductDescription = view.findViewById(R.id.tvProductDescription);
            btnAction = view.findViewById(R.id.btnAction);
        }
    }

    @Override
    public ProductViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.product_item, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductViewHolder holder, int position) {
        ProductDto product = products.get(position);
        holder.tvProductName.setText(product.getName());
        holder.tvProductCost.setText("$" + product.getCost());
        holder.tvProductDescription.setText(product.getDescription());

        holder.btnAction.setOnClickListener(v ->
                Toast.makeText(holder.itemView.getContext(), "Acción para " + product.getName(), Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return products.size();
    }
}
