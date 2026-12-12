package model.content;

import model.user.Kullanici;

import java.time.LocalDate;

/** [YER TUTUCU - 2. Öğrenci] */
public class EtkinlikDuyurusu extends Icerik {
    private final LocalDate etkinlikTarihi;
    private final String yer;

    public EtkinlikDuyurusu(String baslik, String metin, Kullanici yazar, Fakulte fakulte, Kategori kategori,
                            LocalDate etkinlikTarihi, String yer) {
        super(baslik, metin, yazar, fakulte, kategori);
        this.etkinlikTarihi = etkinlikTarihi;
        this.yer = yer;
    }
    @Override public String getTur() { return "Etkinlik Duyurusu"; }
    public LocalDate getEtkinlikTarihi() { return etkinlikTarihi; }
    public String getYer() { return yer; }
}
