package model.user;

/** [YER TUTUCU - 1. Öğrenci] */
public class Editor extends Kullanici {
    public Editor(String ad, String kullaniciAdi, String sifre) { super(ad, kullaniciAdi, sifre); }
    @Override public String getRolAdi() { return "Editor"; }
    @Override public boolean icerikOlusturabilir() { return true; }
    @Override public boolean onaylayabilir() { return true; }
}
