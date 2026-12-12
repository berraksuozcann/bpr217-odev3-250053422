
package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik = false;

    private static int cihazSayisi = 0;

    public static final int AZAMI_TOPLAM_GUC = 3500;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {

        if (seriNo == null || seriNo.length() != 7
                || !seriNo.startsWith("AE-")) {
            throw new GecersizDegerException(
                    "Geçersiz seri numarası: " + seriNo);
        }

        for (int i = 3; i < 7; i++) {
            if (!Character.isDigit(seriNo.charAt(i))) {
                throw new GecersizDegerException(
                        seriNo + " " + ad + ": Seri numarası geçersiz.");
            }
        }

        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": " + gucWatt
                            + " watt geçersiz, aralık 1-3000.");
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;

        cihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean isAcik() {
        return acik;
    }

    public static int getCihazSayisi() {
        return cihazSayisi;
    }

    public void ac() {
        acik = true;
    }

    public void kapat() {
        acik = false;
    }

    public boolean acikMi() {
        return acik;
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) {
            return true;
        }

        if (!(nesne instanceof Cihaz)) {
            return false;
        }

        Cihaz digerCihaz = (Cihaz) nesne;

        return seriNo.equals(digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public String toString() {
        return "Seri No: " + seriNo
                + " | Ad: " + ad
                + " | Oda: " + oda
                + " | Güç: " + gucWatt + " W"
                + " | Durum: " + (acik ? "Açık" : "Kapalı");
    }
}

