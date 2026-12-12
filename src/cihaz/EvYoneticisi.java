package cihaz;
import hata.AsiriYukException;
import java.util.Arrays;
public class EvYoneticisi {

    private Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        cihazlar = new Cihaz[20];
        cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz cihaz) {
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException("Cihaz listesi dolu.");
        }

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].equals(cihaz)) {
                throw new IllegalArgumentException("Bu seri numarasına sahip cihaz zaten kayıtlı: " + cihaz.getSeriNo());
            }
        }

        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }
    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz secilen = null;

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].getSeriNo().equals(seriNo)) {
                secilen = cihazlar[i];
                break;
            }
        }

        if (secilen == null) {
            throw new IllegalArgumentException("Cihaz bulunamadı: " + seriNo);
        }

        if (secilen.acikMi()) {
            return;
        }

        if (acikCihazlarinToplamGucu() + secilen.getGucWatt() > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(secilen.getAd() + " açılamadı. Maksimum güç sınırı aşılacak.");
        }

        secilen.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplam = 0;

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].acikMi()) {
                toplam += cihazlar[i].getGucWatt();
            }
        }

        return toplam;
    }
    public void gucuneGoreSiraliYazdir() {
        Cihaz[] siraliCihazlar = Arrays.copyOf(cihazlar, cihazSayisi);

        Arrays.sort(siraliCihazlar);

        System.out.println("Güce göre sıralı cihazlar:");

        for (Cihaz cihaz : siraliCihazlar) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        System.out.println("Sıcaklık ayarlanabilen cihazlar:");

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[i]);
            }
        }
    }
}