package com.example.demo;
public class SinemaSalonu extends Salon {
    private int sesSistemi;
    private int koltukSayisi;
    public SinemaSalonu(String salonAdi, int kapasite, int sesSistemi, int koltukSayisi) {
        super(salonAdi, kapasite);
        this.sesSistemi = sesSistemi;
        this.koltukSayisi = koltukSayisi;
    }
    // Getter ve Setter metodları
    public int getSesSistemi() {
        return sesSistemi;
    }

    public void setSesSistemi(int sesSistemi) {
        this.sesSistemi = sesSistemi;
    }
    public int getKoltukSayisi() {
        return koltukSayisi;
    }

    public void setKoltukSayisi(int koltukSayisi) {
        this.koltukSayisi = koltukSayisi;
    }

}
