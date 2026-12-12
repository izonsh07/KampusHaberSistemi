package model.user;

/** [YER TUTUCU - 1. Öğrenci] */
public class Akademisyen extends Kullanici {
    public Akademisyen(String ad, String kullaniciAdi, String sifre) { super(ad, kullaniciAdi, sifre); }
    @Override public String getRolAdi() { return "Akademisyen"; }
    @Override public boolean icerikOlusturabilir() { return true; }
    @Override public boolean onaylayabilir() { return false; }
}
