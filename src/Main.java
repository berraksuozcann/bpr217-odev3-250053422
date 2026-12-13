import cihaz.*;
import hata.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 3 | Berrak SU ÖZCAN | 250053422");
        EvYoneticisi ev = new EvYoneticisi();
        AkilliLamba lamba = new AkilliLamba("AE-0001", "Salon Lambası", 100);
        Klima klima = new Klima("AE-0002", "Salon Kliması", "Salon", 1500);
        CamasirMakinesi camasir = new CamasirMakinesi("AE-0003", "Çamaşır Makinesi", "Banyo", 1000);
        Firin firin = new Firin("AE-0004", "Mutfak Fırını", "Mutfak", 2000);
        AkilliLamba lamba2 = new AkilliLamba("AE-0005", "Oda Lambası", "Yatak Odası", 100);
        Klima klima2 = new Klima("AE-0006", "Oda Kliması", "Yatak Odası", 800);
// Cihazları sisteme ekleme
        ev.cihazEkle(lamba);
        ev.cihazEkle(klima);
        ev.cihazEkle(camasir);
        ev.cihazEkle(firin);
        ev.cihazEkle(lamba2);
        ev.cihazEkle(klima2);

        System.out.println("Toplam oluşturulan cihaz sayısı: " + Cihaz.getCihazSayisi());

// == ve equals testi
        AkilliLamba ayniSeri = new AkilliLamba("AE-0001", "Başka Lamba", 100);

        System.out.println("== karşılaştırması: " + (lamba == ayniSeri));
        System.out.println("equals karşılaştırması: " + lamba.equals(ayniSeri));

// Tekrarlanan cihaz ekleme testi
        try {
            ev.cihazEkle(ayniSeri);
        } catch (IllegalArgumentException e) {
            System.out.println("Tekrarlı cihaz eklenemedi: " + e.getMessage());
            // Cihazları açma ve güç sınırı testi
            try {
                ev.cihazAc("AE-0001");
                System.out.println("Salon Lambası açıldı.");

                ev.cihazAc("AE-0002");
                System.out.println("Salon Kliması açıldı.");

                ev.cihazAc("AE-0003");
                System.out.println("Çamaşır Makinesi açıldı.");

                ev.cihazAc("AE-0004");
                System.out.println("Mutfak Fırını açıldı.");

                ev.cihazAc("AE-0005");
                System.out.println("Oda Lambası açıldı.");

                ev.cihazAc("AE-0006");
                System.out.println("Oda Kliması açıldı.");

            } catch (AsiriYukException hata) {
                System.out.println("Güç sınırı hatası: " + kapaliHata.getMessage());
            }

            System.out.println("Açık cihazların toplam gücü: " + ev.acikCihazlarinToplamGucu() + " W");
            // Kapalı cihazda sıcaklık ayarlama testi
            klima.kapat();

            try {
                klima.sicaklikAyarla(22);
            } catch (CihazKapaliException hata) {
                System.out.println("Sıcaklık ayarlanamadı: " + hata.getMessage());
            } finally {
                System.out.println("İşlem günlüğe yazıldı.");
            }

// Açık cihazda sıcaklık ayarlama testi
            try {
                ev.cihazAc("AE-0002");
                klima.sicaklikAyarla(22);
                System.out.println("Klima sıcaklığı: " + klima.getSicaklik());
            } catch (CihazKapaliException hata) {
                System.out.println("Sıcaklık ayarlanamadı: " + hata.getMessage());
            } catch (AsiriYukException hata) {
                System.out.println("Güç sınırı hatası: " + hata.getMessage());
            } finally {
                System.out.println("İşlem günlüğe yazıldı.");
                // Geçersiz parlaklık testi
                try {
                    lamba.setParlaklik(150);
                } catch (GecersizDegerException hata) {
                    System.out.println("Parlaklık hatası: " + hata.getMessage());
                    // Sıcaklık ayarlanabilen cihazları test etme
                    SicaklikAyarlanabilir[] sicaklikCihazlari = {klima, firin};

                    for (SicaklikAyarlanabilir cihaz : sicaklikCihazlari) {
                        try {
                            cihaz.sicaklikAyarla(25);
                            System.out.println("Yeni sıcaklık: " + cihaz.getSicaklik());
                        } catch (CihazKapaliException kapaliHata) {
                            System.out.println("Sıcaklık ayarlanamadı: " + hata.getMessage());
                        }
                    }

// Sıcaklık ayarlanabilen cihazları listeleme
                    ev.sicaklikAyarlanabilenleriYazdir();

// Güce göre sıralama
                    ev.gucuneGoreSiraliYazdir();
                }
            }
        }
        // Zamanlayıcı testi
        camasir.zamanla(45);
        firin.zamanla(60);

        System.out.println("Çamaşır makinesi: " + camasir.zamanlayiciDurumu());
        System.out.println("Fırın: " + firin.zamanlayiciDurumu());
    }
}
