package cihaz;

import hata.GecersizDegerException;
import hata.CihazKapaliException;

public class Firin extends Cihaz implements SicaklikAyarlanabilir, Zamanlanabilir {

    private int sicaklik;
    private int kalanDakika;

    public Firin(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
        sicaklik = 180;
        kalanDakika = 0;
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(getSeriNo() + " " + getAd() + ": Cihaz kapalı, sıcaklık ayarlanamaz.");
        }

        if (derece < 50 || derece > 250) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": " + derece + " derece geçersiz, aralık 50-250.");
        }

        sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 120) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": " + dakika + " dakika geçersiz, aralık 1-120.");
        }

        kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }
}
