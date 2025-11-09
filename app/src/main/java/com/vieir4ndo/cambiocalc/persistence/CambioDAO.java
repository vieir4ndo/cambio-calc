package com.vieir4ndo.cambiocalc.persistence;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.vieir4ndo.cambiocalc.models.Cambio;

import java.util.List;

@Dao
public interface CambioDAO {
    @Query("SELECT * FROM " + Cambio.TABLA)
    LiveData<List<Cambio>> getAll();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insert(Cambio cambio);

    @Query("DELETE FROM " + Cambio.TABLA)
    void deleteAll();
}
