package tr.edu.istiklal;

import java.util.ArrayList;

public class Rezervasyon {

    public String pnr, ad, soyad, ucusNo, havayolu, nereden, nereye, tarih, kalkis;
    public int yolcuSayisi, toplamFiyat;
    public boolean iptal = false;

    
    public boolean checkIn = false;
    public boolean bagaj = false;
    public String koltuk = "";

    public Rezervasyon(String pnr, String ad, String soyad, String ucusNo, String havayolu,
            String nereden, String nereye, String tarih, String kalkis,
            int yolcuSayisi, int toplamFiyat) {
        this.pnr = pnr;
        this.ad = ad;
        this.soyad = soyad;
        this.ucusNo = ucusNo;
        this.havayolu = havayolu;
        this.nereden = nereden;
        this.nereye = nereye;
        this.tarih = tarih;
        this.kalkis = kalkis;
        this.yolcuSayisi = yolcuSayisi;
        this.toplamFiyat = toplamFiyat;
    }

    public static final ArrayList<Rezervasyon> LISTE = new ArrayList<>();

    static {
       
        LISTE.add(new Rezervasyon("ABC123", "Ahmet", "Demir", "TK 2012",
                "Türk Hava Yolları", "Kayseri (ASR)", "Ankara (ESB)",
                "15.12.2026", "07:00", 1, 1850));
    }

    public static Rezervasyon bul(String pnr, String ad, String soyad) {
        for (Rezervasyon r : LISTE) {
            if (r.pnr.equalsIgnoreCase(pnr)
                    && r.ad.equalsIgnoreCase(ad)
                    && r.soyad.equalsIgnoreCase(soyad)) {
                return r;
            }
        }
        return null;
    }

   
    public static Rezervasyon bulPnr(String pnr, String soyad) {
        for (Rezervasyon r : LISTE) {
            if (r.pnr.equalsIgnoreCase(pnr)
                    && r.soyad.equalsIgnoreCase(soyad)) {
                return r;
            }
        }
        return null;
    }
}