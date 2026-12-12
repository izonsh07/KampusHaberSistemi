package model.user;

/** [YER TUTUCU - 1. Öğrenci] */
public class KulupBaskani extends Kullanici {
    public KulupBaskani(String ad, String kullaniciAdi, String sifre) { super(ad, kullaniciAdi, sifre); }
    @Override public String getRolAdi() { return "KulupBaskani"; }
    @Override public boolean icerikOlusturabilir() { return true; }
    @Override public boolean onaylayabilir() { return false; }
}
