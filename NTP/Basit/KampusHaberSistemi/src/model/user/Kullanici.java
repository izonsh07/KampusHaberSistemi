package model.user;

/** [YER TUTUCU - 1. Öğrenci] Servislerin kullandığı metotlar: getId, getAd, getKullaniciAdi,
 *  getSifre, setSifre, getRolAdi, icerikOlusturabilir, onaylayabilir */
public abstract class Kullanici {
    private static int sayac = 1;
    private final int id;
    private String ad;
    private String kullaniciAdi;
    private String sifre;

    public Kullanici(String ad, String kullaniciAdi, String sifre) {
        this.id = sayac++;
        this.ad = ad;
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
    }

    public abstract String getRolAdi();
    public abstract boolean icerikOlusturabilir();
    public abstract boolean onaylayabilir();

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getKullaniciAdi() { return kullaniciAdi; }
    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    @Override
    public String toString() { return ad + " (" + getRolAdi() + ")"; }
}
