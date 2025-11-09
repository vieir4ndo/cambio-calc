package com.vieir4ndo.cambiocalc.models;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.vieir4ndo.cambiocalc.persistence.CambioRepository;

import java.util.List;

public class CambioViewModel extends AndroidViewModel {

    private CambioRepository mRepository;

    private LiveData<List<Cambio>> mAllCambios;

    /**
     * Constructor
     *
     * @param application app
     */
    public CambioViewModel(Application application) {
        super(application);
        mRepository = new CambioRepository(application);
        mAllCambios = mRepository.getAllCambios();
    }

    /**
     * Obtiene todos los grupos
     *
     * @return lista de grupos
     */
    public LiveData<List<Cambio>> getAllCambios() {
        return mAllCambios;
    }

    public long insert(Cambio cambio) {
        return mRepository.insert(cambio);
    }

    public void deleteAll() {
        mRepository.deleteAll();
    }

}