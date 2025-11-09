package com.vieir4ndo.cambiocalc.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Generated;

@Generated("jsonschema2pojo")
public class CambioResponse {

    @SerializedName("USDBRL")
    @Expose
    private CambioItemResponse USDBRL;
    @SerializedName("USDEUR")
    @Expose
    private CambioItemResponse USDEUR;
    @SerializedName("USDGBP")
    @Expose
    private CambioItemResponse USDGBP;
    @SerializedName("BRLUSD")
    @Expose
    private CambioItemResponse BRLUSD;
    @SerializedName("BRLEUR")
    @Expose
    private CambioItemResponse BRLEUR;
    @SerializedName("BRLGBP")
    @Expose
    private CambioItemResponse BRLGBP;
    @SerializedName("EURUSD")
    @Expose
    private CambioItemResponse EURUSD;
    @SerializedName("EURBRL")
    @Expose
    private CambioItemResponse EURBRL;
    @SerializedName("EURGBP")
    @Expose
    private CambioItemResponse EURGBP;
    @SerializedName("GBPUSD")
    @Expose
    private CambioItemResponse GBPUSD;
    @SerializedName("GBPBRL")
    @Expose
    private CambioItemResponse GBPBRL;
    @SerializedName("GBPEUR")
    @Expose
    private CambioItemResponse GBPEUR;

    public CambioItemResponse getUSDBRL() {
        return USDBRL;
    }

    public void setUSDBRL(CambioItemResponse USDBRL) {
        this.USDBRL = USDBRL;
    }

    public CambioItemResponse getUSDEUR() {
        return USDEUR;
    }

    public void setUSDEUR(CambioItemResponse USDEUR) {
        this.USDEUR = USDEUR;
    }

    public CambioItemResponse getUSDGBP() {
        return USDGBP;
    }

    public void setUSDGBP(CambioItemResponse USDGBP) {
        this.USDGBP = USDGBP;
    }

    public CambioItemResponse getBRLUSD() {
        return BRLUSD;
    }

    public void setBRLUSD(CambioItemResponse BRLUSD) {
        this.BRLUSD = BRLUSD;
    }

    public CambioItemResponse getBRLEUR() {
        return BRLEUR;
    }

    public void setBRLEUR(CambioItemResponse BRLEUR) {
        this.BRLEUR = BRLEUR;
    }

    public CambioItemResponse getBRLGBP() {
        return BRLGBP;
    }

    public void setBRLGBP(CambioItemResponse BRLGBP) {
        this.BRLGBP = BRLGBP;
    }

    public CambioItemResponse getEURUSD() {
        return EURUSD;
    }

    public void setEURUSD(CambioItemResponse EURUSD) {
        this.EURUSD = EURUSD;
    }

    public CambioItemResponse getEURBRL() {
        return EURBRL;
    }

    public void setEURBRL(CambioItemResponse EURBRL) {
        this.EURBRL = EURBRL;
    }

    public CambioItemResponse getEURGBP() {
        return EURGBP;
    }

    public void setEURGBP(CambioItemResponse EURGBP) {
        this.EURGBP = EURGBP;
    }

    public CambioItemResponse getGBPUSD() {
        return GBPUSD;
    }

    public void setGBPUSD(CambioItemResponse GBPUSD) {
        this.GBPUSD = GBPUSD;
    }

    public CambioItemResponse getGBPBRL() {
        return GBPBRL;
    }

    public void setGBPBRL(CambioItemResponse GBPBRL) {
        this.GBPBRL = GBPBRL;
    }

    public CambioItemResponse getGBPEUR() {
        return GBPEUR;
    }

    public void setGBPEUR(CambioItemResponse GBPEUR) {
        this.GBPEUR = GBPEUR;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CambioResponse.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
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