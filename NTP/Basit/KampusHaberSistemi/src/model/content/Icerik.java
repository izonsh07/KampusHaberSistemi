package model.content;

import interfaces.Aranabilir;
import interfaces.Yayinlanabilir;
import model.user.Kullanici;

import java.time.LocalDateTime;

/** [YER TUTUCU - 2. Öğrenci] Servislerin kullandığı alan ve metotları içerir. */
public abstract class Icerik implements Yayinlanabilir, Aranabilir {
    public static final String DURUM_ONAY_BEKLIYOR = "ONAY_BEKLIYOR";
    public static final String DURUM_YAYINDA = "YAYINDA";
    public static final String DURUM_REDDEDILDI = "REDDEDILDI";

    private int id;
    private String baslik;
    private String metin;
    private Kullanici yazar;
    private Kullanici onaylayan;
    private Fakulte fakulte;
    private Kategori kategori;
    private String durum;
    private String redGerekcesi;
    private int begeniSayisi;
    private final LocalDateTime olusturmaTarihi;

    public Icerik(String baslik, String metin, Kullanici yazar, Fakulte fakulte, Kategori kategori) {
        this.baslik = baslik;
        this.metin = metin;
        this.yazar = yazar;
        this.fakulte = fakulte;
        this.kategori = kategori;
        this.durum = DURUM_ONAY_BEKLIYOR;
        this.olusturmaTarihi = LocalDateTime.now();
    }

    /** Her alt sınıf kendi tür adını döndürür (Polymorphism). */
    public abstract String getTur();

    @Override public void yayinla() { durum = DURUM_YAYINDA; }
    @Override public void yayindanKaldir() { durum = DURUM_ONAY_BEKLIYOR; }

    @Override
    public boolean eslesir(String anahtarKelime) {
        String k = anahtarKelime.toLowerCase();
        return baslik.toLowerCase().contains(k) || metin.toLowerCase().contains(k);
    }

    public void begeniArtir() { begeniSayisi++; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getBaslik() { return baslik; }
    public String getMetin() { return metin; }
    public Kullanici getYazar() { return yazar; }
    public Kullanici getOnaylayan() { return onaylayan; }
    public void setOnaylayan(Kullanici onaylayan) { this.onaylayan = onaylayan; }
    public Fakulte getFakulte() { return fakulte; }
    public Kategori getKategori() { return kategori; }
    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
    public String getRedGerekcesi() { return redGerekcesi; }
    public void setRedGerekcesi(String redGerekcesi) { this.redGerekcesi = redGerekcesi; }
    public int getBegeniSayisi() { return begeniSayisi; }
    public LocalDateTime getOlusturmaTarihi() { return olusturmaTarihi; }

    @Override
    public String toString() {
        return "[" + id + "] " + getTur() + " | " + baslik + " | " + durum + " | Beğeni: " + begeniSayisi;
    }
}
