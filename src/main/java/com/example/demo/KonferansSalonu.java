package com.example.demo;

public class KonferansSalonu extends Salon {
    private int konferansOzellik;

    public KonferansSalonu(String salonAdi, int kapasite, int konferansOzellik) {
        super(salonAdi, kapasite);
        this.konferansOzellik = konferansOzellik;
    }


    public int getKonferansOzellik() {
        return konferansOzellik;
    }

    public void setKonferansOzellik(int konferansOzellik) {
        this.konferansOzellik = konferansOzellik;
    }

}
