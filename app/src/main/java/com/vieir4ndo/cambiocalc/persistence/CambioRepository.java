package com.vieir4ndo.cambiocalc.persistence;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.vieir4ndo.cambiocalc.models.Cambio;

import java.util.List;

public class CambioRepository {
    private CambioDAO mCambioDao;
    private LiveData<List<Cambio>> mCambios;

    /**
     * Constructor
     *
     * @param application app
     */
    public CambioRepository(Application application) {
        CambioRoomDatabase db = CambioRoomDatabase.getDatabase(application);
        mCambioDao = db.cambioDAO();
        mCambios = mCambioDao.getAll();
    }

    public LiveData<List<Cambio>> getAllCambios() {
        return mCambios;
    }

    public long insert(Cambio cambio) {
        return mCambioDao.insert(cambio);
    }

    public void deleteAll() {
        mCambioDao.deleteAll();
    }

}
