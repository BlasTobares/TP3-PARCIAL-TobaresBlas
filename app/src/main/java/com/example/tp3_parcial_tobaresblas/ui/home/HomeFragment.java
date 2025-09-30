package com.example.tp3_parcial_tobaresblas.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.tp3_parcial_tobaresblas.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel homeViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        // Observers
        homeViewModel.getMensaje().observe(getViewLifecycleOwner(), mensaje -> {
            if (mensaje != null) {
                Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
            }
        });

        homeViewModel.getExito().observe(getViewLifecycleOwner(), exito -> {
            if (exito != null && exito) {
                // Limpiar campos si el producto se agregó correctamente
                binding.etCodigo.setText("");
                binding.etDescrip.setText("");
                binding.etPrecio.setText("");
            }
        });

        // Botón Agregar
        binding.btAgregar.setOnClickListener(v -> {
            String codigo = binding.etCodigo.getText().toString().trim();
            String descripcion = binding.etDescrip.getText().toString().trim();
            String precio = binding.etPrecio.getText().toString().trim();
            homeViewModel.agregarProducto(codigo, descripcion, precio);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}