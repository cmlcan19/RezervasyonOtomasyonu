package com.example.demo;

import java.util.ArrayList;
import java.util.Scanner;

public class SalonApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Salon> salonListesi = new ArrayList<>();

        // Örnek Konferans Salonu ve Sinema Salonu oluşturulması
        KonferansSalonu konferansSalonu = new KonferansSalonu("Konferans Salonu", 100, 5);
        SinemaSalonu sinemaSalonu = new SinemaSalonu("Sinema Salonu", 150, 3, 200);

        salonListesi.add(konferansSalonu);
        salonListesi.add(sinemaSalonu);

        // Kullanıcıdan yeni salon ekleme isteği alınması
        System.out.println("Eklemek istediğiniz salon tipini seçiniz (1 - Konferans Salonu, 2 - Sinema Salonu):");
        int salonTipi = scanner.nextInt();

        if (salonTipi == 1) {
            scanner.nextLine(); // Boşluğu temizle
            System.out.println("Salon adı:");
            String salonAdi = scanner.nextLine();
            System.out.println("Kapasite:");
            int kapasite = scanner.nextInt();
            System.out.println("Konferans özelliği:");
            int konferansOzellik = scanner.nextInt();

            Salon yeniKonferansSalonu = new KonferansSalonu(salonAdi, kapasite, konferansOzellik);
            salonListesi.add(yeniKonferansSalonu);
        } else if (salonTipi == 2) {
            scanner.nextLine(); // Boşluğu temizle
            System.out.println("Salon adı:");
            String salonAdi = scanner.nextLine();
            System.out.println("Kapasite:");
            int kapasite = scanner.nextInt();
            System.out.println("Ses sistemi özelliği:");
            int sesSistemi = scanner.nextInt();
            System.out.println("Koltuk sayısı:");
            int koltukSayisi = scanner.nextInt();

            Salon yeniSinemaSalonu = new SinemaSalonu(salonAdi, kapasite, sesSistemi, koltukSayisi);
            salonListesi.add(yeniSinemaSalonu);
        }

        // Oluşturulan salonların listelenmesi
        System.out.println("Salon Listesi:");
        for (Salon salon : salonListesi) {
            if (salon instanceof KonferansSalonu) {
                KonferansSalonu konferans = (KonferansSalonu) salon;
                System.out.println("Salon Adı: " + konferans.getSalonAdi() + ", Kapasite: " + konferans.getKapasite() + ", Konferans Özelliği: " + konferans.getKonferansOzellik());
            } else if (salon instanceof SinemaSalonu) {
                SinemaSalonu sinema = (SinemaSalonu) salon;
                System.out.println("Salon Adı: " + sinema.getSalonAdi() + ", Kapasite: " + sinema.getKapasite() + ", Ses Sistemi: " + sinema.getSesSistemi() + ", Koltuk Sayısı: " + sinema.getKoltukSayisi());
            }
        }
    }
}
