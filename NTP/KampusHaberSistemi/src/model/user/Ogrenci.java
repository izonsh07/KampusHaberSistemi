package model.user;

/** [YER TUTUCU - 1. Öğrenci] */
public class Ogrenci extends Kullanici {
    public Ogrenci(String ad, String kullaniciAdi, String sifre) { super(ad, kullaniciAdi, sifre); }
    @Override public String getRolAdi() { return "Ogrenci"; }
    @Override public boolean icerikOlusturabilir() { return false; }
    @Override public boolean onaylayabilir() { return false; }
}
