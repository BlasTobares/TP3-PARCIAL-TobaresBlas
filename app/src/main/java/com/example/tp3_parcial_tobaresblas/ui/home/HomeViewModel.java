package com.example.tp3_parcial_tobaresblas.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3_parcial_tobaresblas.MainActivity;
import com.example.tp3_parcial_tobaresblas.model.Producto;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> mensaje = new MutableLiveData<>();
    private final MutableLiveData<Boolean> exito = new MutableLiveData<>();

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public LiveData<Boolean> getExito() {
        return exito;
    }

    public void agregarProducto(String codigo, String descripcion, String precioStr) {
        // Validaciones
        if (codigo.isEmpty() || descripcion.isEmpty() || precioStr.isEmpty()) {
            mensaje.setValue("Todos los campos son obligatorios");
            exito.setValue(false);
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioStr);
            if (precio <= 0) {
                mensaje.setValue("El precio debe ser positivo");
                exito.setValue(false);
                return;
            }
        } catch (NumberFormatException e) {
            mensaje.setValue("El precio debe ser un número válido");
            exito.setValue(false);
            return;
        }

        // Verificar duplicado
        for (Producto p : MainActivity.productos) {
            if (p.getCodigo().equals(codigo)) {
                mensaje.setValue("El código ya existe");
                exito.setValue(false);
                return;
            }
        }

        // Si todo OK, agregar producto
        Producto nuevo = new Producto(codigo, descripcion, precio);
        MainActivity.productos.add(nuevo);
        mensaje.setValue("Producto agregado correctamente");
        exito.setValue(true);
    }
}
