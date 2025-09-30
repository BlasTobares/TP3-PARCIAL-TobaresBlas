package com.example.tp3_parcial_tobaresblas.ui.detalle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.tp3_parcial_tobaresblas.databinding.FragmentDetalleProductoBinding;

public class DetalleFragment extends Fragment {

    private FragmentDetalleProductoBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDetalleProductoBinding.inflate(inflater, container, false);

        // Recuperar datos del Bundle
        Bundle bundle = getArguments();
        if (bundle != null) {
            String codigo = bundle.getString("codigo", "");
            String descripcion = bundle.getString("descripcion", "");
            double precio = bundle.getDouble("precio", 0.0);

            // Mostrar datos en los TextViews
            binding.tvCodigo.setText("Código: " + codigo);
            binding.tvDescripcion.setText("Descripción: " + descripcion);
            binding.tvPrecio.setText("Precio: $" + precio);
        }

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
