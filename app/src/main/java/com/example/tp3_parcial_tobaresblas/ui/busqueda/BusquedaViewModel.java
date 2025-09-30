package com.example.tp3_parcial_tobaresblas.ui.busqueda;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3_parcial_tobaresblas.MainActivity;
import com.example.tp3_parcial_tobaresblas.model.Producto;

public class BusquedaViewModel extends ViewModel {

    private final MutableLiveData<String> mensaje = new MutableLiveData<>();
    private final MutableLiveData<Producto> productoEncontrado = new MutableLiveData<>();

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public LiveData<Producto> getProductoEncontrado() {
        return productoEncontrado;
    }

    // Método que busca un producto por código
    public void buscarProducto(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            mensaje.setValue("Ingrese un código válido");
            return;
        }

        boolean encontrado = false;
        for (Producto p : MainActivity.productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                productoEncontrado.setValue(p);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            mensaje.setValue("Producto no encontrado");
            productoEncontrado.setValue(null);
        }
    }
}
