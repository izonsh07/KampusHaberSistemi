package model.user;

/** [YER TUTUCU - 1. Öğrenci] */
public class Admin extends Kullanici {
    public Admin(String ad, String kullaniciAdi, String sifre) { super(ad, kullaniciAdi, sifre); }
    @Override public String getRolAdi() { return "Admin"; }
    @Override public boolean icerikOlusturabilir() { return true; }
    @Override public boolean onaylayabilir() { return true; }
}
