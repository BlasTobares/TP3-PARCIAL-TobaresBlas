package com.example.tp3_parcial_tobaresblas.ui.gallery;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3_parcial_tobaresblas.MainActivity;
import com.example.tp3_parcial_tobaresblas.model.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GalleryViewModel extends ViewModel {

    private final MutableLiveData<List<Producto>> listaProductos = new MutableLiveData<>();

    public LiveData<List<Producto>> getListaProductos() {
        return listaProductos;
    }

    public void cargarProductos() {
        List<Producto> copia = new ArrayList<>(MainActivity.productos);
        // Ordenar por descripción alfabéticamente
        Collections.sort(copia, Comparator.comparing(Producto::getDescripcion));
        listaProductos.setValue(copia);
    }
}