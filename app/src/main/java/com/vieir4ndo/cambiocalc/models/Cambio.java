package com.vieir4ndo.cambiocalc.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = Cambio.TABLA)
public class Cambio {
    static public final String TABLA = "cambios";
    @PrimaryKey(autoGenerate = true)
    protected long uid;
    protected String fromCurrency;
    protected String toCurrency;
    protected double rate;
    protected long date;

    protected double variation;

    public Cambio(String fromCurrency, String toCurrency, double rate, long date, double variation) {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.rate = rate;
        this.date = date;
        this.variation = variation;
    }

    public Cambio(){
    }

    public long getUid() {
        return uid;
    }

    public void setUid(long uid) {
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

    public double getVariation() {
        return variation;
    }

    public void setVariation(double variation) {
        this.variation = variation;
    }

    public static Cambio fromCambioItemResponse(CambioItemResponse response) {
        return new Cambio(response.getCode(), response.getCodein(), Double.parseDouble(response.getBid()), response.getTimestamp(), Double.parseDouble(response.getPctChange()));
    }
}
