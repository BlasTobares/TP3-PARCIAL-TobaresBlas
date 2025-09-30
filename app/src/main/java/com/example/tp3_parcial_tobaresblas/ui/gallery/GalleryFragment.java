package com.example.tp3_parcial_tobaresblas.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.tp3_parcial_tobaresblas.databinding.FragmentGalleryBinding;
import com.example.tp3_parcial_tobaresblas.adapter.AdapterProducto;


public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;
    private GalleryViewModel galleryViewModel;
    private AdapterProducto adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        galleryViewModel = new ViewModelProvider(this).get(GalleryViewModel.class);

        // Configurar RecyclerView
        adapter = new AdapterProducto(null);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView.setAdapter(adapter);

        // Observer de la lista de productos
        galleryViewModel.getListaProductos().observe(getViewLifecycleOwner(), productos -> {
            if (productos != null) {
                adapter.setProductos(productos);
            }
        });

        // Cargar productos al inicio
        galleryViewModel.cargarProductos();

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}