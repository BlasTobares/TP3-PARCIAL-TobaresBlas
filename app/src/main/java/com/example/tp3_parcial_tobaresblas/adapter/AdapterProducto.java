package com.example.tp3_parcial_tobaresblas.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp3_parcial_tobaresblas.R;
import com.example.tp3_parcial_tobaresblas.model.Producto;

import java.util.List;

public class AdapterProducto extends RecyclerView.Adapter<AdapterProducto.ProductoViewHolder> {

    private List<Producto> productos;

    public AdapterProducto(List<Producto> productos) {
        this.productos = productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto p = productos.get(position);
        holder.tvCodigo.setText("Código: " + p.getCodigo());
        holder.tvDescripcion.setText("Descripción: " + p.getDescripcion());
        holder.tvPrecio.setText("Precio: $" + p.getPrecio());
    }

    @Override
    public int getItemCount() {
        return productos != null ? productos.size() : 0;
    }

    static class ProductoViewHolder extends RecyclerView.ViewHolder {
        TextView tvCodigo, tvDescripcion, tvPrecio;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCodigo = itemView.findViewById(R.id.tvCodigo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}
