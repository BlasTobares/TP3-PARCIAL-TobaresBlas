package com.example.tp3_parcial_tobaresblas.ui.busqueda;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.tp3_parcial_tobaresblas.R;
import com.example.tp3_parcial_tobaresblas.databinding.FragmentBusquedaBinding;
import com.example.tp3_parcial_tobaresblas.model.Producto;

public class BusquedaFragment extends Fragment {

    private FragmentBusquedaBinding binding;
    private BusquedaViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentBusquedaBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(BusquedaViewModel.class);

        // Observers
        viewModel.getMensaje().observe(getViewLifecycleOwner(), mensaje -> {
            if (mensaje != null && !mensaje.isEmpty()) {
                Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.getProductoEncontrado().observe(getViewLifecycleOwner(), producto -> {
            if (producto != null) {
                // Si encuentra el producto, navegar al fragment de detalle
                Bundle bundle = new Bundle();
                bundle.putString("codigo", producto.getCodigo());
                bundle.putString("descripcion", producto.getDescripcion());
                bundle.putDouble("precio", producto.getPrecio());

                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.nav_detalle, bundle);
            }
        });

        // Botón buscar
        binding.btBuscar.setOnClickListener(v -> {
            String codigo = binding.etCodigo.getText().toString();
            viewModel.buscarProducto(codigo);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

