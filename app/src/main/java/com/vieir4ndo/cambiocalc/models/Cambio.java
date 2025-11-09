package com.vieir4ndo.cambiocalc.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = Cambio.TABLA)
public class Cambio {
    static public final String TABLA = "cambios";
    @PrimaryKey(autoGenerate = true)
    protected int uid;
    protected String fromCurrency;
    protected String toCurrency;
    protected double rate;
    protected long date;

    public Cambio(String fromCurrency, String toCurrency, double rate, long date) {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.rate = rate;
        this.date = date;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }

    public String getToCurrency() {
        return toCurrency;
    }

    public void setToCurrency(String toCurrency) {
        this.toCurrency = toCurrency;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public static Cambio fromCambioItemResponse(CambioItemResponse response) {
        return new Cambio(response.getCode(), response.getCodein(), Double.parseDouble(response.getBid()), response.getTimestamp());
    }
}
