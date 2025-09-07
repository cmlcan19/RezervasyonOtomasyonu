package com.example.demo;

public abstract class Salon {
    private String salonAdi;
    private int kapasite;

    public Salon(String salonAdi, int kapasite) {
        this.salonAdi = salonAdi;
        this.kapasite = kapasite;
    }


    public String getSalonAdi() {
        return salonAdi;
    }

    public void setSalonAdi(String salonAdi) {
        this.salonAdi = salonAdi;
    }

    public int getKapasite() {
        return kapasite;
    }

    public void setKapasite(int kapasite) {
        this.kapasite = kapasite;
    }


}