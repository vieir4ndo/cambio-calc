package com.vieir4ndo.cambiocalc.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class Cambio {

    @SerializedName("USDBRL")
    @Expose
    private CambioItem USDBRL;
    @SerializedName("USDEUR")
    @Expose
    private CambioItem USDEUR;
    @SerializedName("USDGBP")
    @Expose
    private CambioItem USDGBP;
    @SerializedName("BRLUSD")
    @Expose
    private CambioItem BRLUSD;
    @SerializedName("BRLEUR")
    @Expose
    private CambioItem BRLEUR;
    @SerializedName("BRLGBP")
    @Expose
    private CambioItem BRLGBP;
    @SerializedName("EURUSD")
    @Expose
    private CambioItem EURUSD;
    @SerializedName("EURBRL")
    @Expose
    private CambioItem EURBRL;
    @SerializedName("EURGBP")
    @Expose
    private CambioItem EURGBP;
    @SerializedName("GBPUSD")
    @Expose
    private CambioItem GBPUSD;
    @SerializedName("GBPBRL")
    @Expose
    private CambioItem GBPBRL;
    @SerializedName("GBPEUR")
    @Expose
    private CambioItem GBPEUR;

    public CambioItem getUSDBRL() {
        return USDBRL;
    }

    public void setUSDBRL(CambioItem USDBRL) {
        this.USDBRL = USDBRL;
    }

    public CambioItem getUSDEUR() {
        return USDEUR;
    }

    public void setUSDEUR(CambioItem USDEUR) {
        this.USDEUR = USDEUR;
    }

    public CambioItem getUSDGBP() {
        return USDGBP;
    }

    public void setUSDGBP(CambioItem USDGBP) {
        this.USDGBP = USDGBP;
    }

    public CambioItem getBRLUSD() {
        return BRLUSD;
    }

    public void setBRLUSD(CambioItem BRLUSD) {
        this.BRLUSD = BRLUSD;
    }

    public CambioItem getBRLEUR() {
        return BRLEUR;
    }

    public void setBRLEUR(CambioItem BRLEUR) {
        this.BRLEUR = BRLEUR;
    }

    public CambioItem getBRLGBP() {
        return BRLGBP;
    }

    public void setBRLGBP(CambioItem BRLGBP) {
        this.BRLGBP = BRLGBP;
    }

    public CambioItem getEURUSD() {
        return EURUSD;
    }

    public void setEURUSD(CambioItem EURUSD) {
        this.EURUSD = EURUSD;
    }

    public CambioItem getEURBRL() {
        return EURBRL;
    }

    public void setEURBRL(CambioItem EURBRL) {
        this.EURBRL = EURBRL;
    }

    public CambioItem getEURGBP() {
        return EURGBP;
    }

    public void setEURGBP(CambioItem EURGBP) {
        this.EURGBP = EURGBP;
    }

    public CambioItem getGBPUSD() {
        return GBPUSD;
    }

    public void setGBPUSD(CambioItem GBPUSD) {
        this.GBPUSD = GBPUSD;
    }

    public CambioItem getGBPBRL() {
        return GBPBRL;
    }

    public void setGBPBRL(CambioItem GBPBRL) {
        this.GBPBRL = GBPBRL;
    }

    public CambioItem getGBPEUR() {
        return GBPEUR;
    }

    public void setGBPEUR(CambioItem GBPEUR) {
        this.GBPEUR = GBPEUR;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Cambio.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("usdbrl");
        sb.append('=');
        sb.append(((this.USDBRL == null)?"<null>":this.USDBRL));
        sb.append(',');
        sb.append("usdeur");
        sb.append('=');
        sb.append(((this.USDEUR == null)?"<null>":this.USDEUR));
        sb.append(',');
        sb.append("usdgbp");
        sb.append('=');
        sb.append(((this.USDGBP == null)?"<null>":this.USDGBP));
        sb.append(',');
        sb.append("brlusd");
        sb.append('=');
        sb.append(((this.BRLUSD == null)?"<null>":this.BRLUSD));
        sb.append(',');
        sb.append("brleur");
        sb.append('=');
        sb.append(((this.BRLEUR == null)?"<null>":this.BRLEUR));
        sb.append(',');
        sb.append("brlgbp");
        sb.append('=');
        sb.append(((this.BRLGBP == null)?"<null>":this.BRLGBP));
        sb.append(',');
        sb.append("eurusd");
        sb.append('=');
        sb.append(((this.EURUSD == null)?"<null>":this.EURUSD));
        sb.append(',');
        sb.append("eurbrl");
        sb.append('=');
        sb.append(((this.EURBRL == null)?"<null>":this.EURBRL));
        sb.append(',');
        sb.append("eurgbp");
        sb.append('=');
        sb.append(((this.EURGBP == null)?"<null>":this.EURGBP));
        sb.append(',');
        sb.append("gbpusd");
        sb.append('=');
        sb.append(((this.GBPUSD == null)?"<null>":this.GBPUSD));
        sb.append(',');
        sb.append("gbpbrl");
        sb.append('=');
        sb.append(((this.GBPBRL == null)?"<null>":this.GBPBRL));
        sb.append(',');
        sb.append("gbpeur");
        sb.append('=');
        sb.append(((this.GBPEUR == null)?"<null>":this.GBPEUR));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}